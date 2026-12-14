public class Elektronik extends Hittegods {
    private String typ;
    private String marke;

    public Elektronik(int id, String titel, String beskrivning, String hittadPlats, int hittadDatum, String typ, String marke) {
        super(id, titel, beskrivning, hittadPlats, hittadDatum);
        setTyp(typ);
        setMarke(marke);
    }

    public String getTyp() {
        return typ;
    }

    public void setTyp(String typ) {
        if (typ != null && !typ.isBlank()) {
            this.typ = typ.trim();
        } else {
                System.out.println("Ogiltig typ: får inte vara tom. Sätter till Okänd typ.");
                this.typ = "Okänd typ";
            }
    }

    public String getMarke() {
        return marke;
    }

    public void setMarke(String marke) {
        if (marke != null && !marke.isBlank()) {
            this.marke = marke.trim();
        } else {
            System.out.println("Ogiltigt märke: får inte vara tomt. Sätter till Okänt.");
            this.marke = "Okänt";
        }
    }

    @Override
    public String beskrivningDetaljer() {
        return "Elektronik [ID: " + getId() + "] " + getTitel() +
                " | Typ: " + typ +
                " | Märke: " + marke +
                " | Beskrivning: " + getBeskrivning() +
                " | Plats: " + gethittadPlats() +
                " | Datum: " + getHittadDatum();
    }
}
