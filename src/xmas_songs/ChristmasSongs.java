package xmas_songs;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ChristmasSongs {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		
		System.out.println("Select a Christmas song:");
		System.out.println(" ");
		System.out.println("1. Santa Claus Is Coming to Town");
		System.out.println("2. Rudolph, The Red Nosed Reindeer");
		System.out.println("3. Frosty the Snowman");	
		System.out.println("4. Silent Night");
		System.out.println("5. Do You Hear What I Hear");
		System.out.println("6. Deck the Halls");
		System.out.println("7. Joy to the World");
		System.out.println("8. The 12 Days of Christmas");
		System.out.println("9. Parade of the Wooden Soldiers");
		System.out.println("10. All I Want For Christmas Is You");
		System.out.println("11. O Christmas Tree");
		System.out.println("12. Away in a Manger");
		System.out.println("13. O Come All Ye Faithful");
		System.out.println("14. Jingle Bells");
		System.out.println("15. Underneath the Tree");
		System.out.println("16. Sleigh Ride");
		System.out.println("17. O Holy Night");
		System.out.println("18. Little Drummer Boy");
		System.out.println("19. We Wish You a Merry Christmas");
		System.out.println("20. Have Yourself a Merry Little Christmas");
		
		Scanner scanner = new Scanner(System.in);
		int selection = scanner.nextInt();
		String filename = null;
		
		while(selection < 1 || selection > 20)
		{
			System.out.println("Invalid entry.  Try again");
			selection = scanner.nextInt();
		}
		
		if(selection == 1)
			filename = "src/xmas_songs/lyrics/SantaClausIsComingToTown.txt";	
		
		else if(selection == 2)
			filename = "src/xmas_songs/lyrics/Rudolph.txt";
		
		else if(selection == 3)
			filename = "src/xmas_songs/lyrics/Frosty.txt";
		
		else if(selection == 4)
			filename = "src/xmas_songs/lyrics/SilentNight.txt";
		
		else if(selection == 5)
			filename = "src/xmas_songs/lyrics/DoYouHearWhatIHear.txt";
		
		else if(selection == 6)
			filename = "src/xmas_songs/lyrics/DeckTheHalls.txt";
		
		else if(selection == 7)
			filename = "src/xmas_songs/lyrics/JoyToTheWorld.txt"; 
	
		else if(selection == 8)
			filename = "src/xmas_songs/lyrics/12DaysOfXmas.txt";
		
		else if(selection == 9)
			filename = "src/xmas_songs/lyrics/ParadeOfTheWoodenSoldiers.txt";
		
		else if(selection == 10)
			filename = "src/xmas_songs/lyrics/AllIWantForXmas.txt";
			
		else if(selection == 11)
			filename = "src/xmas_songs/lyrics/OChristmasTree.txt";	
		
		else if(selection == 12)
			filename = "src/xmas_songs/lyrics/AwayInAManger.txt";
		
		else if(selection == 13)
			filename = "src/xmas_songs/lyrics/OComeAllYeFaithful.txt";
		
		else if(selection == 14)
			filename = "src/xmas_songs/lyrics/JingleBells.txt";
		
		else if(selection == 15)
			filename = "src/xmas_songs/lyrics/UnderneathTheTree.txt"; 
		
		else if(selection == 16)
			filename = "src/xmas_songs/lyrics/SleighRide.txt";
		
		else if(selection == 17)
			filename = "src/xmas_songs/lyrics/OHolyNight.txt"; 
	
		else if(selection == 18)
			filename = "src/xmas_songs/lyrics/LittleDrummerBoy.txt"; 
		
		else if(selection == 19)
			filename = "src/xmas_songs/lyrics/WeWishYouAMerryChristmas.txt";
		
		else
			filename = "src/xmas_songs/lyrics/HaveYourselfAMerryLittleXmas.txt"; 
		
		File file = new File(filename);
		Scanner inputFile = new Scanner(file);
		
		while(inputFile.hasNext())
		{
			String line = inputFile.nextLine();
			System.out.println(line);
		}
		

	}

}