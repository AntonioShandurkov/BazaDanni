package bg.antonioshandurkov;

import bg.antonioshandurkov.config.HibernateUtil;

public class Main {
    public static void main(String[] args) {
        HibernateUtil.getSessionFactory(); // ако мине, връзката е ОК
        System.out.println("Hibernate connected successfully.");
        HibernateUtil.shutdown();
    }
}
