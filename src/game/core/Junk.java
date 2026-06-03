
// JUNK

package game.core;

// TODO : generation

public class Junk extends Item implements Storable
{
    // ------------------- FIELDS -------------------

    private final int tier;

    // ---------------- CONSTRUCTORS ----------------

    public Junk()
    {
        super();
        tier = 0;
    }

    // ------------------ METHODS -------------------

    @Override
    public Class<? extends Storable> storageKey()
    {
        return Junk.class;
    }

    // ------------ ACCESSORS / MUTATORS ------------
    // ----------------- DEBUGGING ------------------
}