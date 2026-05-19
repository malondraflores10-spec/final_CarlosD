using ProyectoFinalCarlosD.VisualStudio.Services;

namespace ProyectoFinalCarlosD.VisualStudio.Pages;

public partial class InventoryPage : ContentPage
{
	private readonly DatabaseService databaseService;

	public InventoryPage(DatabaseService databaseService)
	{
		this.databaseService = databaseService;
		InitializeComponent();
	}

	protected override async void OnAppearing()
	{
		base.OnAppearing();
		await RefreshCountAsync();
	}

	private async void OnSaveClicked(object? sender, EventArgs e)
	{
		MessageLabel.TextColor = Color.FromArgb("#B42318");
		MessageLabel.Text = string.Empty;

		var upc = UpcEntry.Text ?? string.Empty;
		var description = DescriptionEntry.Text ?? string.Empty;
		var size = SizeEntry.Text ?? string.Empty;

		if (string.IsNullOrWhiteSpace(upc) ||
			string.IsNullOrWhiteSpace(description) ||
			string.IsNullOrWhiteSpace(size))
		{
			MessageLabel.Text = "Complete UPC, description, and size.";
			return;
		}

		if (!int.TryParse(UnitsEntry.Text, out var units) || units < 0)
		{
			MessageLabel.Text = "Units must be a whole number.";
			return;
		}

		if (!double.TryParse(PriceEntry.Text, out var price) || price < 0)
		{
			MessageLabel.Text = "Price must be a valid number.";
			return;
		}

		var count = await databaseService.AddInventoryItemAsync(upc, description, units, price, size);
		CountLabel.Text = $"Inventory records: {count}";
		ClearForm();

		MessageLabel.TextColor = Color.FromArgb("#166534");
		MessageLabel.Text = "Item saved.";
	}

	private async void OnGoBackClicked(object? sender, EventArgs e)
	{
		await Navigation.PopAsync();
	}

	private async Task RefreshCountAsync()
	{
		var count = await databaseService.GetInventoryCountAsync();
		CountLabel.Text = $"Inventory records: {count}";
	}

	private void ClearForm()
	{
		UpcEntry.Text = string.Empty;
		DescriptionEntry.Text = string.Empty;
		UnitsEntry.Text = string.Empty;
		PriceEntry.Text = string.Empty;
		SizeEntry.Text = string.Empty;
	}
}
