using ProyectoFinalCarlosD.VisualStudio.Services;

namespace ProyectoFinalCarlosD.VisualStudio.Pages;

public partial class UsersPage : ContentPage
{
	private readonly DatabaseService databaseService;

	public UsersPage(DatabaseService databaseService)
	{
		this.databaseService = databaseService;
		InitializeComponent();
	}

	private async void OnSaveClicked(object? sender, EventArgs e)
	{
		MessageLabel.TextColor = Color.FromArgb("#B42318");
		MessageLabel.Text = string.Empty;

		var name = NameEntry.Text ?? string.Empty;
		var username = UsernameEntry.Text ?? string.Empty;
		var password = PasswordEntry.Text ?? string.Empty;

		if (string.IsNullOrWhiteSpace(name) ||
			string.IsNullOrWhiteSpace(username) ||
			string.IsNullOrWhiteSpace(password))
		{
			MessageLabel.Text = "Complete name, username, and password.";
			return;
		}

		var saved = await databaseService.AddUserAsync(name, username, password);
		if (!saved)
		{
			MessageLabel.Text = "Username already exists.";
			return;
		}

		ClearForm();
		MessageLabel.TextColor = Color.FromArgb("#166534");
		MessageLabel.Text = "User saved.";
	}

	private async void OnGoBackClicked(object? sender, EventArgs e)
	{
		await Navigation.PopAsync();
	}

	private void ClearForm()
	{
		NameEntry.Text = string.Empty;
		UsernameEntry.Text = string.Empty;
		PasswordEntry.Text = string.Empty;
	}
}
