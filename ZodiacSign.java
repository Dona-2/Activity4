import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Month: ");
        String month = input.nextLine();

        System.out.print("Enter Day: ");
        int day = input.nextInt();

        // Aries: March 21 – April 19
        if (month.equalsIgnoreCase("March")) {
            if (day >= 21 && day <= 31) {
                System.out.println("Ang horoscope mo Aries ay...");
                System.out.println("Magiging confident ka today sa coding… hanggang sa makita mo ang error na: missing ; sa line 2.");
            } else if (day >= 1 && day <= 20) { // Pisces: Feb 19 – Mar 20
                System.out.println("Ang horoscope mo Pisces ay...");
                System.out.println("Magiging smooth ang coding mo today… hanggang sa ma-delete mo ang buong file by accident.");
            } else {
                System.out.println("Invalid Input!");
            }
        } 
        else if (month.equalsIgnoreCase("April")) {
            if (day >= 1 && day <= 19) {
                System.out.println("Ang horoscope mo Aries ay...");
                System.out.println("Magiging confident ka today sa coding… hanggang sa makita mo ang error na: missing ; sa line 2.");
            } else if (day >= 20 && day <= 30) { // Taurus: Apr 20 – May 20
                System.out.println("Ang horoscope mo Taurus ay...");
                System.out.println("Makakagawa ka ng program na gumagana… pero hindi mo na alam kung paano mo siya napaandar.");
            } else {
                System.out.println("Invalid Input!");
            }
        }
        else if (month.equalsIgnoreCase("May")) {
            if (day >= 1 && day <= 20) { // Taurus
                System.out.println("Ang horoscope mo Taurus ay...");
                System.out.println("Makakagawa ka ng program na gumagana… pero hindi mo na alam kung paano mo siya napaandar.");
            } else if (day >= 21 && day <= 31) { // Gemini
                System.out.println("Ang horoscope mo Gemini ay...");
                System.out.println("May dalawang tab kang bukas: Java code at StackOverflow. Guess mo kung saan ka mas nakatingin today.");
            } else {
                System.out.println("Invalid Input!");
            }
        }
        else if (month.equalsIgnoreCase("June")) {
            if (day >= 1 && day <= 21) { // Gemini
                System.out.println("Ang horoscope mo Gemini ay...");
                System.out.println("May dalawang tab kang bukas: Java code at StackOverflow. Guess mo kung saan ka mas nakatingin today.");
            } else if (day >= 22 && day <= 30) { // Cancer
                System.out.println("Ang horoscope mo Cancer ay...");
                System.out.println("Akala mo tama na ang code mo… pero may lalabas na bagong error pagkatapos mong ayusin yung isa.");
            } else {
                System.out.println("Invalid Input!");
            }
        }
        else if (month.equalsIgnoreCase("July")) {
            if (day >= 1 && day <= 22) { // Cancer
                System.out.println("Ang horoscope mo Cancer ay...");
                System.out.println("Akala mo tama na ang code mo… pero may lalabas na bagong error pagkatapos mong ayusin yung isa.");
            } else if (day >= 23 && day <= 31) { // Leo
                System.out.println("Ang horoscope mo Leo ay...");
                System.out.println("Tatawagin ka ng instructor para i-explain ang code mo… sasabihin mo: \"Sir gumana siya bigla.\"");
            } else {
                System.out.println("Invalid Input!");
            }
        }
        else if (month.equalsIgnoreCase("August")) {
            if (day >= 1 && day <= 22) { // Leo
                System.out.println("Ang horoscope mo Leo ay...");
                System.out.println("Tatawagin ka ng instructor para i-explain ang code mo… sasabihin mo: \"Sir gumana siya bigla.\"");
            } else if (day >= 23 && day <= 31) { // Virgo
                System.out.println("Ang horoscope mo Virgo ay...");
                System.out.println("Ikaw ang magiging class hero today… dahil ikaw lang ang nakakaalam kung saan ilalagay ang Scanner.");
            } else {
                System.out.println("Invalid Input!");
            }
        }
        else if (month.equalsIgnoreCase("September")) {
            if (day >= 1 && day <= 22) { // Virgo
                System.out.println("Ang horoscope mo Virgo ay...");
                System.out.println("Ikaw ang magiging class hero today… dahil ikaw lang ang nakakaalam kung saan ilalagay ang Scanner.");
            } else if (day >= 23 && day <= 30) { // Libra
                System.out.println("Ang horoscope mo Libra ay...");
                System.out.println("Balanced ang buhay mo today: 50% debugging, 50% staring sa screen wondering bakit ayaw gumana.");
            } else {
                System.out.println("Invalid Input!");
            }
        }
        else if (month.equalsIgnoreCase("October")) {
            if (day >= 1 && day <= 23) { // Libra
                System.out.println("Ang horoscope mo Libra ay...");
                System.out.println("Balanced ang buhay mo today: 50% debugging, 50% staring sa screen wondering bakit ayaw gumana.");
            } else if (day >= 24 && day <= 31) { // Scorpius
                System.out.println("Ang horoscope mo Scorpius ay...");
                System.out.println("May matutuklasan kang bagong kaibigan sa coding: NullPointerException.");
            } else {
                System.out.println("Invalid Input!");
            }
        }
        else if (month.equalsIgnoreCase("November")) {
            if (day >= 1 && day <= 21) { // Scorpius
                System.out.println("Ang horoscope mo Scorpius ay...");
                System.out.println("May matutuklasan kang bagong kaibigan sa coding: NullPointerException.");
            } else if (day >= 22 && day <= 30) { // Sagittarius
                System.out.println("Ang horoscope mo Sagittarius ay...");
                System.out.println("Mabilis ka mag-type ng code today… pero mas mabilis ang paglabas ng errors.");
            } else {
                System.out.println("Invalid Input!");
            }
        }
        else if (month.equalsIgnoreCase("December")) {
            if (day >= 1 && day <= 21) { // Sagittarius
                System.out.println("Ang horoscope mo Sagittarius ay...");
                System.out.println("Mabilis ka mag-type ng code today… pero mas mabilis ang paglabas ng errors.");
            } else if (day >= 22 && day <= 31) { // Capricornus
                System.out.println("Ang horoscope mo Capricornus ay...");
                System.out.println("Makaka-commit ka sa GitHub… pero nakalimutan mong i-test ang program. Good luck sa pull request.");
            } else {
                System.out.println("Invalid Input!");
            }
        }
        else if (month.equalsIgnoreCase("January")) {
            if (day >= 1 && day <= 19) { // Capricornus
                System.out.println("Ang horoscope mo Capricornus ay...");
                System.out.println("Makaka-commit ka sa GitHub… pero nakalimutan mong i-test ang program. Good luck sa pull request.");
            } else if (day >= 20 && day <= 31) { // Aquarius
                System.out.println("Ang horoscope mo Aquarius ay...");
                System.out.println("Magkakaroon ka ng bright idea today… pagkatapos mong uminom ng 3 kape habang nagco-code.");
            } else {
                System.out.println("Invalid Input!");
            }
        }
        else if (month.equalsIgnoreCase("February")) {
            if (day >= 1 && day <= 18) { // Aquarius
                System.out.println("Ang horoscope mo Aquarius ay...");
                System.out.println("Magkakaroon ka ng bright idea today… pagkatapos mong uminom ng 3 kape habang nagco-code.");
            } else if (day >= 19 && day <= 29) { // Pisces
                System.out.println("Ang horoscope mo Pisces ay...");
                System.out.println("Magiging smooth ang coding mo today… hanggang sa ma-delete mo ang buong file by accident.");
            } else {
                System.out.println("Invalid Input!");
            }
        }
        else {
            System.out.println("Invalid Input!");
        }

        input.close();
    }
}
