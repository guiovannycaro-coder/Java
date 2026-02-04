/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pruebas;
import java.io.*;
/**
 *
 * @author Lenovo
 */
public class NewClass {
    
    static String FindInt(String str)
{
str = str.replace(",", "");
str = str.replaceAll("[.*[0-9].*]", "");
str = str.trim();
str = str.replaceAll(" +", " ");
if (str.equals(""))
return "-1";
return str;
}
    
    public static void main(String args[]) {

String str = "pr1u1e2ba, salud1a, 1a la1, pri2mera1";
System.out.print(FindInt(str));}
}
