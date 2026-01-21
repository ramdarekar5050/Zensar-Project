package model;

public class Student {

    private String rollNo;
    private String name;
    private String subjectCode;
    private int hallNo;
    private int seatNo;

    public Student(String rollNo, String name, String subjectCode, int hallNo, int seatNo) {
        this.rollNo = rollNo;
        this.name = name;
        this.subjectCode = subjectCode;
        this.hallNo = hallNo;
        this.seatNo = seatNo;
    }

    public String getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public String getSubjectCode() {
        return subjectCode;
    }

    public int getHallNo() {
        return hallNo;
    }

    public int getSeatNo() {
        return seatNo;
    }
}
