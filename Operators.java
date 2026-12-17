public class OperatorsAlt {

    public static void main(String[] args) {
        // 1. Ինտեգր թվերի թվաբանական գործողություններ
        int num1 = 8;
        int num2 = 6;

        System.out.println("num1 + num2 = " + (num1 + num2));
        System.out.println("num1 * num2 = " + (num1 * num2));
        System.out.println("num1 / num2 = " + (num1 / num2));
        System.out.println("num1 - num2 = " + (num1 - num2));
        System.out.println("num1 % num2 = " + (num1 % num2));

        // 2. Double թվերի թվաբանական գործողություններ
        double d1 = 6.4;
        double d2 = 0.03;

        System.out.println("d1 + d2 = " + (d1 + d2));
        System.out.println("d1 * d2 = " + (d1 * d2));
        System.out.println("d1 / d2 = " + (d1 / d2));
        System.out.println("d1 - d2 = " + (d1 - d2));
        System.out.println("d1 % d2 = " + (d1 % d2));

        // 3. Արտահայտությունների հաշվարկ
        int expr1 = 2 * ((5 + 3) * 4 - 8);
        int expr2 = 2 * 5 + 3 * 4 - 8;

        System.out.println("expr1 = " + expr1);
        System.out.println("expr2 = " + expr2);

        // 4. Ունար օպերատորներ (Unary Operators)
        int posVal = 10;
        int negVal = -88;
        boolean flag = true;

        System.out.println(-posVal);
        System.out.println(-negVal);
        System.out.println(+posVal);
        System.out.println(-posVal + 92);
        System.out.println(!flag);
        System.out.println(!!flag);
        System.out.println(posVal++);
        System.out.println(--negVal);

        int k = 3;
        int t = ++k * 5 / k-- + --k;
        System.out.println("k is " + k);
        System.out.println("t is " + t);

        assignmentOperator();
        relationalOperators();
        popox1p();
        popox2p();
        additionalTasks();
        bitLogOp();
        shiftOp();
    }

    public static void assignmentOperator() {
        int intVal = (int) 1.0;
        short shortVal = (short) 1921222;

        System.out.println(intVal);
        System.out.println(shortVal);
        System.out.println(2147483647 + 1);

        boolean firstFlag = false;
        boolean secondFlag = (firstFlag = true);

        System.out.println(firstFlag);
        System.out.println(secondFlag);
    }

    public static void relationalOperators() {
        int left = 10;
        int right = 20;

        System.out.println(left < right);
        System.out.println(left <= right);
        System.out.println(left >= right);
        System.out.println(left > right);
    }

    public static void additionalTasks() {
        // 1) float արժեքի ճիշտ նշանակում
        float fVal = 2.1f;

        // 2) byte գումարման casting
        byte b1 = 5;
        byte b2 = 10;
        byte bSum = (byte) (b1 + b2);

        // 3) short արտադրյալի casting
        short s1 = 10;
        short s2 = 3;
        short sProd = (short) (s1 * s2);

        // 4) long և int արտադրյալի casting դեպի int
        long lVal = 10L;
        int iVal = 5;
        iVal = (int) (lVal * iVal);

        System.out.println(fVal + ", " + bSum + ", " + sProd + ", " + iVal);
    }

    public static void popox1p() {
        int x = 7;
        int y = 1;
        int temp = x;
        x = y;
        y = temp;
    }

    public static void popox2p() {
        int x = 7;
        int y = 1;
        x = x + y;
        y = x - y;
        x = x - y;
    }

    public static void bitLogOp() {
        int a = 8;
        int b = 3;

        System.out.println(a & b);
        System.out.println(a ^ b);
        System.out.println(a | b);
        System.out.println(~a);
        System.out.println(true || (a < 4));
        System.out.println((b >= 6) || (++a <= 7));
        System.out.println((a < b) ? a : b);
        System.out.println(b ^ b);
    }

    public static void shiftOp() {
        System.out.println(10 << 2);
        System.out.println(-10 << 3);
        System.out.println(20 >> 2);
        System.out.println(15 >> 3);

        int base = 2;
        System.out.println(base << 3); // * 8
        System.out.println(base << 4); // * 16
    }
}
