
// GAME STATE

package game.core;

import java.util.List;

public class GameState
{
    // ---------------- DATA MEMBERS ---------------- todo

    private final Player player;
    private Item selectedItem;
    private List<? extends Item> selectedItemList;

    // ---------------- CONSTRUCTORS ----------------

    public GameState()
    {
        player = new Player();
        selectedItem = null;
        selectedItemList = null;
    }

// ------------------ METHODS -------------------

    public boolean addToInventory(Storable item)
    {
        return player.addToInventory(item);
    }

    public boolean removeFromInventory(Storable item)
    {
        return player.removeFromInventory(item);
    }

    public boolean putIntoStash(Storable item)
    {
        return player.putIntoStash(item);
    }

    public boolean takeFromStash(Storable item)
    {
        return player.takeFromStash(item);
    }

    public boolean equip(Equippable item)
    {
        return player.equip(item);
    }

    public boolean unequip(Class<? extends Equippable> type)
    {
        return player.unequip(type);
    }

    // ------------ ACCESSORS / MUTATORS ------------

    public int getStrength()
    {
        return player.getStrength();
    }

    public int getEndurance()
    {
        return player.getEndurance();
    }

    public int getAgility()
    {
        return player.getAgility();
    }

    public int getIntellect()
    {
        return player.getIntellect();
    }

    public Equippable getEquipped(Class<? extends Equippable> type)
    {
        return player.getEquipped(type);
    }

    public List<Storable> getList(StorageSlot slot, Class<? extends Storable> type)
    {
        return player.getList(slot, type);
    }

    public Storable get(StorageSlot slot, Class<? extends Storable> type, int index)
    {
        return player.get(slot, type, index);
    }

    public int getNumberOf(StorageSlot slot, Class<? extends Storable> type)
    {
        return player.getNumberOf(slot, type);
    }

    public int getNumberOfItems(StorageSlot slot)
    {
        return player.getNumberOfItems(slot);
    }

    // todo : special trackers

    public Item getSelectedItem()
    {
        return selectedItem;
    }

    public List<? extends Item> getSelectedItemList()
    {
        return selectedItemList;
    }

    public void setSelectedItem(Item selectedItem)
    {
        this.selectedItem = selectedItem;
    }

    @SuppressWarnings("unchecked")
    public <T extends Item & Storable> void setSelectedItemList(StorageSlot slot, Class<T> type)
    {
        this.selectedItemList = (List<? extends Item>) (List<?>) player.getList(slot, type);
    }

    // ----------------- DEBUGGING ------------------
}