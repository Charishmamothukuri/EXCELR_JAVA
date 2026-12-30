import java.util.Scanner;

class Scaner{
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);

        System.out.println("Enter a value:");

        byte b1 = sc.nextByte();
        System.out.println(b1);

        short s = sc.nextShort();
        System.out.println(s);

        int i1 = sc.nextInt();
        System.out.println(i1);

        long l1 = sc.nextLong();
        System.out.println(l1);

        float f1 = sc.nextFloat();
        System.out.println(f1);

        double d1 = sc.nextDouble();
        System.out.println(d1);

        boolean bool1 = sc.nextBoolean();
        System.out.println(bool1);
        
        char ch1 = sc.next().charAt(0);
        System.out.println(ch1);
        sc.nextLine();

        String st = sc.nextLine();
        System.out.println(st);

        sc.close();

    }
}