import java.util.Locale;
import java.util.Scanner;

public class ProgramRun {
    public static void main() {
        Scanner input = new Scanner(System.in);
        FlightBooking obj = new FlightBooking();

        System.out.println("Introduceti numele pasagerului: ");
        String passengerName = input.next();
        obj.setPassengerName(passengerName);

        System.out.println("Alegeti destinatia: (Barcelona / Paris / Roma / Londra)");
        String destination = input.next();
        obj.setDestination(destination);


        System.out.println("Alegeti compania: (Wizzair / Ryanair / TurkishAirlines / HiSky)");
        String airline = input.next();
        obj.setAirline(airline);

        System.out.println("Aveti bagaj? (NU / DA)");
        String response = input.next().trim().toUpperCase(Locale.ROOT);
        if(response.equals("NU")) obj.setHasLuggage(false);
        else obj.setHasLuggage(true);

        System.out.println("Alegeti clasa: (Econ / Business)");
        String seatClass = input.next();
        obj.setSeatClass(seatClass);

        System.out.println(obj.getPassengerName() + "a ales destinatia " + obj.getDestination() +
                " cu compania " + obj.getAirline() + " in clasa " + obj.getSeatClass() + ", are bagaj: " + obj.getHasLuggage());
    }
}
