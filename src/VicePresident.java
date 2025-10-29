public class VicePresident extends Manager{

    VicePresident(String name){
        super(name);
    }

    public void sayHello(String name){
        System.out.println("Hello "+name+" i'm is VP "+ this.name);
    }

}
