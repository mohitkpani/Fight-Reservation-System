import java.util.Scanner;

public class Flight {
	Scanner sc = new Scanner(System.in);
	String seat1 = null;
	String seat2 = null;
	String seat3 = null;
	String seat4 = null;
	String seat5 = null;
	int choice;
	
	void menu() {
		while(true) {
			System.out.println("\n-----------FLIGHT RESERVATION SYSTEM---------------");
			System.out.println("1. VIEW SEAT");
			System.out.println("2. BOOK SEAT");
			System.out.println("3. CANCEL BOOKING");
			System.out.println("4. EXIT");
			System.out.println("ENTER YOUR CHOICE.");
			choice = sc.nextInt();
			
			if(choice == 1) {
				viewSeat();
			} else if(choice == 2) {
				bookSeat();
			} else if(choice == 3) {
				cancelBooking();
			} else if(choice == 4) {
				System.out.println("Thank you for using our service.");
			} else {
				System.out.println("Invalid choice. Please try again!");
			}
		}
	}
	
	void viewSeat() {
		System.out.println("\n---------SEAT STATUS-------------");
		System.out.println("Seat 1 : " + (seat1 == null ? "Available" : "Booked by ") + seat1);
		System.out.println("Seat 2 : " + (seat2 == null ? "Available" : "Booked by ") + seat2);
		System.out.println("Seat 3 : " + (seat3 == null ? "Available" : "Booked by ") + seat3);
		System.out.println("Seat 4 : " + (seat4 == null ? "Available" : "Booked by ") + seat4);
		System.out.println("Seat 5 : " + (seat5 == null ? "Available" : "Booked by ") + seat5);
	}
	
	void bookSeat() {
		System.out.println("Enter the seat you want to book: ");
		int seatNumber = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter your name: ");
		String passengerName = sc.nextLine();
		
		if(seatNumber == 1) {
			if(seat1 == null) {
				seat1 = passengerName;
				System.out.println("Seat 1 is booked by " + passengerName);
			} else {
				System.out.println("Seat 1 is already booked by " + seat1);
			}
		} else if(seatNumber == 2) {
			if(seat2 == null) {
				seat2 = passengerName;
				System.out.println("Seat 2 is booked by " + passengerName);
			} else {
				System.out.println("Seat 2 is already booked by " + seat2);
			}
		} else if(seatNumber == 3) {
			if(seat3 == null) {
				seat3 = passengerName;
				System.out.println("Seat 3 is booked by " + passengerName);
			} else {
				System.out.println("Seat 3 is already booked by " + seat3);
			}
		} else if(seatNumber == 4) {
			if(seat4 == null) {
				seat4 = passengerName;
				System.out.println("Seat 4 is booked by " + passengerName);
			} else {
				System.out.println("Seat 4 is already booked by " + seat4);
			}
		} else if(seatNumber == 5) {
			if(seat5 == null) {
				seat5 = passengerName;
				System.out.println("Seat 5 is booked by " + passengerName);
			} else {
				System.out.println("Seat 5 is already booked by " + seat5);
			}
		} else {
			System.out.println("Invalid seat number! Please choose between 1 - 5.");
		}
	}
	
	void cancelBooking() {
		System.out.println("Enter the seat number you want to cancel");
		int seatCancel = sc.nextInt();
		
		if(seatCancel == 1) {
			if(seat1 != null) {
				System.out.println("Seat 1 has been cancelled for " + seat1);
				seat1 = null;
			} else {
				System.out.println("Seat 1 is already empty.");
			}
		} else if(seatCancel == 2) {
			if(seat2 != null) {
				System.out.println("Seat 2 has been cancelled for " + seat2);
				seat2 = null;
			} else {
				System.out.println("Seat 2 is already empty.");
			}
		} else if(seatCancel == 3) {
			if(seat3 != null) {
				System.out.println("Seat 3 has been cancelled for " + seat3);
				seat3 = null;
			} else {
				System.out.println("Seat 3 is already empty.");
			}
		} else if(seatCancel == 4) {
			if(seat4 != null) {
				System.out.println("Seat 4 has been cancelled for " + seat4);
				seat4 = null;
			} else {
				System.out.println("Seat 4 is already empty.");
			}
		} else if(seatCancel == 5) {
			if(seat5 != null) {
				System.out.println("Seat 5 has been cancelled for " + seat5);
				seat5 = null;
			} else {
				System.out.println("Seat 5 is already empty.");
			}
		} else {
			System.out.println("Invalid seat number! Choose a number between 1 - 5.");
		}
	}
}

