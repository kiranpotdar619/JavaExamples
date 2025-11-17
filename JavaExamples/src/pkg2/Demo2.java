package pkg2;

import pkg1.*;

class Demo2 {
    public static void main(String args[]) {
      
        Demo1 obj = new Demo1();
        obj.display();			//called method from pkg1
    }
}
