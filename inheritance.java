class A 
{
public void printone() {
System.out.println("printing of class A");
}}
class B extends A {
public void printtwo() {
System.out.println("printing of class B");
}}
class inheritance {
public static void main(String args[]) {
B obj=new B();
obj.printtwo();
obj.printone();
}}

