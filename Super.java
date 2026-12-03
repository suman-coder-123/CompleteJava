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
public class Super {

    public static void main(String[] args) {
        
        // final int age = 20;
        // System.out.println(age);

        // age = 25;
        // System.out.println(age);
    }
}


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


final class Bank {
    void  show() {
        System.out.println("welcome");
    }
}


// class SBI extends Bank {

// }