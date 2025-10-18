//package org.example;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.Table;
//
//public class Student {
//
//     private int rollNo;
//     private String sName;
//     private int sAge ;
//
//    @Entity
//    @Table(name = "student")
//
//    public Student() {
//
//    }
//
//    public int getRollNo() {
//        return rollNo;
//    }
//
//    public void setRollNo(int rollNo) {
//        this.rollNo = rollNo;
//    }
//
//    public String getsName() {
//        return sName;
//    }
//
//    public void setsName(String sName) {
//        this.sName = sName;
//    }
//
//    public int getsAge() {
//        return sAge;
//    }
//
//    public void setsAge(int sAge) {
//        this.sAge = sAge;
//    }
//
//    @Override
//    public String toString() {
//        return "Student{" +
//                "rollNo=" + rollNo +
//                ", sName='" + sName + '\'' +
//                ", sAge=" + sAge +
//                '}';
//    }
//}


package org.example;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "student")  // optional but good practice
public class Student {

    @Id
    private int id;
    private String name;
    private int age;

    public Student() {}  // required by Hibernate

    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", age=" + age + "]";
    }
}
