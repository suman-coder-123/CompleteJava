// public class Gen {

//     public static void main(String[] args) {
//         System.out.println("java");

//         Data d1 = new Data();

//         d1.setData("suman");
//         d1.setData(101);

//         String name = (String)d1.getData();
//         System.out.println(name);
//     }
// }


// class Data {
//     Object value;

//     void setData(Object value) {
//         this.value = value;
//     }

//     Object getData() {
//         return value;
//     }

// }





// public class Gen {
//     public static void main(String[] args) {
//         System.out.println("generics");

//         Data<String> d1 = new Data<>();

//         d1.setData("suman");

//         System.out.println(d1.getData());

//         Data<Integer> d2 = new Data<>();

//         d2.setData(102);
//         System.out.println(d2.getData());

//         Data<Double> d3 = new Data<>();
//         d3.setData(99.9);
//         System.out.println(d3.getData());

//     }
    
// }



// class Data<T> {
//     T value ;

//     void setData(T value) {
//         this.value = value;
//     }

//     T getData() {
//         return value;
//     }
// }




/**
 * Gen
 */
// public class Gen {

//     public static void main(String[] args) {

//         Student<String , Integer , Double> s1 = new Student<>("suman" , 101 , 99.8);

//         s1.display();

//         Student<String , String , Integer> s2 = new Student<>("ritu", "DVJVD" , 123);
//         s2.display();


//         Student<Integer , Double , String > s3 = new Student<>(123, 88.9 , "suman");
//         s3.display();


        
//     }
// }


// class Student<T , U , S>  {
//     T name ;
//     U roll ;
//     S marks;

//     Student(T name , U roll , S marks) {
//         this.name = name;
//         this.roll = roll;
//         this.marks = marks;
//     }

//     void display() {
//         System.out.println("Name : " + name);
//         System.out.println("roll no : " + roll);
//         System.out.println("Marks : " + marks);
//     }
// }




//  syntax 

//  public static <T> void methodName(T value){
//     method body 
//  }



/**
 * Gen
 */
// public class Gen {

    // public static <T > void display(T value) {
    //     System.out.println(value);
    // }


//     public static <T , U> T getData(T value) {
//         return value;
//     }


//     public static void main(String[] args) {
//         // display("suman");
//         // display(101);
//         // display(99.8);
//         // display('A');


//         String name = getData("suman");
//         Integer roll = getData(101);
//         Double mark = getData(99.8);

//         System.out.println(name + " : " + roll + " : "+ mark );
//     }
// }




// Bounded type parameter => it allows us to restrict the types that can be used with generics 


// 1. Upper bounded type parameter 

// <T extends Number>

//  <> => daimond operator 


// doubleValue =>  convert into double value 


//  class Calculate {
//      public <T extends Number> void display(T value) {
//         System.out.println(value);
//      }
//  } 




//  public class Gen {

//     public static void main(String[] args) {
//         Calculate c = new Calculate();
//         c.display(100);
//         c.display(99.8);
//         c.display(20.5f);
//         c.display(500L);
//     }
    
//  }


// class Calculate {
//     public <T extends Number> double add(T a , T b) {
//         double num1 = a.doubleValue();
//         double num2 = b.doubleValue();

//         return num1 + num2;
//     }
// }


// /**
//  * Gen
//  */
// public class Gen {

//     public static void main(String[] args) {
//         Calculate c = new Calculate();

//         System.out.println(c.add(10, 20));
//         System.out.println(c.add(10.5, 34));
//     }
// }


// string => CharSequence 
// boolean => Comparable 


// class Box<T extends Number> {
//     T value;

//     Box(T value) {
//         this.value = value;
//     }

//     void display() {
//         System.out.println("Value : " + value);
//     }

//     double getDoubleValue() {
//         return value.doubleValue();
//     }
// }

// /**
//  * Gen
//  */
// public class Gen {

//     public static void main(String[] args) {
//         Box<Integer> b1 = new Box<>(100);

//         // Box<String> b2 = new Box<>("suman");
//         System.out.println(b1.getDoubleValue());
//     }
// }



// class Calculate {
//     public < T extends Number & Comparable<T>>
//     void compare (T a , T b) {
//         if (a.compareTo(b) > 0) {
//             System.out.println(a + "is greatest");
//         } else if (a.compareTo(b) < 0) {
//             System.out.println(b + "is greatest");
//         } else {
//             System.out.println("both are equal");
//         }
//     }
// }


// /**
//  * Gen
//  */
// public class Gen {

//     public static void main(String[] args) {
//         Calculate c = new Calculate();

//         c.compare(100, 5);
//         c.compare(10.5,12.3);
//     }
// }



// class Data<T> {
//     T value;

//     Data(T value) {
//         this.value = value;
//     }

//     T getValue () {
//         return value;
//     }
// }


// /**
//  * Gen
//  */
// public class Gen {


//     static  void display(Data<?> data) {
//         System.out.println(data.getValue());
//     }
//     public static void main(String[] args) {

//         Data<String> d1 = new Data<>("java");
//         Data<Integer> d2 = new Data<>(123);


//         display(d1);
//         display(d2);
        
//     }
// }




// class Data<T> {
//     T value;

//     Data(T value) {
//         this.value = value;
//     }

//     T getValue () {
//         return value;
//     }
// }


// /**
//  * Gen
//  */
// public class Gen {

//     static void display(Data <? extends Number> show) {
//         Number value  = show.getValue();
//         System.out.println(value);
//     }

//     public static void main(String[] args) {
//         Data<Integer> d1 = new Data<>(100);

//         // Data<String> d2 = new Data<>("java");

//         display(d1);
//         // display(d2);
//     }
// }


// ? 
// ? extends number 
// ? super Integer 



class Data<T> {
    T value;

    Data(T value) {
        this.value = value;
    }

   void setValue (T value) {
    this.value = value;
   }

    T getValue () {
        return value;
    }
}


/**
 * Gen
 */
public class Gen {

    static void add(Data<? super Integer> data) {
        data.setValue(100);
        System.out.println("interger added successfully");

    }

    public static void main(String[] args) {

        Data<Object> d1 = new Data<>(10);
        Data<Number> d2 = new Data<>(20);
        Data<Number> d3 = new Data<>(23.5);



        
        
        add(d1);
        add(d2);
        add(d3);
    }
}

