package HibernateProject.dao;

import HibernateProject.DB.DB_Connection;
import HibernateProject.util.Employee;
import org.example.Student;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Scanner;

public class Crud_Impl implements Crud {
    Scanner sc;

    public Crud_Impl() {
        sc=new Scanner(System.in);
    }

    @Override
    public void insert() {
        Session s = DB_Connection.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        System.out.println("Enter no of data to be entered");
        int nofData = sc.nextInt();
        int max=0;
        while(max<nofData){
            System.out.println("Enter Emp Id : ");
            Integer id = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter Emp Name : ");
            String name = sc.nextLine();

            Employee e = new Employee(id, name);

            s.persist(e);
            max++;
        }
        t.commit();
        s.close();
        System.out.println("Data added successfully!!!");
    }

    @Override
    public void update() {
        Session s = DB_Connection.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();

        System.out.println("Enter Emp Id");
        Integer uid = sc.nextInt();
        sc.nextLine();

        Employee updatedEmp = s.get(Employee.class, uid);

        if(updatedEmp != null){
            System.out.println("Enter Emp new name : ");
            updatedEmp.setEmpname(sc.nextLine());

            s.merge(updatedEmp);
            t.commit();
            s.close();
            System.out.println("EmployeeName Updated Successfully!");
        }
        else {
            System.out.println("Employee Not Found");
        }
    }

    @Override
    public void remove() {
        Session s = DB_Connection.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();

        System.out.println("Enter Emp Id to Delete: ");
        Integer did = sc.nextInt();
        sc.nextLine();

        Employee rem = s.get(Employee.class, did);

        if(rem != null){
            s.remove(rem);
            t.commit();
            s.close();
            System.out.println("Employee Removed Successfully!");
        }
        else {
            System.out.println("Employee Not Found");
        }
    }

    @Override
    public void fetchById() {
        Session s = DB_Connection.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();

        System.out.println("Enter Student ID: ");
        Integer fid = sc.nextInt();

        Employee emp=s.get(Employee.class, fid);

        if(emp != null){
            System.out.println("ID: " + emp.getEmpid() +
                    " Name: " + emp.getEmpname());
        }
        else {
            System.out.println("Student Not Found!");
        }

    }

    @Override
    public void fetchAll() {

        Session s = DB_Connection.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();

        List<Employee> list = s.createQuery("from Employee", Employee.class).list();
        if(list.isEmpty()) {
            System.out.println("No Employees Found!");
        }
        else {
            System.out.println("\n------ Employee List ------");
            for(Employee e : list) {
                System.out.println("Employee Id      : " + e.getEmpid());
                System.out.println("Employee Name    : " + e.getEmpname());
                System.out.println("----------------------------");
            }
        }
        System.out.println("\nAll Employees Fetched Successfully!");

//            System.out.println("\n===== STUDENT LIST =====");
//            list.forEach(e -> System.out.println(
//                    "ID: " + e.getEmpid() + " Name: " + e.getEmpname()
//            ));
//        }
    }
}
