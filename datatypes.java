public class Main {
    public static void main(String[] args) {
    //primitive data types
      Boolean a = false;
      Boolean b = true;
      char c ='A';
      byte y =10;
      byte k =5;
      short e =3;
      short g =4;
      long h=1000;
      long j=2000;
      int i=10;
      float f= 64.333f;
      double d = 10.15;
      //non primitive data types
      String str = "Hello world";
      int[]arr ={5,6,7,8,9};
      System.out.println("a= " + a);
      System.out.println("b= " + b);
      System.out.println("c= " + c);
      System.out.println("y= " + y);
      System.out.println("k= " + k);
      System.out.println("e= " + e);
      System.out.println("g= " + g);
      System.out.println("h= " + h);
      System.out.println("j= " + j);
      System.out.println("i= " + i);
      System.out.println("f= " + f);
      System.out.println("d= " + d);
      System.out.println(str);
       for(int members:arr){
         System.out.print(members+ ",");
         
  }
}
}