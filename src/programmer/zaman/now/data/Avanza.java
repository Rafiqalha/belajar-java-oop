package programmer.zaman.now.data;

public class Avanza implements Car{

    @Override
    public void Drive(){
        System.out.println("Avanza Drive");
    }

    @Override
    public int getTier(){
        return 4;
    }

    @Override
    public String getBrand(){
        return "Toyota";
    }

    @Override
    public boolean isMaintenance(){
        return false;
    }
}
