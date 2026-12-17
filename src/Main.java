import java.util.Scanner;

public class Main {
    private static final String PERSONAL_LOSENORD = "1234";

    public static void main(String[] args) {
        HittegodsRegister register = new HittegodsRegister();
        Scanner scanner = new Scanner(System.in);

        boolean personalInloggad = false;
        boolean kör = true;

        while (kör) {
            System.out.println("\n--- HITTEGODS ---");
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
                    register.visaAlla();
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

    private static Hittegods hittaMedId(HittegodsRegister register, int id) {
        for (Hittegods h : register.listan) {
            if (h.getId() == id) {
                return h;
            }
        }
        return null;
    }

    private static void sök(HittegodsRegister register, Scanner scanner) {
        System.out.print("Sök på ID eller text (namn/beskrivning/plats): ");
        String input = scanner.nextLine();

        try {
            int id = Integer.parseInt(input);
            Hittegods item = hittaMedId(register, id);
            if (item == null) {
                System.out.println("Inget hittegods med ID " + id + " hittades.");
            } else {
                System.out.println(item.beskrivningDetaljer());
            }
        } catch (NumberFormatException e) {
            register.sok(input);
        }
    }

    private static void läggTill(HittegodsRegister register, Scanner scanner) {
        try {
            System.out.print("Ange ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            if (hittaMedId(register, id) != null) {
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

            register.listan.add(nytt);
            System.out.println("Objektet lades till.");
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

            Hittegods item = hittaMedId(register, id);
            if (item == null) {
                System.out.println("Inget objekt med ID " + id + " hittades.");
                return;
            }

            System.out.print("Ange ny plats: ");
            String nyPlats = scanner.nextLine();

            if (nyPlats != null && !nyPlats.isBlank()) {
                item.setHittadPlats(nyPlats);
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

            Hittegods item = hittaMedId(register, id);
            if (item != null) {
                register.listan.remove(item);
                System.out.println("Objektet togs bort.");
            } else {
                System.out.println("Inget objekt med ID " + id + " hittades.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Felaktigt ID. Ange en siffra.");
        }
    }
}