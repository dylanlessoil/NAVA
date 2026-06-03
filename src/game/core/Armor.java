
// ARMOR

package game.core;

// TODO : generation

public class Armor extends Item implements Storable, Equippable
{
    // ------------------- FIELDS -------------------

    private final int reduction;

    // ---------------- CONSTRUCTORS ----------------

    public Armor()
    {
        super();
        reduction = 0;
    }

    // ------------------ METHODS -------------------

    @Override
    public Class<? extends Storable> storageKey()
    {
        return Armor.class;
    }

    @Override
    public Class<? extends Equippable> equipmentKey()
    {
        return Armor.class;
    }

    // ------------ ACCESSORS / MUTATORS ------------
    // ----------------- DEBUGGING ------------------
}