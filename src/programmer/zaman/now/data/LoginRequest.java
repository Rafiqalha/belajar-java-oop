package programmer.zaman.now.data;

public record LoginRequest(String Username, String Password) {

    public LoginRequest {
        System.out.println("Membuat Object LoginRequest");
    }

    public LoginRequest (String username) {
        this(username,"");
    }

    public LoginRequest() {
        this("","");
    }
}
