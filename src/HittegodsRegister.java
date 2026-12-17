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

    public boolean laggTill(Hittegods item) {
        if (item == null) {
            return false;
        }

        if (hittaMedId(item.getId()) != null) {
            return false;
        }
        listan.add(item);
        return true;
    }

    public Hittegods hittaMedId(int id) {
        for (Hittegods item : listan) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    public List<Hittegods> sok(String text) {
        List<Hittegods> traffar = new ArrayList<>();
        if (text == null || text.isBlank()) {
            return traffar;
        }
        String litenText = text.toLowerCase();
        for (Hittegods item : listan) {
            if (item.beskrivningDetaljer().toLowerCase().contains(litenText)) {
                traffar.add(item);
            }
        }
        return traffar;
    }

    public boolean uppdateraPlats(int id, String nyPlats) {
        Hittegods item = hittaMedId(id);
        if (item == null || nyPlats == null || nyPlats.isBlank()) {
            return false;
        }
        item.setHittadPlats(nyPlats);
        return true;
    }

    // Krav 7: ta bort
    public boolean taBortMedId(int id) {
        Hittegods item = hittaMedId(id);
        if (item == null) {
            return false;
        }
        return listan.remove(item);
    }

    public List<Hittegods> getAlla() {
        return new ArrayList<>(listan);
    }
}