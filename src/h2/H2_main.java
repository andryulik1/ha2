package h2;

public class H2_main {
    public static void main(String[] args) {
    int i = 4;
    int j = 8;
    int k = 89;
    int min = 3;
    int max = 10;


        min = Math.min(Math.min(i, j), k);
        max = Math.max(Math.max(i, j), k);

        System.out.println("Min ist: " + min);
        System.out.println("Max ist: " + max);

}
}
