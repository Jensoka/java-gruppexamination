import java.util.ArrayList;
import java.util.List;

public class HittegodsRegister {
    List<Hittegods> listan = new ArrayList<>();

    public HittegodsRegister() {
            listan.add(new Elektronik(101, "iPhone 15", "Svart mobil med sprucket skärmskydd", "Centralstationen", 20261201, "Mobiltelefon", "Apple"));
            listan.add(new Klader(102, "Vinterjacka", "Varm dunjacka med huva", "Buss 4", 20261203, "L", "Mörkblå"));
            listan.add(new Elektronik(103, "WH-1000XM5", "Trådlösa over-ear-lurar i fodral", "T-Centralen", 20261205, "Hörlurar", "Sony"));
            listan.add(new Klader(104, "Stickad halsduk", "Mjuk ullhalsduk", "Slussen", 20261208, "One Size", "Grå"));
            listan.add(new Vardesak(105, "Nyckelknippa", "Tre hemnycklar med blå nyckelring", "Odenplan", 20261211));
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
