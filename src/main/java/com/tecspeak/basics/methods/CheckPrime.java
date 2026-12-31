package com.tecspeak.basics.methods;

public class CheckPrime {
    boolean isprime(int n){
        boolean flag=true;
        for(int i=2;i<n;i++){
            if ((n%i==0)){
                flag=false;
            }
        }
        return flag;
    }

    public static void main(String[] args) {
        CheckPrime checkPrime =new CheckPrime();

        System.out.println(checkPrime.isprime(8));
    }
}
