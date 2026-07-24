package com.example.SOLIDPrincipleRealWorldExample;

public class HumanEmployee implements Workable, Eatable, Sleepable {

    @Override
    public void work(){

        System.out.println("Human packing order");

    }

    @Override
    public void eat(){

        System.out.println("Human eating");

    }

    @Override
    public void sleep(){

        System.out.println("Human sleeping");

    }
}
