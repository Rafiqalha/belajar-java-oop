package programmer.zaman.now.application;

import programmer.zaman.now.data.LoginRequest;

public class RecordApp {
    public static void main(String[] args) {

        LoginRequest loginRequest = new LoginRequest("Rafiq", "Rahasia");

        System.out.println(loginRequest.Username());
        System.out.println(loginRequest.Password());
        System.out.println(loginRequest);

        System.out.println(new LoginRequest("Rafiq", "Rahasia"));
        System.out.println(new LoginRequest());

    }
}
