//  /**
//   * Super
//   */
//  public class Super {
 
//     public static void main(String[] args) {
//         System.out.println("super keyword");

//         Student s = new Student();
//         // s.show();
//     }
//  }

//  class Parent {

//        Parent () {
//         System.out.println("this is parent constructor");
//     }
//     String name = "father";

//     void show () {
//         System.out.println("this is parent class ");
//     }

 


//  }

//  class Student extends  Parent {


//     Student () {
//         super();
//         System.out.println("this is student constructor ");
//     }


//     String name = "suman";


//     void show() {
//          super.show();
//         System.out.println("this is child class ");
//     }




//     // void display () {
//     //     System.out.println("student name " + name);
//     //     System.out.println("parent name " + super.name);
//     // }

//  }




/**
 * Super
 */
// public class Super {

//     public static void main(String[] args) {
        
        // final int age = 20;
        // System.out.println(age);

        // age = 25;
        // System.out.println(age);
//     }
// }


// class Parent {
//     final void rules () {
//         System.out.println("follow this");
//     }
// }

// class Student extends  Parent {
//     void rules() {
//         System.out.println("this also ");
//     }
// }


// final class Bank {
//     void  show() {
//         System.out.println("welcome");
//     }
// }


// class SBI extends Bank {

// }





/**
 * Super
 */
public class Super {

    public static void main(String[] args) {
        System.out.println("static");

        // Student s1 = new Student(101, "suman");
        // s1.display();

        // Person p1 = new Person();
        // Person p2 = new Person();

        // College.Department d = new College.Department();
        // d.display();


        int result = calculator.add(12, 34);
        int result1 = calculator.multiple(10, 20);

        System.out.println( "addition " + result);
        System.out.println( "multiple" +  result1);
        System.out.println(calculator.multiple(20, 30));





    }
}
// class Student {
//     int roll;
//     String name;
//     String college = "IIM";

//     Student (int roll , String name) {
//         this.roll = roll;
//         this.name = name;
//     }

//     void display() {
//         System.out.println("Roll no : " + roll);
//         System.out.println("Name : " + name);
//         System.out.println("College : " + college);
//     }

// }
    class calculator {
        static int add (int a , int b) {
            return a +b ;
        }

        static  int multiple (int a , int b) {
            return a *b;
        }
    }


    // class Person {
    //     static String college ;

    //     static {
    //         college = "IIM";
    //         System.out.println("static block executed");
    //     }

    //     Person() {
    //         System.out.println("constructor executes");
    //     }

    // }


    class College {
        static  class Department {
            void display() {
                System.out.println("computer science ");
            }
        }
    }



