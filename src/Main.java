import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        DataKarakter database = new DataKarakter();

        int pilihan = getPilihan(database, input);


        System.out.println("Game");
        System.out.println("\n=================================");
        System.out.println("      ⚔  STAT CHARA ⚔");
        System.out.println("=================================");

        if (database.getCharacter(pilihan) != null) {
            database.getCharacter(pilihan).displayinfo();
        } else {
            System.out.println("Pilihan tidak valid!");
        }

        input.close();
    }

    private static int getPilihan(DataKarakter database, Scanner input) {
        database.TampilakanListKarakter();

        System.out.print("\nPilih karakter (1-3): ");
        int pilihan = input.nextInt();
        return pilihan;
    }
}
