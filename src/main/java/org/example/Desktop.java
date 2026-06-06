package org.example;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
@Scope("prototype")
@Component
public class Desktop implements Computer{
    public Desktop(){
        System.out.println("desk created");
    }

    public void compile(){
        System.out.println("compile using Desktop");
    }


}
