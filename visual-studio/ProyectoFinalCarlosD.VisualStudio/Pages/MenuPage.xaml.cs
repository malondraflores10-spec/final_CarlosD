using ProyectoFinalCarlosD.VisualStudio.Services;

namespace ProyectoFinalCarlosD.VisualStudio.Pages;

public partial class MenuPage : ContentPage
{
	private readonly DatabaseService databaseService;

	public MenuPage(DatabaseService databaseService)
	{
		this.databaseService = databaseService;
		InitializeComponent();
	}

	private async void OnInventoryClicked(object? sender, EventArgs e)
	{
		await Navigation.PushAsync(new InventoryPage(databaseService));
	}

	private async void OnUsersClicked(object? sender, EventArgs e)
	{
		await Navigation.PushAsync(new UsersPage(databaseService));
	}

	private async void OnExitClicked(object? sender, EventArgs e)
	{
		await Navigation.PopToRootAsync();
	}
}
