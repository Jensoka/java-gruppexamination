import java.util.List;
import java.util.Scanner;

public class Main {
    // Byt lösenord till det ni vill använda
    private static final String PERSONAL_LOSENORD = "1234";

    public static void main(String[] args) {
        HittegodsRegister register = new HittegodsRegister();
        Scanner scanner = new Scanner(System.in);

        // Startdata så att programmet visar något direkt
        register.laggTill(new Elektronik(
                1,
                "Hörlurar",
                "Svarta trådlösa hörlurar i fodral",
                "Centralstationen",
                20261211,
                "Apple",
                "AirPods Pro"
        ));
        register.laggTill(new Elektronik(
                2,
                "Surfplatta",
                "Surfplatta med skärmskydd",
                "Bussen linje 16",
                20261210,
                "Samsung",
                "Galaxy Tab"
        ));

        boolean personalInloggad = false;
        boolean kör = true;

        while (kör) {
            System.out.println("\n--- HITEGODS ---");
            System.out.println("1. Visa alla");
            System.out.println("2. Söka");
            System.out.println(personalInloggad
                    ? "3. Logga ut (personal)"
                    : "3. Logga in som personal");
            System.out.println("4. Lägg till (personal)");
            System.out.println("5. Ändra (personal)");
            System.out.println("6. Ta bort (personal)");
            System.out.println("0. Avsluta");
            System.out.print("Välj: ");

            int val;
            try {
                val = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Felaktig inmatning. Ange en siffra.");
                continue;
            }

            switch (val) {
                case 1:
                    visaAlla(register);
                    break;

                case 2:
                    sök(register, scanner);
                    break;

                case 3:
                    if (personalInloggad) {
                        personalInloggad = false;
                        System.out.println("Du är nu utloggad.");
                    } else {
                        System.out.print("Ange lösenord: ");
                        String lösen = scanner.nextLine();
                        if (lösen.equals(PERSONAL_LOSENORD)) {
                            personalInloggad = true;
                            System.out.println("Inloggad som personal.");
                        } else {
                            System.out.println("Fel lösenord.");
                        }
                    }
                    break;

                case 4:
                    if (personalInloggad) {
                        läggTill(register, scanner);
                    } else {
                        System.out.println("Du måste vara inloggad som personal.");
                    }
                    break;

                case 5:
                    if (personalInloggad) {
                        ändra(register, scanner);
                    } else {
                        System.out.println("Du måste vara inloggad som personal.");
                    }
                    break;

                case 6:
                    if (personalInloggad) {
                        taBort(register, scanner);
                    } else {
                        System.out.println("Du måste vara inloggad som personal.");
                    }
                    break;

                case 0:
                    kör = false;
                    System.out.println("Avslutar programmet.");
                    break;

                default:
                    System.out.println("Ogiltigt val, försök igen.");
            }
        }

        scanner.close();
    }

    private static void visaAlla(HittegodsRegister register) {
        if (register.getAlla().isEmpty()) {
            System.out.println("Listan är tom.");
            return;
        }
        for (Hittegods item : register.getAlla()) {
            System.out.println(item.beskrivningDetaljer());
        }
    }

    // Gäst kan söka på både ID (siffra) och text (namn/beskrivning)
    private static void sök(HittegodsRegister register, Scanner scanner) {
        System.out.print("Sök på ID eller text (namn/beskrivning): ");
        String input = scanner.nextLine();

        try {
            int id = Integer.parseInt(input);
            Hittegods item = register.hittaMedId(id);
            if (item == null) {
                System.out.println("Inget hittegods med ID " + id + " hittades.");
            } else {
                System.out.println(item.beskrivningDetaljer());
            }
        } catch (NumberFormatException e) {
            List<Hittegods> traffar = register.sok(input);
            if (traffar.isEmpty()) {
                System.out.println("Ingen träff");
            } else {
                for (Hittegods item : traffar) {
                    System.out.println(item.beskrivningDetaljer());
                }
            }
        }
    }

    private static void läggTill(HittegodsRegister register, Scanner scanner) {
        try {
            System.out.print("Ange ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            if (register.hittaMedId(id) != null) {
                System.out.println("Det finns redan ett objekt med det ID:t.");
                return;
            }

            System.out.println("Välj typ: 1. Elektronik, 2. Kläder, 3. Värdesak, 4. Cykel");
            int typ = Integer.parseInt(scanner.nextLine());
            if (typ < 1 || typ > 4) {
                System.out.println("Ogiltig objekttyp.");
                return;
            }

            System.out.print("Namn: ");
            String namn = scanner.nextLine();

            System.out.print("Beskrivning: ");
            String beskrivning = scanner.nextLine();

            System.out.print("Hittad plats: ");
            String plats = scanner.nextLine();

            System.out.print("Datum (ÅÅÅÅMMDD): ");
            int datum = Integer.parseInt(scanner.nextLine());

            Hittegods nytt;
            switch (typ) {
                case 1:
                    System.out.print("Elektroniktyp: ");
                    String elektroniktyp = scanner.nextLine();
                    System.out.print("Märke: ");
                    String märke = scanner.nextLine();
                    nytt = new Elektronik(id, namn, beskrivning, plats, datum, elektroniktyp, märke);
                    break;
                case 2:
                    System.out.print("Storlek: ");
                    String storlek = scanner.nextLine();
                    System.out.print("Färg: ");
                    String klädfärg = scanner.nextLine();
                    nytt = new Klader(id, namn, beskrivning, plats, datum, storlek, klädfärg);
                    break;
                case 3:
                    nytt = new Vardesak(id, namn, beskrivning, plats, datum);
                    break;
                case 4:
                    System.out.print("Färg: ");
                    String cykelfärg = scanner.nextLine();
                    System.out.print("Ramnummer: ");
                    String ramnummer = scanner.nextLine();
                    nytt = new Cykel(id, namn, beskrivning, plats, datum, cykelfärg, ramnummer);
                    break;
                default:
                    throw new IllegalStateException("Okänd objekttyp.");
            }

            if (register.laggTill(nytt)) {
                System.out.println("Objektet lades till.");
            } else {
                System.out.println("Kunde inte lägga till objektet.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Felaktig inmatning. ID och datum måste vara siffror.");
        } catch (IllegalArgumentException e) {
            System.out.println("Ogiltiga uppgifter: " + e.getMessage());
        }
    }

    private static void ändra(HittegodsRegister register, Scanner scanner) {
        try {
            System.out.print("Ange ID på objektet som ska ändras: ");
            int id = Integer.parseInt(scanner.nextLine());

            if (register.hittaMedId(id) == null) {
                System.out.println("Inget objekt med ID " + id + " hittades.");
                return;
            }

            System.out.print("Ange ny plats: ");
            String nyPlats = scanner.nextLine();

            if (register.uppdateraPlats(id, nyPlats)) {
                System.out.println("Platsen uppdaterades.");
            } else {
                System.out.println("Ogiltig plats. Den får inte vara tom.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Felaktigt ID. Ange en siffra.");
        }
    }

    private static void taBort(HittegodsRegister register, Scanner scanner) {
        try {
            System.out.print("Ange ID på objektet som ska tas bort: ");
            int id = Integer.parseInt(scanner.nextLine());

            if (register.taBortMedId(id)) {
                System.out.println("Objektet togs bort.");
            } else {
                System.out.println("Inget objekt med ID " + id + " hittades.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Felaktigt ID. Ange en siffra.");
        }
    }
}