package HibernateProject.DB;

import HibernateProject.util.Employee;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class DB_Connection {
    public static SessionFactory getSessionFactory(){
        Configuration cfg=new Configuration();
        cfg.addAnnotatedClass(Employee.class);
        cfg.configure();
        SessionFactory sf = cfg.buildSessionFactory();
        return sf;
//         SessionFactory sf = new Configuration().addAnnotatedClass(Employee.class).configure().buildSessionFactory();
//         return sf;
    }
}
