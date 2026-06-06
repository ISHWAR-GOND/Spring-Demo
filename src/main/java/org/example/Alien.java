package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Alien {
    @Value("21")
    int age;

//    @Qualifier("desktop")
    private Computer com;
    public Alien(){


        System.out.println("Alien is created");
    }
//    public Alien(int age,Human hum){
//        this.age=age;
//        this.hum=hum;
//    }

    public int getAge(){
    return age;}
    public void setAge(int age){
        this.age=age;
    }

    public Computer getCom() {
        return com;
    }

    @Autowired
    @Qualifier("desktop")
    public void setCom(Computer com) {
        this.com = com;
    }
    //    public Human getHum() {
//        return hum;
//    }
//
//    public void setHum(Human hum) {
//        System.out.println("Alien");
//        this.hum = hum;
//    }

    public void code(){
        System.out.println("coding");
        com.compile();
    }

}
