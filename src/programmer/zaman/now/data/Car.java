package programmer.zaman.now.data;

public interface Car extends HasBrand, IsMaintenance {

    void Drive();
    int getTier();

    default boolean isBig(){
        return false;
    }

}
