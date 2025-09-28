package com.crio.qcalc;


public class StandardCalculator {

    /* 
    public static void getVersion(){
        System.out.println("Standard Calculator 1.0");
    }
    */
    private int result;

    public void add(int num1 , int num2){
         result = num1 + num2;
        
    }
    
    public int getResult() {
        return result;
    }


    //adding method to cler previous result

public void clearResult(){
    result = 0;

}

//helper method to print the value of result

public void printResult(){
    System.out.println("calculator result "+getResult());
}


    public void subtract(int num1 , int num2){
         result = num1 - num2;
    }

    public void multiply(int num1 , int num2){
        result = num1 * num2;
        
    }
    public void divide(int num1 , int num2){
        if(num2 ==0){
            //System.out.println("Denominator cannot be 0");
            throw new IllegalArgumentException("Denominator cannot be 0");
        }
        result = num1/num2;
        
    }


}



