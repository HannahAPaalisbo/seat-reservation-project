import java.util.Scanner;

public class SeatReservation {
    
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        
		int seatNumy;
		int seatNumx;
		String seatNumSubY;
		
        final int ROW = 11, COL = 4;
        
            System.out.println("Bus Seat Reservation:");
            System.out.println("\tCol 1\tCol 2\tCol 3\tCol 4");
            String[][] seat = new String [ROW][COL];
            for (int row = 1; row < seat.length; row++) {
                System.out.print("Row " + (row) + "\t  ");
                    for (int i = 0; i < seat[row].length; i++){
                        seat[i][i] = "*";
                        System.out.print(seat[i][i]+ "\t  ");
                        
                    }
                System.out.println();
            }
        
            while (true){
                
             System.out.print("Enter row and column number to reserve  separated by space (Enter a negative number to exit): ");
             seatNumx = in.nextInt();
             
             if (seatNumx < 0){
               System.out.println("Program exit!");
               System.exit(1);
             }
			 
             seatNumSubY = in.next();
             seatNumy = Integer.parseInt(seatNumSubY) - 1;
             
             if ((seatNumx >= 1 && seatNumy >= 1) || (seatNumx <= 10 && seatNumy <= 4)){
                
                System.out.println("\nBus Seat Reservation:");
                System.out.println("\tCol 1\tCol 2\tCol 3\tCol 4");
                
                
                for (int row = 1; row < seat.length; row++){
                    System.out.print("Row " + (row) + "\t  ");
                    for (int col = 0; col < seat[seatNumx].length; col++){
			if(seat[row][col] == "X"){
                            seat[row][col] = "X";
			}	
			else{
			seat[row][col] = "*";
                        }
						
                        if (seat[seatNumx][seatNumy] == "*"){
                            seat[seatNumx][seatNumy] = "X";
			}
                        System.out.print(seat[row][col] + "\t  ");
                    }
                System.out.println();
                }
                
                }
            }
             
    }
        
}