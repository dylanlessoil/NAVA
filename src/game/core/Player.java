
// PLAYER

package game.core;

import java.util.List;

public class Player
{
    // ---------------- DATA MEMBERS ---------------- todo : stats map

    private final ItemManager itemManager;
    private int strength;
    private int endurance;
    private int agility;
    private int intellect;

    // ---------------- CONSTRUCTORS ----------------

    public Player()
    {
        itemManager = new ItemManager();
        strength = 0;
        endurance = 0;
        agility = 0;
        intellect = 0;
    }

    // ------------------ METHODS -------------------

    public boolean addToInventory(Storable item)
    {
        return itemManager.addToInventory(item);
    }

    public boolean removeFromInventory(Storable item)
    {
        return itemManager.removeFromInventory(item);
    }

    public boolean putIntoStash(Storable item)
    {
        return itemManager.putIntoStash(item);
    }

    public boolean takeFromStash(Storable item)
    {
        return itemManager.takeFromStash(item);
    }

    public boolean equip(Equippable item)
    {
        return itemManager.equip(item);
    }

    public boolean unequip(Class<? extends Equippable> type)
    {
        return itemManager.unequip(type);
    }

    // ------------ ACCESSORS / MUTATORS ------------

    public int getStrength()
    {
        return strength;
    }

    public int getEndurance()
    {
        return endurance;
    }

    public int getAgility()
    {
        return agility;
    }

    public int getIntellect()
    {
        return intellect;
    }

    public Equippable getEquipped(Class<? extends Equippable> type)
    {
        return itemManager.getEquipped(type);
    }

    public List<Storable> getList(StorageSlot slot, Class<? extends Storable> type)
    {
        return itemManager.getList(slot, type);
    }

    public Storable get(StorageSlot slot, Class<? extends Storable> type, int index)
    {
        return itemManager.get(slot, type, index);
    }

    public int getNumberOf(StorageSlot slot, Class<? extends Storable> type)
    {
        return itemManager.getNumberOf(slot, type);
    }

    public int getNumberOfItems(StorageSlot slot)
    {
        return itemManager.getNumberOfItems(slot);
    }

    // ----------------- DEBUGGING ------------------
}