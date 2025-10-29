public class Manager extends Employee{

    Manager(String name){
        super(name);
    }
    public void sayHello(String name){
        System.out.println("Hello "+name+" i'm is Manager "+ this.name);
    }
}
