package courier;

import java.util.concurrent.ThreadLocalRandom;

public class Courier {
    private String login;
    private String password;
    private String firstName;

    public Courier(String login, String password, String firstName) {
        this.login = login;
        this.password = password;
        this.firstName = firstName;
    }
    public static Courier random(){
        String loginCourier = "Nook" + ThreadLocalRandom.current().nextInt(1000, 100_100000);
        return new Courier(loginCourier, "123", "Smith");
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public String getFirstName() {
        return firstName;
    }
}
