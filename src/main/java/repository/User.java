package repository;

public class User {
    private String name;
    private double balance;
    private String email;
    private String country;

    // Este constructor es el que te está dando el error en rojo
    public User(String name, double balance, String email, String country) {
        this.name = name;
        this.balance = balance;
        this.email = email;
        this.country = country;
    }

    public String getName() { return name; }
    public double getBalance() { return balance; }
    public String getEmail() { return email; }
    public String getCountry() { return country; }
}