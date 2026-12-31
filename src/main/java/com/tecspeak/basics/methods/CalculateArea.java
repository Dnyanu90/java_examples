package com.tecspeak.basics.methods;

public class CalculateArea {
    int area(int side){
         int areaOfSqare=side*side;

         return areaOfSqare;
    }
    int area(int l,int b){
        int areofRectangle=l*b;
        return areofRectangle;
    }

    public static void main(String[] args) {
        CalculateArea calculateArea =new CalculateArea();
        System.out.println(calculateArea.area(6));
        System.out.println(calculateArea.area(4,7));

    }
}
