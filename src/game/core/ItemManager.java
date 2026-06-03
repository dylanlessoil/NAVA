
// ITEM MANAGER

package game.core;

import java.util.EnumMap;
import java.util.Map;
import java.util.List;

/**
 * <p>Item Manager class. Represents the control center for {@code Item} management.
 * <p>Manages all {@code Storable} and {@code Equippable} item containers for the player, including the inventory, the
 * stash, and the equipment slots.
 * <p>Provides API logic for adding, removing, moving, equipping, unequipping, querying and retrieving {@code Equipment}
 * and {@code Storage} items.
 */
public final class ItemManager
{
    // ------------------- FIELDS -------------------

    private final Equipment equipment;
    /**
     * A map of each {@code StorageSlot} to its {@code Storage} instance.
     */
    private final Map<StorageSlot, Storage> storages;
    /**
     * A map of each {@code StorageSlot} to its capacity limit ({@code int}).
     */
    private final Map<StorageSlot, Integer> capacity;

    // ---------------- CONSTRUCTORS ----------------

    /**
     * Constructs a new {@code ItemManager} instance with empty {@code Equipment} and {@code Storage} containers, and
     * default capacity limits.
     */
    public ItemManager()
    {
        equipment = new Equipment();
        storages = new EnumMap<>(StorageSlot.class);
        capacity = new EnumMap<>(StorageSlot.class);
        storages.put(StorageSlot.INVENTORY, new Storage());
        storages.put(StorageSlot.STASH, new Storage());
        capacity.put(StorageSlot.INVENTORY, 10);
        capacity.put(StorageSlot.STASH, 5);
    }

    // --------------- PUBLIC METHODS --------------- todo

    /**
     * Attempts to add the specified {@code Storable} item to the inventory.
     *
     * @param item the specified {@code Storable}
     * @return whether {@code boolean} the item was successfully added
     */
    public boolean addToInventory(Storable item)
    {
        if (item == null) return false;
        if (isFull(StorageSlot.INVENTORY)) return false;
        storageFor(StorageSlot.INVENTORY).add(item);
        return true;
    }

    /**
     * Attempts to remove the specified {@code Storable} item from the inventory.
     *
     * @param item the specified {@code Storable}
     * @return whether {@code boolean} the item was successfully removed
     */
    public boolean removeFromInventory(Storable item)
    {
        if (item == null) return false;
        final Storage inventory = storageFor(StorageSlot.INVENTORY);
        if (!inventory.contains(item)) return false;
        inventory.remove(item);
        return true;
    }

    /**
     * Attempts to move the specified {@code Storable} item from the inventory to the stash.
     *
     * @param item the specified {@code Storable}
     * @return whether {@code boolean} the item was successfully moved
     */
    public boolean putIntoStash(Storable item)
    {
        if (item == null) return false;
        final Storage inventory = storageFor(StorageSlot.INVENTORY);
        if (!inventory.contains(item)) return false;
        if (isFull(StorageSlot.STASH)) return false;
        storageFor(StorageSlot.STASH).add(item);
        inventory.remove(item);
        return true;
    }

    /**
     * Attempts to move the specified {@code Storable} item from the stash back to the inventory.
     *
     * @param item the specified {@code Storable}
     * @return whether {@code boolean} the item was successfully moved
     */
    public boolean takeFromStash(Storable item)
    {
        if (item == null) return false;
        final Storage stash = storageFor(StorageSlot.STASH);
        if (!stash.contains(item)) return false;
        if (isFull(StorageSlot.INVENTORY)) return false;
        storageFor(StorageSlot.INVENTORY).add(item);
        stash.remove(item);
        return true;
    }

    /**
     * Attempts to move the specified {@code Equippable} item from the inventory to its equipment slot.
     *
     * @param item the specified {@code Equippable}
     * @return whether {@code boolean} the item was successfully equipped
     */
    public boolean equip(Equippable item)
    {
        if (item == null) return false;                               // if specified item is null, returns FALSE
        final Storage inventory = storageFor(StorageSlot.INVENTORY);
        if (!inventory.contains(item)) return false;                  // if inventory does not contain, returns FALSE
        final Class<? extends Equippable> key = item.equipmentKey();
        final Equippable previous = equipment.get(key);
        inventory.remove(item);                                       // removes inventory item
        if (previous != null)                                         // if an item is already equipped...
        {
            equipment.unequip(key);                                   // ...unequips it
            inventory.add(previous);                                  // ...adds it to inventory
        }
        equipment.equip(item);                                        // equips the specified item
        return true;                                                  // returns TRUE
    }

