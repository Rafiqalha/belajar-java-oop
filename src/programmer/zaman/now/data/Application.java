package programmer.zaman.now.data;

public class Application {

    public static final int Processor;

    static {
        System.out.println("Mengakses class Application");
        Processor = Runtime.getRuntime().availableProcessors();
    }
}
