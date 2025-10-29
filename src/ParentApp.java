public class ParentApp {
    public static void main(String[] args) {

        Child child = new Child();
        child.name = "Rafiq";
        System.out.println(child.name);
        child.doIt();

        Parent parent = (Parent) child;
        parent.doIt();
        System.out.println(parent.name);


    }
}
