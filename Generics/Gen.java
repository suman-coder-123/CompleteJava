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





public class Gen {
    public static void main(String[] args) {
        System.out.println("generics");

        Data<String> d1 = new Data<>();

        d1.setData("suman");

        System.out.println(d1.getData());

        Data<Integer> d2 = new Data<>();

        d2.setData(102);
        System.out.println(d2.getData());

        Data<Double> d3 = new Data<>();
        d3.setData(99.9);
        System.out.println(d3.getData());

    }
    
}



class Data<T> {
    T value ;

    void setData(T value) {
        this.value = value;
    }

    T getData() {
        return value;
    }
}