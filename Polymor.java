public class Polymor {
    public static void main(String[] args) {
        System.out.println("poylmorphism");

        // Student s = new Student();

        // s.display("suman");
        // s.display(101);
        // s.display("suman" , 102);


        Person p ;

        p = new Student();
        p.role();


        p = new Teacher();
        p.role();

        p = new Person();
        p.role();
    }
}



// class Student {
//     void display(String name) {
//         System.out.println("name : " + name);
//     }

//     void display(int roll) {
//         System.out.println("Roll no : "+ roll);
//     }

//     void display(String name , int roll) {
//         System.out.println("name : " + name);
//         System.out.println("roll no : " + roll);
//     }
// }


// this is parent class 
class Person {
    void role (){
        System.out.println("I am a person");
    }
}



class Student extends Person {
    void role () {
        System.out.println("i am a student ");
    }
}

class Teacher extends Person{
    void role () {
        System.out.println("i am a teacher");
    }
}






