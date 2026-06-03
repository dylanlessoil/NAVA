
// WEAPON

package game.core;

// TODO : generation

public class Weapon extends Item implements Storable, Equippable
{
    // ------------------- FIELDS -------------------

    private final int damage;

    // ---------------- CONSTRUCTORS ----------------

    public Weapon()
    {
        super();
        damage = 0;
    }

    // ------------------ METHODS -------------------

    @Override
    public Class<? extends Storable> storageKey()
    {
        return Weapon.class;
    }

    @Override
    public Class<? extends Equippable> equipmentKey()
    {
        return Weapon.class;
    }

    // ------------ ACCESSORS / MUTATORS ------------
    // ----------------- DEBUGGING ------------------
}