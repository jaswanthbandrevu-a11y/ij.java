package week4;
class student{
    int sid;
    String sname;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }
}

public class encapsulationEX {
    public static void main(String[] args) {
        student obj = new student();
        obj.sid = 103;


    }
}
/*
Encapsulation

Binding date & methods in an single entity
(to protect data through methods)

keep variables private,
access variables through methods
 */