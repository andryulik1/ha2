package h1;


public class H1_main {
    public static void main(String[] args) {

        int z = 200;

        if (z > 10)  {
                System.out.println("Die Zahl ist größer als 10");
                z = z - 10;
        }
        else {
            System.out.println("Die Zahl ist weniger als 10");
        }
        System.out.println( "Endwert von z: " + z);
        }
    }
