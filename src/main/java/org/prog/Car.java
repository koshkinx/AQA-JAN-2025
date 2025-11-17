package org.prog;

public class Car {
    public String color;
    public String city;

    public void goTo(){

        if ("red".equals(color)) {
            city = "Одесса";
        } else if ("blue".equals(color)) {
            city = "Киев";
        } else {
            city = "Неизвестный город";
        }
        System.out.println(color + " машина едет в город " + city);
    }
}
