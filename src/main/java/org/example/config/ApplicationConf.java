package org.example.config;
import org.example.Alien;
import org.example.Computer;
import org.example.Desktop;

import org.example.Laptop;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
@ComponentScan("org.example")
public class ApplicationConf {
//    @Bean
//    public Alien alien(@Qualifier("desktop") Computer com){
//        Alien obj=new Alien();
//        obj.setAge(21);
//        obj.setCom(com);
//        return obj;
//    }
//
////    @Bean(name={"Beast", "Com2"})
//    @Bean
////    @Scope("prototype")
//    public Desktop desktop(){
//        return new Desktop();
//
//    }
//    @Bean
////    @Scope("prototype")
//    public Laptop laptop(){
//        return new Laptop();}}
//
//
}
