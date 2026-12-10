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
public class Gen {

    // public static <T > void display(T value) {
    //     System.out.println(value);
    // }


    public static <T> T getData(T value) {
        return value;
    }







    public static void main(String[] args) {
        // display("suman");
        // display(101);
        // display(99.8);
        // display('A');


        String name = getData("suman");
        Integer roll = getData(101);
        Double mark = getData(99.8);

        System.out.println(name + " : " + roll + " : "+ mark );
    }
}