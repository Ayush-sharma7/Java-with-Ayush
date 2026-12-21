import java.util.*;

class StudentNew{
    private String rollNo;
    private String studentName;

    public StudentNew(String rollNo, String studentName){
        this.rollNo = rollNo;
        this.studentName = studentName;
    }

    public String getRollNo(){
        return rollNo;
    }

    public String getStudentName(){
        return studentName;
    }

    @Override
    public boolean equals(Object obj){
        StudentNew stuobj = (StudentNew)obj;
        return rollNo.equals(stuobj.rollNo);
    }
    @Override
    public int hashCode(){
        return rollNo.hashCode();
    }
}

class WorkshopParticipant extends StudentNew{
    private String trackName;

    public WorkshopParticipant(String rollNo){
        super(rollNo, null);
        this.trackName = null;
    }

    public WorkshopParticipant(String rollNo, String studentName, String trackName){
        super(rollNo, studentName);
        this.trackName = trackName;
    }
}

public class StudentN{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        
    }
}