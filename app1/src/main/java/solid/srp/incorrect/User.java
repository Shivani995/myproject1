package solid.srp.incorrect;

import java.io.FileWriter;
import java.io.IOException;

public class User {
    private int userId;
    private String userName;
    private float salary;

    public User(int userId, String userName, float salary) {
        this.userId = userId;
        this.userName = userName;
        this.salary = salary;
    }

    public int getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }

}
