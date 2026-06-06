package org.example;

import org.example.config.ApplicationConf;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        ApplicationContext gt=new AnnotationConfigApplicationContext(ApplicationConf.class);
//        Desktop ds=gt.getBean(Desktop.class);
//        ds.compile();
//        Desktop ds1=gt.getBean(Desktop.class);
//        ds1.compile();
//        ApplicationContext con=new ClassPathXmlApplicationContext("Spring.xml");
//
      Alien al1=gt.getBean(Alien.class);
      System.out.println(al1.getAge());
      al1.code();

//        System.out.println(al1.age);
//        System.out.println(al1.getAge());

//       al1.code();
//        Alien al2=(Alien) con.getBean("alien");
//        System.out.println(al2.age);
//        Desktop des=(Desktop) con.getBean("com2");


    }
}
