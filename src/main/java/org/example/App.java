//package org.example;
//
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.Transaction;
//import org.hibernate.cfg.Configuration;
//
//public class App
//{
//    public static void main( String[] args )
//    {
//        Configuration configuration = new Configuration();
//        configuration.addAnnotatedClass(Student.class);
//
//        Configuration configure = configuration.configure();
//        SessionFactory sessionFactory = configure.buildSessionFactory();
//        Session session = sessionFactory.openSession();
//
//        Transaction transaction = session.beginTransaction();
//        session.persist(new Student(2,"vaishnavi",100));
//        transaction.commit();
//    }
//}


package org.example;

import HibernateProject.DB.DB_Connection;
import HibernateProject.util.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Configuration configuration = new Configuration().configure();
        configuration.addAnnotatedClass(Student.class);

        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== STUDENT CRUD OPERATION =====");
            System.out.println("1. Insert Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Fetch Student by ID");
            System.out.println("5. Fetch All Students");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                // ---------------- INSERT -------------------
                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Student Marks: ");
                    int marks = sc.nextInt();

                    Transaction t1 = session.beginTransaction();
                    Student s1 = new Student(id, name, marks);
                    session.persist(s1);
                    t1.commit();
                    System.out.println("Student Added Successfully!");
                    break;

                // ---------------- UPDATE -------------------
                case 2:
                    System.out.print("Enter Student ID to Update: ");
                    int uid = sc.nextInt();
                    Student updateStudent = session.get(Student.class, uid);

                    if (updateStudent != null) {
                        sc.nextLine();
                        System.out.print("Enter New Name: ");
                        updateStudent.setName(sc.nextLine());

                        System.out.print("Enter New Marks: ");
                        updateStudent.setMarks(sc.nextInt());

                        Transaction t2 = session.beginTransaction();
                        session.merge(updateStudent);
                        t2.commit();
                        System.out.println("Student Updated Successfully!");
                    } else {
                        System.out.println("Student Not Found!");
                    }
                    break;

                // ---------------- DELETE -------------------
                case 3:
                    System.out.print("Enter ID to Delete: ");
                    int did = sc.nextInt();
                    Student del = session.get(Student.class, did);

                    if (del != null) {
                        Transaction t3 = session.beginTransaction();
                        session.remove(del);
                        t3.commit();
                        System.out.println("Student Deleted Successfully!");
                    } else {
                        System.out.println("Student Not Found!");
                    }
                    break;

                // ---------------- FETCH ONE -------------------
                case 4:
                    System.out.print("Enter Student ID: ");
                    int fid = sc.nextInt();
                    Student stu = session.get(Student.class, fid);

                    if (stu != null) {
                        System.out.println("ID: " + stu.getId() +
                                " Name: " + stu.getName() +
                                " Marks: " + stu.getMarks());
                    } else {
                        System.out.println("Student Not Found!");
                    }
                    break;

                // ---------------- FETCH ALL -------------------
                case 5:
                    List<Student> list = session.createQuery("from Student", Student.class).list();
                    System.out.println("\n===== STUDENT LIST =====");
                    if(list.isEmpty()) {
                        System.out.println("No Student Found!");
                    }
                    else {
                        list.forEach(s -> System.out.println(
                                "ID: " + s.getId() + " Name: " + s.getName() + " Marks: " + s.getMarks()
                        ));
                        System.out.println("\nAll Employees Fetched Successfully!");
                    }
//                Session s = DB_Connection.getSessionFactory().openSession();
//                Transaction t = s.beginTransaction();
//
//                else {
//                    System.out.println("\n------ Employee List ------");
//                    for(Employee e : list) {
//                        System.out.println("Employee Id      : " + e.getEmpid());
//                        System.out.println("Employee Name    : " + e.getEmpname());
//                        System.out.println("----------------------------");
//                    }
//                }
//                System.out.println("\nAll Employees Fetched Successfully!");
                break;

                // ---------------- EXIT -------------------
                case 6:
                    System.out.println("Exiting...");
                    session.close();
                    sessionFactory.close();
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);
    }
}

