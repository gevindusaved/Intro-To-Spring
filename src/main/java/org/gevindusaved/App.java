package org.gevindusaved;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
//        Dev obj = new Dev();

//        Dev obj = (Dev) context.getBean("Dev");
//        obj.build();

                Dev obj = (Dev) context.getBean("dev"); // you can get bean by name and type
//              Laptop obj1 = (Laptop) context.getBean("Lap1"); // the name here must be the same name in spring.xml ref and id
//              obj.age = 18;

//              obj.setAge(79);
//              System.out.println(obj.getAge());
                obj.build();
//                obj1.compile();
    }
}
