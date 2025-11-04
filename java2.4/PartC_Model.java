
public class PartC_Model {
    private int StudentID;
    private String Name;
    private String Department;
    private double Marks;

    public PartC_Model(int id, String name, String dept, double marks) {
        this.StudentID = id;
        this.Name = name;
        this.Department = dept;
        this.Marks = marks;
    }

    public int getStudentID() { return StudentID; }
    public String getName() { return Name; }
    public String getDepartment() { return Department; }
    public double getMarks() { return Marks; }
}
