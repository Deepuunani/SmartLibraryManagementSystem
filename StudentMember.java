public class StudentMember {

    private int studentId;
    private String studentName;

    public StudentMember(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    @Override
    public String toString() {
        return "Student ID: " + studentId +
                ", Name: " + studentName;
    }
}