package HibernateProject.util;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {

    @Id
    private Integer Empid;
    private String Empname;

    @Override
    public String toString() {
        return "Employee{" +
                "Empid=" + Empid +
                ", Empname='" + Empname + '\'' +
                '}';
    }

    public Integer getEmpid() {
        return Empid;
    }

    public void setEmpid(Integer empid) {
        Empid = empid;
    }

    public String getEmpname() {
        return Empname;
    }

    public void setEmpname(String empname) {
        Empname = empname;
    }

    public Employee(Integer empid, String empname) {
        Empid = empid;
        Empname = empname;
    }
    public Employee(){

    }
}
