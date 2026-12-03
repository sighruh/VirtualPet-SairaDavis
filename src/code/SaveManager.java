package code;

import java.util.*;
import java.io.*;

public class SaveManager {
	private static final String FILE_NAME = "pet_save.data";
	
	public static void saveGame(Data data) {
		try (FileOutputStream fileout = newFileOuputStream(FILE_NAME);
				ObjectOutputStream out = new ObjectOutputStream(new FileOout.writeObject(data);
				System.out.println("Gamed Saved");
				} catch(IOException e) {
					System.out.println("ERROR: Game not saved" + e.getMessage());
	}
}
