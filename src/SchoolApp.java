import java.util.InputMismatchException;
import java.util.Scanner;

public class SchoolApp {
    public static void main(String ar[]){
        Sms sms=new Sms();
        FileHandling fileHandling =new FileHandling();

        StdClass class_1=new StdClass(1,"class10th");
        StdClass class_2=new StdClass(2,"class11thPCM");
        StdClass class_3=new StdClass(3,"class12thCOMM");

        sms.addClass(class_1);
        sms.addClass(class_2);
        sms.addClass(class_3);

        Student student_1=new Student(101,"Rudra",2,80,'M',18);
        Address add_1=new Address(1001,452010,"Indore",101);
        sms.addStudent(student_1,add_1);

        Student student_2=new Student(102,"Sourabh",1,85,'M',16);
        Address add_2=new Address(1002,455001,"Dewas",102);
        sms.addStudent(student_2,add_2);

        Student student_3=new Student(103,"Jyoti",3,15,'F',20);
        Address add_3=new Address(1003,452001,"Indore",103);
        student_3.setMarks(150);
        sms.addStudent(student_3,add_3);

        Student student_4=new Student(104,"Rajneesh",2,80,'M',12);
        Address add_4=new Address(1004,452010,"Indore",104);
        sms.addStudent(student_4,add_4);

        Student student_5=new Student(105,"Raghav",1,90,'M',13);
        Address add_5=new Address(1005,462001,"Bhopal",105);
        sms.addStudent(student_5,add_5);

        Student student_6=new Student(106,"Kirtan",3,70,'M',22);
        Address add_6=new Address(1006,461441,"Khirkiya",106);
        sms.addStudent(student_6,add_6);

        Student student_7=new Student(107,"Shruti",2,77,'M',17);
        Address add_7=new Address(1007,462002,"Bhopal",107);
        sms.addStudent(student_7,add_7);

        Student student_8=new Student(108,"Fake",3,10,'M',0);
        Address add_8=new Address(1008,4661331,"Harda",108);
        sms.addStudent(student_8,add_8);

        int i=1;
        Scanner sc = new Scanner(System.in);
        System.out.println("Want to insert new Student Data");
        System.out.println("1. Yes");
        System.out.println("2. No");
        int choice = sc.nextInt();
        while(true) {
            if(i>1) {
                System.out.println("Want to insert more new Student Data");
                i++;
                System.out.println("1. Yes");
                System.out.println("2. No");
                choice = sc.nextInt();
            }
            if (choice == 1) {
                System.out.println("Enter Student ID");
                int id;
                try{ id=sc.nextInt();} catch (InputMismatchException e) { System.out.println("Invalid Student ID ReEnter");
                    sc.next();
                    id=sc.nextInt();}
                System.out.println("Enter Student Name");
                String name=sc.next();
                System.out.println("Enter Student class id");
                int class_id;
                try{class_id=sc.nextInt();}catch (InvalidMarksException e){System.out.println("Invalid class_id ReEnter");
                    sc.next();
                    class_id=sc.nextInt();}
                System.out.println("Enter Student Marks");
                int marks;
                try{marks=sc.nextInt();}catch (InputMismatchException e) {System.out.println("Invalid Marks  ReEnter");
                    sc.next();
                marks=sc.nextInt();}
                System.out.println("Enter Student Gender");
                char gender=sc.next().charAt(0);
                System.out.println("Enter Student Age");
                int age=sc.nextInt();
                Student student=new Student(id,name,class_id,marks,gender,age);
                System.out.println("Enter Student Address Id");
                int address_id=sc.nextInt();
                System.out.println("Enter Student pincode");
                int pincode=sc.nextInt();
                System.out.println("Enter Student city");
                String city=sc.next();
                Address address=new Address(address_id,pincode,city,id);
                sms.addStudent(student,address);
                i++;
            } else if (choice == 2) {
                System.out.println("No Problem See What i Do : ->>>>");
                break;
            } else {
                i=1;
                System.out.println("Wrong Choice ReEnter Your Choice");
                choice = sc.nextInt();
            }
        }

        // ----------------------------Saving data into file----------------------------------

        fileHandling.saveStudentstoCSV(sms.students);
        fileHandling.saveAddressesCSV(sms.addresses);
        fileHandling.saveStdClassestoCSV(sms.classes);
        fileHandling.saveTopFiveStudenttoCSV(sms.students);


        // ------------------------------------------------------------------------------------



        System.out.println("--------------------------------------------------------------");
        sms.showAllStudents();
        System.out.println("--------------------------------------------------------------");
        sms.showRanking();
        System.out.println("--------------------------------------------------------------");
        sms.findStudentsByPincode(452010,'\0',null,null);

        System.out.println("--------------------------------------------------------------");
        sms.findStudentsByCity("Indore",'\0',null,null);

        System.out.println("--------------------------------------------------------------");
        sms.findStudentsByClass("class10th",'\0',null,null,null);

        System.out.println("--------------------------------------------------------------");
        sms.findStudentsWhoArePassed('\0',null,null,null,null);

        System.out.println("--------------------------------------------------------------");
        sms.findStudentsWhoAreFailed('\0',null,null,null,null);

        System.out.println("--------------------------------------------------------------");
        sms.deleteStudent(108);

        System.out.println("--------------------------------------------------------------");
        sms.pagination(2,5,"name");

    }
}
