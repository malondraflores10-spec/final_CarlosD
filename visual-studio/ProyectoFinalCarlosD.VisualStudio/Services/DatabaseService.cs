using System.Security.Cryptography;
using ProyectoFinalCarlosD.VisualStudio.Models;
using SQLite;
using SQLitePCL;

namespace ProyectoFinalCarlosD.VisualStudio.Services;

public sealed class DatabaseService
{
	private const string DatabaseName = "Inventario.db";
	private const int PasswordIterations = 120_000;
	private const int SaltBytes = 16;
	private const int HashBytes = 32;

	private static readonly SQLiteOpenFlags Flags =
		SQLiteOpenFlags.ReadWrite |
		SQLiteOpenFlags.Create |
		SQLiteOpenFlags.SharedCache;

	private readonly SQLiteAsyncConnection database;
	private readonly SemaphoreSlim initializationLock = new(1, 1);
	private bool initialized;

	public DatabaseService()
	{
		Batteries_V2.Init();

		DatabasePath = Path.Combine(FileSystem.AppDataDirectory, DatabaseName);
		database = new SQLiteAsyncConnection(DatabasePath, Flags);
	}

	public string DatabasePath { get; }

	public async Task InitializeAsync()
	{
		if (initialized)
		{
			return;
		}

		await initializationLock.WaitAsync();
		try
		{
			if (initialized)
			{
				return;
			}

			await database.CreateTableAsync<UserRecord>();
			await database.CreateTableAsync<InventoryItem>();
			await SeedUsersAsync();
			await SeedInventoryAsync();

			initialized = true;
		}
		finally
		{
			initializationLock.Release();
		}
	}

	public async Task<bool> ValidateLoginAsync(string username, string password)
	{
		await InitializeAsync();

		var normalizedUsername = NormalizeUsername(username);
		var user = await database.Table<UserRecord>()
			.Where(item => item.Username == normalizedUsername)
			.FirstOrDefaultAsync();

		return user is not null && await Task.Run(() => VerifyPassword(password, user.PasswordSalt, user.PasswordHash));
	}

	public async Task<bool> AddUserAsync(string name, string username, string password)
	{
		await InitializeAsync();

		var normalizedUsername = NormalizeUsername(username);
		var existingUser = await database.Table<UserRecord>()
			.Where(item => item.Username == normalizedUsername)
			.FirstOrDefaultAsync();

		if (existingUser is not null)
		{
			return false;
		}

		var (salt, hash) = await Task.Run(() => CreatePasswordHash(password));
		var user = new UserRecord
		{
			Name = name.Trim(),
			Username = normalizedUsername,
			PasswordSalt = salt,
			PasswordHash = hash,
			CreatedAtUtc = DateTime.UtcNow
		};

		await database.InsertAsync(user);
		return true;
	}

	public async Task<int> AddInventoryItemAsync(string upc, string description, int units, double price, string size)
	{
		await InitializeAsync();

		var item = new InventoryItem
		{
			Upc = upc.Trim(),
			Description = description.Trim(),
			Units = units,
			Price = price,
			Size = size.Trim(),
			CreatedAtUtc = DateTime.UtcNow
		};

		await database.InsertAsync(item);
		return await GetInventoryCountAsync();
	}

	public async Task<int> GetInventoryCountAsync()
	{
		await InitializeAsync();
		return await database.Table<InventoryItem>().CountAsync();
	}

	private async Task SeedUsersAsync()
	{
		var count = await database.Table<UserRecord>().CountAsync();
		if (count > 0)
		{
			return;
		}

		var users = await Task.WhenAll(
			CreateSeedUserAsync("System Administrator", "admin", "admin123"),
			CreateSeedUserAsync("Demo User", "demo", "demo123"));

		await database.InsertAllAsync(users);
	}

	private async Task SeedInventoryAsync()
	{
		var count = await database.Table<InventoryItem>().CountAsync();
		if (count > 0)
		{
			return;
		}

		await database.InsertAllAsync(new[]
		{
			new InventoryItem
			{
				Upc = "000111222333",
				Description = "Notebook",
				Units = 12,
				Price = 3.49,
				Size = "Each",
				CreatedAtUtc = DateTime.UtcNow
			},
			new InventoryItem
			{
				Upc = "000111222444",
				Description = "Pencil Pack",
				Units = 25,
				Price = 1.99,
				Size = "Pack",
				CreatedAtUtc = DateTime.UtcNow
			},
			new InventoryItem
			{
				Upc = "000111222555",
				Description = "USB Cable",
				Units = 8,
				Price = 6.99,
				Size = "Each",
				CreatedAtUtc = DateTime.UtcNow
			}
		});
	}

	private static async Task<UserRecord> CreateSeedUserAsync(string name, string username, string password)
	{
		var (salt, hash) = await Task.Run(() => CreatePasswordHash(password));
		return new UserRecord
		{
			Name = name,
			Username = NormalizeUsername(username),
			PasswordSalt = salt,
			PasswordHash = hash,
			CreatedAtUtc = DateTime.UtcNow
		};
	}

	private static (string Salt, string Hash) CreatePasswordHash(string password)
	{
		var saltBytes = RandomNumberGenerator.GetBytes(SaltBytes);
		var hashBytes = Rfc2898DeriveBytes.Pbkdf2(
			password,
			saltBytes,
			PasswordIterations,
			HashAlgorithmName.SHA256,
			HashBytes);

		return (Convert.ToBase64String(saltBytes), Convert.ToBase64String(hashBytes));
	}

	private static bool VerifyPassword(string password, string salt, string expectedHash)
	{
		var saltBytes = Convert.FromBase64String(salt);
		var actualHash = Rfc2898DeriveBytes.Pbkdf2(
			password,
			saltBytes,
			PasswordIterations,
			HashAlgorithmName.SHA256,
			HashBytes);

		var expectedHashBytes = Convert.FromBase64String(expectedHash);
		return CryptographicOperations.FixedTimeEquals(actualHash, expectedHashBytes);
	}

	private static string NormalizeUsername(string username)
	{
		return username.Trim().ToLowerInvariant();
	}
}
