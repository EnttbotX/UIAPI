package x.Entt.UIAPI.Inventories;

import static x.Entt.UIAPI.Inventories.InvType.register;

public final class InvTypes {

    private InvTypes() {}

    public static void initialize() {
    }

    public static final Chest CHEST = register(new Chest());
    public static final Dispenser DISPENSER = register(new Dispenser());
    public static final Dropper DROPPER = register(new Dropper());
    public static final Hopper HOPPER = register(new Hopper());
    public static final Anvil ANVIL = register(new Anvil());
    public static final Furnace FURNACE = register(new Furnace("FURNACE"));
    public static final Furnace BLAST_FURNACE = register(new Furnace("BLAST_FURNACE"));
    public static final Furnace SMOKER = register(new Furnace("SMOKER"));
    public static final Workbench WORKBENCH = register(new Workbench());
    public static final Brewing BREWING = register(new Brewing());
    public static final Enchanting ENCHANTING = register(new Enchanting());
    public static final Grindstone GRINDSTONE = register(new Grindstone());
    public static final Cartography CARTOGRAPHY = register(new Cartography());
    public static final Loom LOOM = register(new Loom());
    public static final Stonecutter STONECUTTER = register(new Stonecutter());
    public static final Beacon BEACON = register(new Beacon());
    public static final Smithing SMITHING = register(new Smithing());
}