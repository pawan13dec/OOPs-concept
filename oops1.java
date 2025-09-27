public class pen {
    String color;
    String typr;
    public void  write(){
        System.out.println("writting something !!");
    } 
    public void printcolor(){
        System.out.println(this.color);
    }
}
 
class Student{
    
}

 class oops{
    public static void main(String[] args) {
        pen pen1 = new pen();
        pen1.color = "red";
        pen1.typr = "ballpoint";
         pen pen2 = new pen();
        pen2.color = "yellow";
        pen2.typr = "gel";
        pen1.write();
        
        pen1.printcolor();
        pen2.printcolor();
    }

    
}
