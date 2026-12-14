    public class Klader extends Hittegods {
    private String storlek;
    private String farg;

    public Klader (int id, String titel, String beskrivning, String hittadPlats, int hittadDatum, String storlek, String farg) {
        super (id, titel, beskrivning, hittadPlats, hittadDatum);
        setStorlek(storlek);
        setFarg(farg);
    }

    public String getStorlek() {
        return storlek;
    }

    public void setStorlek(String storlek) {
        if (storlek != null && !storlek.isBlank()) {
            this.storlek = storlek.trim();
        } else {
            System.out.println("Ogiltig storlek: får inte vara tom. Sätter till Okänd.");
            this.storlek = "Okänd";
        }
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

    @Override
    public String beskrivningDetaljer() {
        return "Kläder [ID: " + getId() + "] " + getTitel() +
                " | Storlek: " + storlek +
                " | Färg: " + farg +
                " | Beskrivning: " + getBeskrivning() +
                " | Plats: " + gethittadPlats() +
                " | Datum: " + getHittadDatum();
        }
}