    /**
     * Attempts to move the equippable item for the specified {@code Class} (key) from its equipment slot back to the
     * inventory.
     *
     * @param key the specified {@code Class}
     * @return whether {@code boolean} the item was successfully unequipped
     */
    public boolean unequip(Class<? extends Equippable> key)
    {
        if (key == null) return false;
        final Equippable previous = equipment.get(key);
        if (previous == null) return false;
        if (isFull(StorageSlot.INVENTORY)) return false;
        storageFor(StorageSlot.INVENTORY).add(previous);
        equipment.unequip(key);
        return true;
    }

    // -------------- PRIVATE METHODS ---------------

    /**
     * Returns the {@code Storage} for the specified {@code StorageSlot}.
     *
     * @param slot the specified {@code StorageSlot}
     * @return the reference to the {@code Storage}
     * @throws NullPointerException if the slot is {@code null}, or if its storage is {@code null}
     */
    private Storage storageFor(StorageSlot slot)
    {
        if (slot == null) throw new NullPointerException("slot is null");
        Storage storage = storages.get(slot);
        if (storage == null) throw new NullPointerException(slot + " storage is null");
        return storage;
    }

    /**
     * Returns whether the storage for the specified {@code StorageSlot} has reached capacity.
     *
     * @param slot the specified {@code StorageSlot}
     * @return whether {@code boolean} the storage is full
     * @throws IllegalStateException if the capacity is {@code null}
     */
    private boolean isFull(StorageSlot slot)
    {
        Integer cap = capacity.get(slot);
        if (cap == null) throw new IllegalStateException(slot + " capacity is null");
        return storageFor(slot).getNumberOfItems() >= cap;
    }

    // ------------ ACCESSORS / MUTATORS ------------

    /**
     * Returns the {@code Equippable} item for the specified {@code Class} (key), if any.
     *
     * @param key the specified {@code Class}
     * @return the reference to the {@code Equippable}, or {@code null} if none is equipped
     * @throws NullPointerException if the key is {@code null}
     */
    public Equippable getEquipped(Class<? extends Equippable> key)
    {
        if (key == null) throw new NullPointerException("type is null");
        return key.cast(equipment.get(key));
    }

    /**
     * Returns the {@code Equippable} item for the specified {@code Class} (key), at the given index of a certain
     * {@code StorageSlot}.
     *
     * @param slot  the specified {@code StorageSlot}
     * @param key  the specified {@code Class}
     * @param index the specified index {@code int}
     * @return the reference to the {@code Equippable}
     * @throws NullPointerException if the key is {@code null}
     */
    public Storable get(StorageSlot slot, Class<? extends Storable> key, int index)
    {
        if (key == null) throw new NullPointerException("key is null");
        return storageFor(slot).get(key, index);
    }

    /**
     * Returns a {@code List} of all storable items for the specified {@code Class} (key) for the given
     * {@code StorageSlot}.
     *
     * @param slot the specified {@code StorageSlot}
     * @param key the specified {@code Class}
     * @return the {@code List} of items
     * @throws NullPointerException if the key is {@code null}
     */
    public List<Storable> getList(StorageSlot slot, Class<? extends Storable> key)
    {
        if (key == null) throw new NullPointerException("key is null");
        return storageFor(slot).getList(key);
    }

    /**
     * Returns the number of items for the specified {@code Class} (key) for the given {@code StorageSlot}.
     *
     * @param slot the specified {@code StorageSlot}
     * @param key the specified {@code Class}
     * @return the number {@code int} of items
     * @throws NullPointerException if the key is {@code null}
     */
    public int getNumberOf(StorageSlot slot, Class<? extends Storable> key)
    {
        if (key == null) throw new NullPointerException("type is null");
        return storageFor(slot).getNumberOf(key);
    }

    /**
     * Returns the number of all items in the storage for the specified {@code StorageSlot}.
     *
     * @param slot the specified {@code StorageSlot}
     * @return the number {@code int} of items
     */
    public int getNumberOfItems(StorageSlot slot)
    {
        return storageFor(slot).getNumberOfItems();
    }

    // ----------------- DEBUGGING ------------------
}