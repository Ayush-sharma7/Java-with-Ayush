import java.util.*;

class UniversityMember {
    private String memberId;
    private String fullName;

    public UniversityMember(String memberId, String fullName) {
        this.memberId = memberId;
        this.fullName = fullName;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getFullName() {
        return fullName;
    }

    public void showProfile() {
        System.out.println(memberId + " : " + fullName);
    }
}

class Professor extends UniversityMember {
    private String specialization;

    public Professor(String memberId, String fullName, String specialization) {
        super(memberId, fullName);
        this.specialization = specialization;
    }

    @Override
    public void showProfile() {
        System.out.println(getMemberId() + " : " + getFullName() + " | " + "Subject: " + specialization);
    }
}

public class UniversityMemberDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Professor> pf = new ArrayList<>();
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            String id = sc.next();
            String name = sc.next();
            String spec = sc.next();
            Professor p1 = new Professor(id, name, spec);
            pf.add(p1);
        }

        for (Professor p : pf) {
            p.showProfile();
        }

        sc.close();
    }
}