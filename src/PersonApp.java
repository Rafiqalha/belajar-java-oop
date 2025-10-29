public class PersonApp {
    public static void main(String[] args) {

        Person Person1 = new Person("Rafiq", "Malang");
        Person Person2 = new Person("Rafiq");
        Person Person3 = new Person();
        Person1.sayHello("Arya");


        System.out.println("Nama\t: " + Person1.name);
        System.out.println("Addres\t: " + Person1.address);
        System.out.println("Country\t: " + Person1.country);

        System.out.println();
    }
}
