import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FileHandling {
    private static final String STUDENT_FILE_NAME = "students.csv";
    private static final String CLASS_FILE_NAME = "stdClasses.csv";
    private static final String ADDRESS_FILE_NAME = "addresses.csv";
    private static final String STUDENT_RANKING_FILE_NAME = "student_Ranking.csv";

    private static HashMap<Integer, Student> students=new HashMap<>();
    private static HashMap<Integer, StdClass> stdClasses=new HashMap<>();
    private static HashMap<Integer, Address> addresses=new HashMap<>();

    // saving students to the file
    public void saveStudentstoCSV(Map<Integer,Student> students){
        try (FileWriter writer = new FileWriter(STUDENT_FILE_NAME)) {
            writer.write("Id,Name,Class_id.Marks,Gender,Age,Result_status\n");
            for (Student s : students.values()) {
                writer.write(s.getId() + "," +
                        s.getName() + "," +
                        s.getClass_id() + "," +
                        s.getMarks() + "," +
                        s.getGender() + "," +
                        s.getAge() + "," +
                        s.getResult_status() + "\n");
            }
            System.out.println("Students saved to CSV successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // saving classes to the file
    public void saveStdClassestoCSV(Map<Integer,StdClass> stdClasses){
        try (FileWriter writer = new FileWriter(CLASS_FILE_NAME)) {
            writer.write("Id,Name\n");
            for (StdClass c : stdClasses.values()) {
                writer.write(c.getId() + "," +
                        c.getName() + "\n");
            }
            System.out.println("StdClass saved to CSV successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // saving addresses to file
    public void saveAddressesCSV(Map<Integer,Address> addresses){
        try (FileWriter writer = new FileWriter(ADDRESS_FILE_NAME)) {
            writer.write("Id,Pincode,City,StudentId\n");
            for (Address a : addresses.values()) {
                writer.write(a.getId() + "," +
                        a.getPin_code() + "," +
                        a.getCity() + "," +
                        a.getStudent_id() + "\n");
            }
            System.out.println("Addresses saved to CSV successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //fetching data of student from file and storing in hashmap
    public HashMap<Integer,Student> getStudents(){
        students.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(STUDENT_FILE_NAME))) {
            String line;
            br.readLine(); //  to skip heading line
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                int class_id = Integer.parseInt(parts[2]);
                int marks = Integer.parseInt(parts[3]);
                char gender = parts[4].charAt(0);
                int age = Integer.parseInt(parts[5]);
                students.put(id, new Student(id,name,class_id,marks,gender,age));
            }
            System.out.println("Students loaded from CSV successfully!");
        }catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        return students;
    }

    //fetching data of stdClass from file and storing in hashmap
    public HashMap<Integer,StdClass> getStdClass(){
        stdClasses.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(CLASS_FILE_NAME))) {
            String line;
            br.readLine(); //  to skip heading line
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                stdClasses.put(id, new StdClass(id,name));
            }
            System.out.println("Classes loaded from CSV successfully!");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        return stdClasses;
    }

    //fetching data of addresses from file and storing in hashmap
    public HashMap<Integer,Address> getAddresses(){
        addresses.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(ADDRESS_FILE_NAME))) {
            String line;
            br.readLine(); //  to skip heading line
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                int student_id = Integer.parseInt(parts[1]);
                String city = parts[2];
                int student_marks = Integer.parseInt(parts[3]);
                addresses.put(id, new Address(id,student_id,city,student_marks));
            }
            System.out.println("Addresses loaded from CSV successfully!");
        }catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        return addresses;
    }

    //storing top five ranking students record in csv
    public void saveTopFiveStudenttoCSV(Map<Integer,Student> students){
        List<Student> sortedList = new ArrayList<>(students.values());
        sortedList.sort((s1, s2) -> Integer.compare(s2.getMarks(), s1.getMarks()));
        int rank = 1;
        try (FileWriter writer = new FileWriter(STUDENT_RANKING_FILE_NAME)) {
            writer.write("Rank,Id,Name,Class_id.Marks,Gender,Age,Result_status\n");
            for (int i = 0; i < sortedList.size(); i++) {
                Student s = sortedList.get(i);
                if (i > 0 && s.getMarks() == sortedList.get(i - 1).getMarks()) --rank;
                writer.write(rank + "," +
                        s.getId() + "," +
                        s.getName() + "," +
                        s.getClass_id() + "," +
                        s.getMarks() + "," +
                        s.getGender() + "," +
                        s.getAge() + "," +
                        s.getResult_status() + "\n");
                rank++;
                if(rank==6) break;
            }
        }catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Top 5 Ranking Students saved to CSV successfully!");
    }
}
