package in.sp.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import in.sp.beans.Account;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("in/sp/config/applicationContext.xml");
        Account account = (Account) context.getBean("accountBean");
        account.printDetails();
    }
}
