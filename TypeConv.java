class TypeConv{
    public static void main(String[] args){
        //Primitive datatypes
        byte b1 = 10;
        short s1 = b1;
        int i1 = b1;
        long l1 = b1;
        float f1 = b1;
        double d1 = b1;
        System.out.println(s1);
        System.out.println(i1);
        System.out.println(l1);
        System.out.println(f1);
        System.out.println(d1);

        short s2 = 24;
        int i2 = s2;
        long l2 = s2;
        float f2 = s2;
        double d2 = s2;
        System.out.println(i2);
        System.out.println(l2);
        System.out.println(f2);
        System.out.println(d2);

        int i3 = 345;
        long l3 = i3;
        float f3 = i3;
        double d3 = i3;
        System.out.println(l3);
        System.out.println(f3);
        System.out.println(d3);       

        long l4 = 765;
        float f4 = l4;
        double d4 = l4;
        System.out.println(f4);
        System.out.println(d4); 

        float f5 = 1.345f;
        double d5 = f5;
        System.out.println(d5); 

        char a = 'A';
        int i5 = a;
        System.out.println(i5);



        // Explicit conv - 23 conv
        byte b = 65;
        short s = 100;
        int i = 1000;
        long l = 10000L;
        float f = 123.45f;
        double d = 12345.678;
        char c = 'A';

        // 1. Byte conversions
        char c1 = (char)b;

        // 2. Short conversions
        byte b6 = (byte)s;
        char c2 = (char)s;

        // 3. Int conversions
        short s6 = (short)i;
        byte b2 = (byte)i;
        char c3 = (char)i;

        // 4. Long conversions
        int i6 = (int)l;
        short s7 = (short)l;
        byte b3 = (byte)l;
        char c4 = (char)l;

        // 5. Float conversions
        long l6 = (long)f;
        int i7 = (int)f;
        byte b4 = (byte)f;
        short s3 = (short)f;
        char c5 = (char)f;

        // 6. Double conversions
        float f7 = (float)d;
        long l7 = (long)d;
        int i8 = (int)d;
        short s4 = (short)d;
        byte b5 = (byte)d;
        char c6 = (char)d;

        // 7. Char conversions
        byte b9 = (byte)c;
        short s5 = (short)c;

        System.out.println("Byte to Char: " + c1);
        System.out.println("Short to Byte: " + b6);
        System.out.println("Short to Char: " + c2);

        System.out.println("Int to Short: " + s6);
        System.out.println("Int to Byte: " + b2);
        System.out.println("Int to Char: " + c3);

        System.out.println("Long to Int: " + i6);
        System.out.println("Long to Short: " + s7);
        System.out.println("Long to Byte: " + b3);
        System.out.println("Long to Char: " + c4);

        System.out.println("Float to Long: " + l6);
        System.out.println("Float to Int: " + i7);
        System.out.println("Float to Byte: " + b4);
        System.out.println("Float to Short: " + s3);
        System.out.println("Float to Char: " + c5);

        System.out.println("Double to Float: " + f7);
        System.out.println("Double to Long: " + l7);
        System.out.println("Double to Int: " + i8);
        System.out.println("Double to Short: " + s4);
        System.out.println("Double to Byte: " + b5);
        System.out.println("Double to Char: " + c6);

        System.out.println("Char to Byte: " + b9);
        System.out.println("Char to Short: " + s5);
        

    }
}