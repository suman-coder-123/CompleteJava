/**
 * Inheritance
 */
public class Inheritance {
    public static void main(String[] args) {
        System.out.println("inheritance");



        //// single ////////////
    

        // Student s1 = new Student();

        // s1.name = "suman";
        // s1.age = 11;
        // s1.rollNo = 123;

        // s1.displayStudent();



        ///// multilevel ///////////////


        // Child c1 = new Child();

        // c1.property();
        // c1.car();
        // c1.education();


        ///////// hierarchical 
        

        // Son s2 = new Son();
        // Daughter d1 = new Daughter();


        // s2.home();
        // s2.play();

        // d1.home();
        // d1.study();



        ////////// multiple 
        


        // Student s1 = new Student();

        // s1.study();
        // s1.play();


        //////// Hybrid 
        /// 
        

        ClassMonitor monitor = new ClassMonitor();

        monitor.introduce();
        monitor.study();
        monitor.manageClass();



    }
    
}


/////////// single inheritance /////////////////

// class Person {
//     String name ;
//     int age;


//     void displayPerson() {
//         System.out.println("Name : " + name);
//         System.out.println("Age : " + age);
//     }
// }


// class Student extends Person{
//     int rollNo;

//     void displayStudent() {
//         displayPerson();
//         System.out.println("Roll no : " + rollNo );
//     }
// }




///////// multilevel inheritance 
/// 
/// 

// class Grandparent {
//     void property() {
//         System.out.println("gandparent land");
//     }
// }


// class Father extends  Grandparent {
//     void  car() {
//         System.out.println("father owns car");
//     }
// }

//  class Child extends  Father {
//     void education() {
//         System.out.println("student is studing");
//     }
//  }



////////// hierarchical /////////



// class Parent {
//     void home() {
//         System.out.println("parents has a house");
//     }
// }


// class Son extends  Parent {
//     void play() {
//         System.out.println("son is playing");
//     }
// }

// class Daughter extends  Parent {
//     void study() {
//         System.out.println("daughter is studying");
//     }
// }




///////////////// multiple 

// interface Academic {
//     void study();
// }


// interface Sports {
//     void play();
// }



// class Student implements Academic , Sports {

//     public void  study () {
//         System.out.println("student is studing");
//     }

//     public void play() {
//         System.out.println("student is playing sports");
//     }
// }


///////////////// hybrid



class Person {
    void introduce() {
        System.out.println("I am  a person");
    }
}

class Student extends  Person{
    void study() {
        System.out.println("student is studing ");
    }
}

class Teacher extends  Person {
    void teach() {
        System.out.println("teachingggggggggg");
    }
}

interface Leadership {
    void manageClass();
}

class ClassMonitor extends  Student implements Leadership{
    public void manageClass() {
        System.out.println("monitor manage the class");
    }
}
