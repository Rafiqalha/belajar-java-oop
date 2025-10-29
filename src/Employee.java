public class Employee {
    String name;

    Employee(String name){
        this.name = name;
    }

    public void sayHello(String name){
        System.out.println("Hello "+name+" i'm is Employee "+ this.name);
    }
}
