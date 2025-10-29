public class PolymorphismApp {
    public static void main(String[] args) {

        Employee employee = new Employee("Rafiq");
        employee.sayHello("Arya");

        employee = new Manager("Alha");
        employee.sayHello("Haris");

        employee = new VicePresident("Andriansyah");
        employee.sayHello("Niam");

        sayHello(new Manager("Rafiq"));
        sayHello(new VicePresident("Alha"));
        sayHello(new VicePresident("Haris"));
    }

    static void sayHello(Employee employee){

        if(employee instanceof VicePresident){
            VicePresident vicePresident = (VicePresident) employee;
            System.out.println("Hello VP "+ vicePresident.name);
        } else if(employee instanceof Manager){
            Manager manager = (Manager) employee;
            System.out.println("Hello Manager "+ manager.name);
        } else {
            System.out.println("Hello Employee"+ employee.name);
        }
    }
}
