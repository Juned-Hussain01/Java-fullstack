class Student{

    int age;
    String name;
    String rollNum;

    void Study(){

        System.out.println("Student is studying ");
    }

}

    public  class TestClass{

        public static void main(String[] args) {
            
            Student s = new Student();
            System.out.println(s.age);
            System.out.println(s.name);

            s.age = 10;
            s.name = "karan";
            System.out.println(s.age);
            System.out.println(s.name);

        }
    }
