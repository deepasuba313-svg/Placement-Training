class Employee
{
    int employeeId;
    String employeeName;
    double salary;

    public static void main(String[] args)
    {
        Employee e1 = new Employee();
        Employee e2 = new Employee();

        e1.employeeId = 101;
        e1.employeeName = "Arun";
        e1.salary = 25000;

        e2.employeeId = 102;
        e2.employeeName = "Priya";
        e2.salary = 30000;

        System.out.println(e1.employeeId + " " + e1.employeeName + " " + e1.salary);
        System.out.println(e2.employeeId + " " + e2.employeeName + " " + e2.salary);
    }
}