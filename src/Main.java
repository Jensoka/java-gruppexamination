public class Main {
    public static void main(String[] args) {
        HittegodsRegister register = new HittegodsRegister();
        Elektronik horlurar = new Elektronik(
                1,
                "Hörlurar",
                "Svarta trådlösa hörlurar i fodral",
                "Centralstationen",
                20261211,
                "Apple",
                "AirPods Pro"
        );

        Elektronik surfplatta = new Elektronik(
                2,
                "Surfplatta",
                "Surfplatta med skärmskydd",
                "Bussen linje 16",
                20261210,
                "Samsung",
                "Galaxy Tab"
        );

        register.laggTill(horlurar);
        register.laggTill(surfplatta);

        for (Hittegods item : register.getAlla()) {
            System.out.println(item.beskrivningDetaljer());
        }
    }
}




