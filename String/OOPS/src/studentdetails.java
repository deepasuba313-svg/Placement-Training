class studentdetails
{
    int rollNo;
    String name;
    double marks;

    public static void main(String[] args)
    {
    	studentdetails s = new studentdetails();

        s.rollNo = 101;
        s.name = "Deepa";
        s.marks = 95.5;

        System.out.println("Roll No: " + s.rollNo);
        System.out.println("Name: " + s.name);
        System.out.println("Marks: " + s.marks);
    }
}