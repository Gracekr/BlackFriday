package com.BlackFridayWeek.BlackFriday;

public class Main {

    public static void main(String[] args) {


Mobile Iphone= new Mobile("Iphone 22", 5500);
Mobile Motorolla = new Mobile("Motorolla X300", 4652);
Mobile Nokia=new Mobile("Nokia 47", 4100);

        System.out.println(Iphone.getName()+ " - P.V.P.: "+ Iphone.getOriginalPrice()+ "| Promoción Black Friday: " + Iphone.getPriceWithDiscount());
        System.out.println(Motorolla.getName()+ " - P.V.P.: "+ Motorolla.getOriginalPrice()+ "| Promoción Black Friday: " + Motorolla.getPriceWithDiscount());
        System.out.println(Nokia.getName()+ " - P.V.P.: "+ Nokia.getOriginalPrice()+ "| Promoción Black Friday: " + Nokia.getPriceWithDiscount());

        Mobile.setDiscount(0);
        System.out.println("Ya no hay promociones");
        System.out.println(Iphone.getName()+ " - P.V.P.: "+ Iphone.getOriginalPrice()+ "| Promoción Black Friday: " + Iphone.getPriceWithDiscount());
        System.out.println(Motorolla.getName()+ " - P.V.P.: "+ Motorolla.getOriginalPrice()+ "| Promoción Black Friday: " + Motorolla.getPriceWithDiscount());
        System.out.println(Nokia.getName()+ " - P.V.P.: "+ Nokia.getOriginalPrice()+ "| Promoción Black Friday: " + Nokia.getPriceWithDiscount());


    }

}
