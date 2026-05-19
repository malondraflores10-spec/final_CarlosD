using ProyectoFinalCarlosD.VisualStudio.Pages;
using ProyectoFinalCarlosD.VisualStudio.Services;

namespace ProyectoFinalCarlosD.VisualStudio;

public partial class App : Application
{
	private readonly DatabaseService databaseService;

	public App(DatabaseService databaseService)
	{
		this.databaseService = databaseService;
		InitializeComponent();
	}

	protected override Window CreateWindow(IActivationState? activationState)
	{
		return new Window(new NavigationPage(new LoginPage(databaseService)));
	}
}
