package com.BlackFridayWeek.Cacatua;

public class Main {
    public static void main(String[] args) {
        Cacatua myCacatua= new Cacatua("Paty");

        System.out.println(Cacatua.saySth());

        System.out.println("La cacatúa se llama "+ myCacatua.getName() +", dice "+ Cacatua.saySth() +" debes darle " +Cacatua.qMinCacahuetes + " cacahuetes");
    }
}


