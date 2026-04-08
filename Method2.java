package Lessons.Method;

import javax.swing.*;

public class Method2
{
    public static double max(double a,double b)
    {
        if (a>b)
            return a;
        else
            return b;
    }
    public static void main(String[]args)
    {
        int n1 = Integer.parseInt(JOptionPane.showInputDialog("Enter first number"));
        int n2 = Integer.parseInt(JOptionPane.showInputDialog("Enter second number"));

        double result = max(n1,n2);
        System.out.println("Maximum of "+n1+" and "+n2+" is " +result);
    }
}