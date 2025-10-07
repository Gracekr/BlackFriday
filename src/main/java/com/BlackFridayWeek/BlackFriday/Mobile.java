
package com.BlackFridayWeek.BlackFriday;

        public class Mobile {

            private String name;
            private double price;

            private static double discount = 0.20;

           public Mobile(String name, double price) {
                this.name = name;
                this.price = price;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public double getOriginalPrice() {
                return price;
            }

            public double getPriceWithDiscount() {
                return price*(1-discount);
            }

            public void setPrice(double price) {
                this.price = price;
            }

            public static double getDiscount() {
                return discount;
            }

            public static void setDiscount(double newDiscount) {

                discount = newDiscount;
            }


}
