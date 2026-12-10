public abstract class Hittegods {
    private int id;
    private String titel;
    private String beskrivning;
    private String hittadPlats;
    private int hittadDatum;
    private static int totaltHittad;

    public Hittegods(int id, String titel, String beskrivning, String hittadPlats, int hittadDatum ) {
        setId(id);
        setTitel(titel);
        setBeskrivning(beskrivning);
        setHittadPlats(hittadPlats);
        setHittadDatum(hittadDatum);
        totaltHittad++;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID måste vara större än 0");
        }
        this.id = id;
    }

    public void setTitel(String titel) {
        if (titel == null || titel.isBlank()) {
            throw new IllegalArgumentException("Titel får inte vara tom.");
        }
        this.titel = titel.trim();
    }

    public void setBeskrivning(String beskrivning) {
        if (beskrivning ==null || beskrivning.isBlank()) {
            throw new IllegalArgumentException("Beskrivning får inte vara tom.");
        }
        this.beskrivning = beskrivning.trim();
    }

    public void setHittadPlats(String hittadPlats) {
        if (hittadPlats == null || hittadPlats.isBlank()) {
            throw new IllegalArgumentException("Upphittad plats får inte vara tom.");
        }
        this.hittadPlats = hittadPlats.trim();
    }

    public void setHittadDatum(int hittadDatum) {
        if (hittadDatum <= 0) {
            throw new IllegalArgumentException("Datum måste vara större än 0.");
        }
        this.hittadDatum = hittadDatum;
    }


    public int getId() {
        return id;
    }

    public String getTitel() {
        return titel;
    }

    public String getBeskrivning() {
        return beskrivning;
    }

    public String gethittadPlats() {
        return hittadPlats;
    }

    public int getHittadDatum() {
        return hittadDatum;
    }

    public int getTotaltHittad() {
        return totaltHittad;
    }

    public abstract String beskrivningDetaljer();

}


