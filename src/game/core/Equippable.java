
// EQUIPPABLE

package game.core;

public interface Equippable extends Storable
{
    Class<? extends Equippable> equipmentKey();
}