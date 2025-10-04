class College {
    int cno;
    String cname, caddr;

    College(int cno, String cname, String caddr) {
        this.cno = cno;
        this.cname = cname;
        this.caddr = caddr;
    }

    void display() {
        System.out.println("College: " + cname + ", No: " + cno + ", Addr: " + caddr);
    }
}

class Department extends College {
    int dno;
    String dname;

    Department(int cno, String cname, String caddr, int dno, String dname) {
        super(cno, cname, caddr);
        this.dno = dno;
        this.dname = dname;
    }

    void displayDept() {
        display();
        System.out.println("Department: " + dname + ", No: " + dno);
    }
}

public class s121{
    public static void main(String[] args) {
        Department d = new Department(101, "ABC College", "Pune", 10, "Computer Science");
        d.displayDept();
    }
}
