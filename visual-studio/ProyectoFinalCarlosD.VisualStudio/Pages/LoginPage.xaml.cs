using ProyectoFinalCarlosD.VisualStudio.Services;

namespace ProyectoFinalCarlosD.VisualStudio.Pages;

public partial class LoginPage : ContentPage
{
	private readonly DatabaseService databaseService;

	public LoginPage(DatabaseService databaseService)
	{
		this.databaseService = databaseService;
		InitializeComponent();
	}

	protected override async void OnAppearing()
	{
		base.OnAppearing();
		await databaseService.InitializeAsync();
		PasswordEntry.Text = string.Empty;
	}

	private async void OnLoginClicked(object? sender, EventArgs e)
	{
		await LoginAsync();
	}

	private async void OnPasswordCompleted(object? sender, EventArgs e)
	{
		await LoginAsync();
	}

	private async Task LoginAsync()
	{
		MessageLabel.Text = string.Empty;

		var username = UsernameEntry.Text ?? string.Empty;
		var password = PasswordEntry.Text ?? string.Empty;

		if (string.IsNullOrWhiteSpace(username) || string.IsNullOrWhiteSpace(password))
		{
			MessageLabel.Text = "Enter username and password.";
			return;
		}

		var isValid = await databaseService.ValidateLoginAsync(username, password);
		if (!isValid)
		{
			MessageLabel.Text = "Invalid username or password.";
			return;
		}

		await Navigation.PushAsync(new MenuPage(databaseService));
	}
}
