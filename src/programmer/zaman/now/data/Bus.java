package programmer.zaman.now.data;

public class Bus implements Car{
    @Override
    public void Drive() {
        System.out.println("Bus is driving");
    }

    @Override
    public int getTier() {
        return 8;
    }

    @Override
    public String getBrand() {
        return "HINO";
    }

    @Override
    public boolean isMaintenance() {
        return false;
    }

    @Override
    public boolean isBig(){
        return true;
    }
}
