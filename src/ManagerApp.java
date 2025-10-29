public class ManagerApp {
    public static void main(String[] args) {

    Manager manager = new Manager("Rafiq");
    manager.sayHello("Arya");

    VicePresident vicePresident = new VicePresident("Alha");
    vicePresident.sayHello("Harits");

        System.out.println(manager);
        System.out.println(manager.toString());

    }
}
