package com.example.model;
//double shit
/**
 * User java file
 * @since 9-1-26
 *
 */
public class User {
    private int id;
    private String name;

    public User(int id, String name) {
        this.id=id;
        this.name=name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    /**
     *
     * toString() returns all information about user id,name
     */

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static void main(String[] args) {
        User user=new User(10001,"sai");
        System.out.println(user);
    }
}
