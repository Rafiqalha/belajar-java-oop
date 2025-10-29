package programmer.zaman.now.application;

import programmer.zaman.now.data.LoginRequest;
import programmer.zaman.now.error.ValidationException;
import programmer.zaman.now.util.ValidationUtil;

import javax.xml.validation.Validator;

public class ValidationApp {
    public static void main(String[] args) {


        LoginRequest loginRequest = new LoginRequest("Rafiq", "123");

        try {
            ValidationUtil.validate(loginRequest);
            System.out.println("Data Valid");
        } catch (ValidationException | NullPointerException e){
            System.out.println("Data Tidak Valid : "+ e.getMessage());
        } finally{
            System.out.println("Selalu di eksekusi");
        }

        LoginRequest loginRequest2 = new LoginRequest("Rafiq", "123");
        ValidationUtil.validateRuntime(loginRequest2);
    }
}
