
// STORAGE

package game.core;

import java.util.*;

/**
 * <p>Storage class. Represents a categorized container for {@code Storable} items.
 * <p>Maintains buckets for each registered storable {@code Class}, such as {@code Weapon}, {@code Armor}, and
 * {@code Junk}.
 * <p>Provides API logic for adding, removing, querying, and retrieving {@code Storage} items.
 */
public final class Storage
{
    // ------------------- FIELDS -------------------

    /**
     * <p>A map of each storable {@code Class} to its bucket.
     * <p>Each key is a registered storable {@code Class}, and each value is the {@code List} (bucket) that stores
     * instances of that class.
     */
    private final Map<Class<? extends Storable>, List<Storable>> buckets;

    // ---------------- CONSTRUCTORS ----------------

    /**
     * <p>Constructs a new {@code Storage} instance and initializes its buckets.
     * <p>By default, creates empty buckets for {@code Weapon}, {@code Armor}, and {@code Junk} classes.
     */
    public Storage()
    {
        buckets = new HashMap<>();
        register(Weapon.class);
        register(Armor.class);
        register(Junk.class);
    }

    // --------------- PUBLIC METHODS ---------------

    /**
     * Adds the specified {@code Storable} item to its bucket.
     *
     * @param item the specified {@code Storable}
     */
    public void add(Storable item)
    {
        bucketOf(item).add(item);
    }

    /**
     * Removes the specified {@code Storable} item from its bucket, if present.
     *
     * @param item the specified {@code Storable}
     */
    public void remove(Storable item)
    {
        bucketOf(item).remove(item);
    }

    /**
     * Returns whether the specified {@code Storable} item is in its bucket.
     *
     * @param item the specified {@code Storable}
     * @return whether {@code boolean} the item is in its bucket
     */
    public boolean contains(Storable item)
    {
        return bucketOf(item).contains(item);
    }

    // -------------- PRIVATE METHODS ---------------

    /**
     * Registers a new bucket for the specified storable {@code Class} (key).
     *
     * @param key the specified {@code Class}
     */
    private void register(Class<? extends Storable> key)
    {
        buckets.put(key, new ArrayList<>());
    }

    /**
     * Returns the {@code List} (bucket) for the specified storable {@code Class} (key).
     *
     * @param key the specified {@code Class}
     * @return the reference to the {@code List} (bucket)
     * @throws IllegalArgumentException if the bucket is not registered
     */
    private List<Storable> bucket(Class<? extends Storable> key)
    {
        List<Storable> list = buckets.get(key);
        if (list == null) throw new IllegalArgumentException("cannot find bucket: " + key.getSimpleName());
        return list;
    }

    /**
     * Returns the {@code List} (bucket) for the specified {@code Storable} item.
     *
     * @param item the specified {@code Storable}
     * @return the reference to the {@code List} (bucket)
     */
    private List<Storable> bucketOf(Storable item)
    {
        return bucket(item.storageKey());
    }

    // ------------ ACCESSORS / MUTATORS ------------

    /**
     * Returns the {@code Storable} item at the specified index within the bucket for the given {@code Class} (key).
     *
     * @param key the specified {@code Class}
     * @param index the specified index {@code int}
     * @return the reference to the {@code Storable}
     * @throws IndexOutOfBoundsException if the index is invalid
     */
    public Storable get(Class<? extends Storable> key, int index)
    {
        List<Storable> bucket = bucket(key);
        if (index >= 0 && index < bucket.size()) return bucket.get(index);
        throw new IndexOutOfBoundsException("OOB at " + key.getSimpleName() + " index: " + index);
    }

    /**
     * Returns an unmodifiable {@code List} (bucket) for the specified storable {@code Class} (key).
     *
     * @param key the specified {@code Class}
     * @return the unmodifiable {@code List} (bucket)
     */
    public List<Storable> getList(Class<? extends Storable> key)
    {
        return Collections.unmodifiableList(bucket(key));
    }

    /**
     * Returns the number of storable items in the bucket for the specified {@code Class} (key).
     *
     * @param key the specified {@code Class}
     * @return the number {@code int} of storable items in the bucket
     */
    public int getNumberOf(Class<? extends Storable> key)
    {
        return bucket(key).size();
    }

    /**
     * Returns the total number of storable items in all buckets.
     *
     * @return the total number {@code int} of storable items
     */
    public int getNumberOfItems()
    {
        return buckets.values()
                      .stream()
                      .mapToInt(List::size)
                      .sum();
    }

    // ----------------- DEBUGGING ------------------
}