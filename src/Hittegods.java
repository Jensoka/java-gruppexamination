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
        if (id > 0) {
            this.id =id;
        } else {
            System.out.println("Ogiltigt ID: måste vara större än 0. Sätter till 1.");
            this.id = 1;
        }
    }

    public void setTitel(String titel) {
        if (titel != null && !titel.isBlank()) {
            this.titel = titel.trim();
        } else {
            System.out.println("Ogiltig titel: får inte vara tom. Sätter till Okänd titel.");
            this.titel = "Okänd titel";
        }
    }

    public void setBeskrivning(String beskrivning) {
      if (beskrivning != null && !beskrivning.isBlank()) {
          this.beskrivning = beskrivning.trim();
      } else {
          System.out.println("Ingen beskrivning angiven: sätter till Ingen beskrivning.");
          this.beskrivning = "Ingen beskrivning";
      }
    }

    public void setHittadPlats(String hittadPlats) {
        if (hittadPlats != null && !hittadPlats.isBlank()) {
            this.hittadPlats = hittadPlats.trim();
        } else {
            System.out.println("Ogiltig plats: får inte vara tom. Sätter till Okänd plats.");
            this.hittadPlats = "Okänd plats";
        }
    }

    public void setHittadDatum(int hittadDatum) {
        if (hittadDatum > 0) {
            this.hittadDatum = hittadDatum;
        } else {
            System.out.println("Ogiltigt datum: måste vara större än 0. Sätter till 0.");
            this.hittadDatum = 0;
        }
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


