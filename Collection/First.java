import java.util.ArrayList;

public class First {
    public static void main(String[] args) {
        System.out.println("collection");


        // ArrayList<String> students = new ArrayList<>();

        // System.out.println(students);

        // students.add("suman");
        // students.add("riya");

        // System.out.println(students);

        // System.out.println(students.size());
        // students.remove("riya");
        // System.out.println(students);

        // students.add("saloni");
        // students.add("ritu");

        // System.out.println(students.contains("suman"));




        ArrayList<String> student = new ArrayList<>();

        student.add("suman");
        student.add("riya");
        student.add("siya");
        student.add("ritu");

        System.out.println(student);

        System.out.println(student.get(2));

        student.set(1, "rahul");
        System.out.println(student);

        student.remove("siya");
        System.out.println(student);

        System.out.println(student.size());

        // for (int i=0; i< student.size(); i++) {
        //     System.out.println(student.get(i));
        // }


        for (String name : student) {
            System.out.println(name);
        }



        









    }
}
