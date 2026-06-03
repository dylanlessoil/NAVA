
// EQUIPMENT

package game.core;

import java.util.*;

    /**
     * <p>Equipment class. Represents a categorized container for {@code Equippable} items.
     * <p>Maintains slots for each equippable {@code Class}, such as {@code Weapon}, {@code Armor}, and {@code Junk}.
     * <p>Provides API logic for equipping, unequipping, querying, and retrieving {@code Equipment} items.
     */
public final class Equipment
{
    // ------------------- FIELDS -------------------

    /**
     * <p>A map of each equippable {@code Class} to its slot.
     * <p>Each key is an equippable {@code Class}, and each value is the {@code Equippable} item (if any) in that slot.
     */
    private final Map<Class<? extends Equippable>, Equippable> slots;

    // ---------------- CONSTRUCTORS ----------------

    /**
     * Constructs a new {@code Equipment} instance with empty slots.
     */
    public Equipment()
    {
        slots = new HashMap<>();
    }

    // --------------- PUBLIC METHODS ---------------

    /**
     * Equips the specified {@code Equippable} item to its slot.
     *
     * @param item the specified {@code Equippable}
     */
    public void equip(Equippable item)
    {
        slots.put(item.equipmentKey(), item);
    }

    /**
     * Unequips the item for the specified {@code Class} (key) from its slot, if any.
     *
     * @param key the specified {@code Class}
     */
    public void unequip(Class<? extends Equippable> key)
    {
        slots.remove(key);
    }

    /**
     * Returns whether the slot for the specified {@code Class} (key) is occupied.
     *
     * @param key the specified {@code Class}
     * @return whether {@code boolean} the slot is occupied
     */
    public boolean isEquipped(Class<? extends Equippable> key)
    {
        return slots.get(key) != null;
    }

    // -------------- PRIVATE METHODS ---------------
    // ------------ ACCESSORS / MUTATORS ------------

    /**
     * Returns the {@code Equippable} item in the slot for the specified {@code Class} (key), if any.
     *
     * @param key the specified {@code Class}
     * @return the reference to the {@code Equippable}, or {@code null} if none is equipped
     */
    public Equippable get(Class<? extends Equippable> key)
    {
        return slots.get(key);
    }

    // ----------------- DEBUGGING ------------------
}