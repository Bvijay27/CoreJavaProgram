package org.gentech;

import org.w3c.dom.ls.LSOutput;

public class ReverseUsingSubstringMethod {
    public static void main(String[] args) {
        ReverseUsingSubstringMethod rs = new ReverseUsingSubstringMethod();
        rs.reverse("elephant");
    }
    public void reverse(String word){
        String reverse="" ;
        for (int i= word.length()-1;i>=0;i--){
            reverse+= word.substring(i,i+1);
        }
        System.out.println(reverse);
    }
}
