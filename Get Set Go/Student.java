class Studentinfo {
    private String name;
    private int age;
    // setter method to set value
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Invalid Age");
        }
    }
}
public String gertName() {
    return name;
}
public int getAge() {
    return age;
}
public class Student {
    public static void main(String[] args) {
        Studentinfo s1 = new Studentinfo();
        s1.setName("Galeed");
        s1.setAge(12);
        //using getter method to get values of private data
        System.out.println("Name: " + s1.getName());
        System.out.println("Age: " + s1.getAge());
    }
}