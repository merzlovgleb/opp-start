package Papka;

public class User {
    public String eyeColor;
    public String name;
    public String hairColor;
    public int height;
    public double weight;
    public int age;
    public boolean sex;
    public int money;

    public User(String eyeColor, String userName, String hairColor, int height, double weight, int age, boolean sex, int money) {
        this.eyeColor = eyeColor;
        name = userName;
        this.hairColor = hairColor;
        this.height = height;
        this.weight = weight;
        this.age = age;
        this.sex = sex;
        this.money = money;
    }

    public void move() {
    }

    public void eat() {
    }

    public void drink() {
    }

    public void pizditGeev() throws Exception {
        System.out.println(name + " любит пиздить ЛГБТшников. ");
        throw new Exception();
    }


}
