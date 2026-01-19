package org.gentech;

public class RightAngleTraingle {
    public static void main(String[] args) {
        traingle("program");
    }
    public static void traingle(String str){
        for(int i=0; i<str.length(); i++){
            for (int j=0; j<=i;j++){
                System.out.print(str.charAt(j)+" ");
            }
            System.out.println();
        }


    }

}
