public abstract class Hittegods {
    private int id;
    private String titel;
    private String beskrivning;
    private String hittadPlats;
    private int hittadDatum;
    private static int totaltHittad;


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

}
