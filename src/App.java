import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        HashMap<String, Vara> varor = new HashMap<>();

        varor.put("Kaffe", new Vara("Kaffe", 25, 5));
        varor.put("Bulle", new Vara("Bulle", 20, 5));
        varor.put("Läsk", new Vara("Läsk", 15, 3));
        varor.put("Glass", new Vara("Glass", 10, 3));
        varor.put("Godispåse", new Vara("Godis Påse", 10, 3));

        double totalVinst = 0;

        while (true) {

            System.out.println("Kiosk varuregister:");
            System.out.println(varor.toString());

            System.out.println("Ange såld vara:");
            String inputVara = scanner.nextLine();

            if (varor.containsKey(inputVara) && varor != null) {
                Vara varan = varor.get(inputVara);
                if (!varor.get(inputVara).sälj()) {
                    System.out.println("Varan tog slut i butiken");
                } else {
                    varan.sälj();
                }

                double vinst = varan.getPris() / 2;
                totalVinst += vinst;
                System.out.println("Vinst: " + totalVinst);
            } else {
                System.out.println("Du har angett fel namn");
            }

        }
    }
}
