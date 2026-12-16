public class Cykel extends Hittegods {
    private String farg;
    private String ramnummer;

    public Cykel(int id, String titel, String beskrivning, String hittadPlats, int hittadDatum, String farg, String ramnummer) {
        super(id, titel, beskrivning, hittadPlats, hittadDatum);
        setFarg(farg);
        setRamnummer(ramnummer);
    }

    public String getFarg() {
        return farg;
    }

    public void setFarg(String farg) {
        if (farg != null && !farg.isBlank()) {
            this.farg = farg.trim();
        } else {
            System.out.println("Ogiltig färg: får inte vara tom. Sätter till Okänd.");
            this.farg = "Okänd";
        }
    }

    public String getRamnummer() {
        return ramnummer;
    }

    public void setRamnummer(String ramnummer) {
        if (ramnummer != null && !ramnummer.isBlank()) {
            this.ramnummer = ramnummer.trim();
        } else {
            System.out.println("Ogiltigt ramnummer: får inte vara tomt. Sätter till Saknas.");
            this.ramnummer = "Saknas";
        }
    }

    @Override
    public String beskrivningDetaljer() {
        return "Cykel [ID: " + getId() + "] " + getTitel() +
                " | Färg: " + farg +
                " | Ramnummer: " + ramnummer +
                " | Beskrivning: " + getBeskrivning() +
                " | Plats: " + gethittadPlats() +
                " | Datum: " + getHittadDatum();
    }
}