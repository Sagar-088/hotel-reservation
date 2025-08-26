package model;

import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//customer
public class Customer {
    //instance variables
    private final String fname;
    private final String lname;
    private final String mail;

    // regex set the pattern so it will take only these.
    private static final String patternStr = "^(.+)@(.+)\\.(com|org|net|co)$";
    private static final Pattern pattern = Pattern.compile(patternStr);

    //check method
    public static boolean validMail(String mail) {
        Matcher m = pattern.matcher(mail);
        return m.matches();
    }
    //constructor of customer
    public Customer(String fname, String lname, String mail) {
        if (!validMail(mail)) {
            throw new IllegalArgumentException("Error: Invalid email ");
        }
        this.fname = fname;
        this.lname = lname;
        this.mail = mail;
    }
    //to get email
    public String getEmail() {
        return mail;
    }
    //euqals method
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Customer c = (Customer) obj;
        return Objects.equals(mail, c.mail);
    }
    //toString().
    @Override
    public String toString() {
        return "first-Name:- " + fname + "\tlast-Name:- " + lname + "\temail:- " + mail;
    }
    //hashcode
    @Override
    public int hashCode() {
        return Objects.hash(mail);
    }
}
