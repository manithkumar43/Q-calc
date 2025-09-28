package com.crio.qcalc;


public class StandardCalculator {

    /* 
    public static void getVersion(){
        System.out.println("Standard Calculator 1.0");
    }
    */

    public int add(int num1 , int num2){
        int result = num1 + num2;
        return result;
    }

    public int subtract(int num1 , int num2){
        int result = num1 - num2;
        return result;
    }
    public int multiply(int num1 , int num2){
        int result = num1 * num2;
        return result;
    }
    public float divide(int num1 , int num2){
        if(num2 ==0){
            //System.out.println("Denominator cannot be 0");
            throw new IllegalArgumentException("Denominator cannot be 0");
        }
        float result = num1/num2;
        return result;
    }


}



