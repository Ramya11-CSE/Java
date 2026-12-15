import java.util.Scanner;
class Maximum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int max = (a>b && a>c && a>d) ? a : (b>c && b>d) ? b : (c>d) ? c : d;
        System.out.println(max);
    }
}