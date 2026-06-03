
// STORABLE

package game.core;

public interface Storable
{
    Class<? extends Storable> storageKey();
}