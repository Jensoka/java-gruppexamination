import java.util.ArrayList;
import java.util.List;

public class HittegodsRegister {
    List<Hittegods> listan = new ArrayList<>();

    public HittegodsRegister() {
        listan.add(new Elektronik(101, "iPhone 15", "Svart mobil", "Centralstationen", 20261201, "Apple"));
        listan.add(new Klader(102, "Vinterjacka", "Mörkblå jacka", "Buss 4", 20261203, "L"));
        listan.add(new Elektronik(103, "Hörlurar", "Trådlösa Sony-lurar", "T-Centralen", 20261205, "Sony"));
        listan.add(new Klader(104, "Halsduk", "Grå ullhalsduk", "Slussen", 20261208, "One Size"));
    }

    public void visaAlla() {
        for (Hittegods h : listan) {
            System.out.println(h.beskrivningDetaljer());

        }
    }


}
