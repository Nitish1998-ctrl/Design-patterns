package com.example.SOLIDPrincipleRealWorldExample;

public class RobotEmployee implements Workable{

    //ISP
    @Override
    public void work(){

        System.out.println("Robot packing order");

    }

    //Robot isn't forced to implement
    //
    //eat()
    //
    //sleep()
}
