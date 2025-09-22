public class PojoDemo{
    public static void main(String args[]) {
        ComplexNumber c1 = new Complex(4,5);
        ComplexNumber c2 = new Complex(2,3);

        System.out.println("First Complex Number:" + c1);
        System.out.println("Second Complex Number:" + c2);

        Complex sum = c1.add(c2);
        Complex diff = c1.subtract(c2);
        Complex product = c1.muliply(c2);


        System.out.println("\nResults:");
               System.out.println("Addition:" + sum);
               System.out.println("Subtraction:" + diff);
               System.out.println("Multiplication:" + product);
    }
}
