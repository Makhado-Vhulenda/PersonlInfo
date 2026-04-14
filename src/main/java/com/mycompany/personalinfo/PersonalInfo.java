/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.personalinfo;

/**
 *
 * @author makha
 */
import java.util.*;
public class PersonalInfo {

    public static void main(String[] args) {
       
       Scanner in = new Scanner(System.in);
       
       System.out.println("ENTER YOU NAME: ");
       String name = in.next();
       
       System.out.println("ENTER YOUR SURNAME: ");
       String surname = in.next();
       
       System.out.println("ENTER YOUR AGE: ");
       int age = in.nextInt();
       
       System.out.println("You name is "+name+" your surname is "+surname+" and you're "+age+" year old");
       
       
    }
}
