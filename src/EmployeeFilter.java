import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Employee{
    int id;
    String dept;
    String name;
    double salary;

    Employee(){}
    Employee(int id, String dept, String name, double salary){
        this.id = id;
        this.dept = dept;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", dept='" + dept + '\'' +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}
public class EmployeeFilter {
    public static void main(String[] args) {
        Employee e1 = new Employee(101,"production","Rajneesh",50000);
        Employee e2 = new Employee(102,"hr","Jyoti",35000);
        Employee e3 = new Employee(103,"it","Rudra",40000);
        Employee e4 = new Employee(104,"production","kirtan",45000);
        Employee e5 = new Employee(105,"account","shyam",30000);

        List<Employee> employees = Arrays.asList(e1,e2,e3,e4,e5);


        // Task 1 : Filter employee by department using streams
        String s="production";
        List<Employee> deptFilter = employees.stream().filter(n->n.getDept().equals(s)).collect(Collectors.toList());
        System.out.println(deptFilter);

        //Task 2 : Comute Total salary with reduce
        Double totalSalary = employees.stream().map(n->n.getSalary()).reduce(0.0,(a,b)->(Double)a+b);
        System.out.println(totalSalary);

        // task 3 : Convert Employee Names to uppercase using map
        List<Employee> li=employees.stream().map(emp->new Employee(emp.getId(), emp.getDept(),emp.getName().toUpperCase(),emp.getSalary())).collect(Collectors.toList());
        System.out.println(li);

    }
}
