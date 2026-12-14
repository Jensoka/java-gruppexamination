public class Vardesak extends Hittegods {

    public Vardesak(int id, String titel, String beskrivning, String hittadPlats, int hittadDatum) {
        super(id, titel, beskrivning, hittadPlats, hittadDatum);
    }

    @Override
    public String beskrivningDetaljer() {
        return "Värdesak [ID: " + getId() + "] " + getTitel() +
                " | Beskrivning: " + getBeskrivning() +
                " | Plats: " + gethittadPlats() +
                " | Datum: " + getHittadDatum();
    }
}
