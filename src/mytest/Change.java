package mytest;

public class Change {
    boolean success = false;

    String id;

    String password;

    public void setID(String string) {
        this.id = string;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getID() {
        return this.id;
    }

    public String getPassword() {
        return this.password;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public boolean getSuccess() {
        return this.success;
    }
}
