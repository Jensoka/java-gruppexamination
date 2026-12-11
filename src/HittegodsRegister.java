import java.util.ArrayList;
import java.util.List;

public class HittegodsRegister {
    List<Hittegods> listan = new ArrayList<>();

    public HittegodsRegister() {
        listan.add(new Elektronik(101, "iPhone 15", "Svart mobil", "Centralstationen", 20261201, "Apple"));
        listan.add(new Klader(102, "Vinterjacka", "Mörkblå jacka", "Buss 4", 20261203, "L"));
        listan.add(new Elektronik(103, "Hörlurar", "Trådlösa Sony-lurar", "T-Centralen", 20261205, "Sony"));
        listan.add(new Klader(104, "Halsduk", "Grå ullhalsduk", "Slussen", 20261208, "One Size"));
        listan.add(new Vardesak(105, "Nyckelknippa", "Tre hemnycklar med blå nyckelring", "Odenplan", 20261211, "Nycklar"));

    }

    public void visaAlla() {
        for (Hittegods h : listan) {
            System.out.println(h.beskrivningDetaljer());

        }
    }

    public void sok(String sokord) {
        System.out.println("Sök: " + sokord);
        int antal = 0;

        for (Hittegods h : listan) {
            if (h.getTitel().toLowerCase().contains(sokord.toLowerCase()) ||
                    h.getBeskrivning().toLowerCase().contains(sokord.toLowerCase()) ||
                    h.gethittadPlats().toLowerCase().contains(sokord.toLowerCase())) {

                System.out.println(h.beskrivningDetaljer());
                antal++;
            }
        }

        if (antal == 0) {
            System.out.println("Ingen träff");
        }
    }




}
