import java.util.ArrayList;

public class First {
    public static void main(String[] args) {
        System.out.println("collection");


        ArrayList<String> students = new ArrayList<>();

        System.out.println(students);

        students.add("suman");
        students.add("riya");

        System.out.println(students);

        System.out.println(students.size());
        students.remove("riya");
        System.out.println(students);

        students.add("saloni");
        students.add("ritu");

        System.out.println(students.contains("suman"));


    }
}
