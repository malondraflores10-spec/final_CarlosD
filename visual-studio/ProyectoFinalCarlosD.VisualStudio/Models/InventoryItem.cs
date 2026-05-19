using SQLite;

namespace ProyectoFinalCarlosD.VisualStudio.Models;

public sealed class InventoryItem
{
	[PrimaryKey, AutoIncrement]
	public int Id { get; set; }

	[NotNull]
	public string Upc { get; set; } = string.Empty;

	[NotNull]
	public string Description { get; set; } = string.Empty;

	public int Units { get; set; }

	public double Price { get; set; }

	[NotNull]
	public string Size { get; set; } = string.Empty;

	public DateTime CreatedAtUtc { get; set; } = DateTime.UtcNow;
}
