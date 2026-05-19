using SQLite;

namespace ProyectoFinalCarlosD.VisualStudio.Models;

public sealed class UserRecord
{
	[PrimaryKey, AutoIncrement]
	public int Id { get; set; }

	[NotNull]
	public string Name { get; set; } = string.Empty;

	[Indexed(Unique = true), NotNull]
	public string Username { get; set; } = string.Empty;

	[NotNull]
	public string PasswordSalt { get; set; } = string.Empty;

	[NotNull]
	public string PasswordHash { get; set; } = string.Empty;

	public DateTime CreatedAtUtc { get; set; } = DateTime.UtcNow;
}
