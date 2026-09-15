import model.entities.Reservation;
import model.exceptions.CheckOutAfterCheckInException;
import model.exceptions.FutureDatesException;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");

        System.out.print("Enter room number: ");
        int roomNumber = sc.nextInt();

        try {
            System.out.print("Enter check-in date (dd/MM/yyyy): ");
            Date checkIn = simpleDateFormat.parse(sc.next());
            System.out.print("Enter check-out date (dd/MM/yyyy): ");
            Date checkOut = simpleDateFormat.parse(sc.next());

            Reservation reservation = new Reservation(roomNumber, checkIn, checkOut);
            System.out.println("Reservation: " + reservation);
            System.out.println();
            System.out.println("Enter data to update the reservation: ");

            System.out.print("Enter check-in date (dd/MM/yyyy): ");
            checkIn = simpleDateFormat.parse(sc.next());
            System.out.print("Enter check-out date (dd/MM/yyyy): ");
            checkOut = simpleDateFormat.parse(sc.next());

            reservation.updateDates(checkIn, checkOut);
            System.out.println("Reservation: " + reservation);
        } catch (ParseException e) {
            System.out.println("Invalid date format. Please use dd/MM/yyyy.");
        } catch (FutureDatesException e) {
            System.out.println(e.getMessage());
        } catch (CheckOutAfterCheckInException e) {
            System.out.println(e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }

        sc.close();
    }
}