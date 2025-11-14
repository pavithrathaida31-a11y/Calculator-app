package Assessment;

import java.util.Scanner;

public class Person {


        String name;
        int age;
        Person(String name, int age){
            this.name=name;
            this.age=age;
        }



        static void main(String[] args){

            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the name:");
            String name=sc.next();
            System.out.println("Enter the age:");
            int age = sc.nextInt();
            Person p= new Person(name,age);

            System.out.println("Name:"+p.name);
            System.out.println("age:"+p.age);
        }
    }









