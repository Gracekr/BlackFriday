package com.BlackFridayWeek.Cacatua;

public class Cacatua {
    public static int qMinCacahuetes= 100;

    public static String saySth(){
        return "Cacatúa Cacahuete";
    }

    private String name;

    public Cacatua(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
