import java.io.*;
import java.util.Scanner;

public class FileHandling{
	public static void main(String[] args) throws IOException{
		//Creating
		try{
			File obj = new File("MyFile.txt");
			if(obj.createNewFile())
				System.out.printf("File created successful: %s", obj.getName());
			else
				System.out.println("File Already exists");
		} catch(IOException e){
			e.printStackTrace();
		} 
		
		//Writing 
		try(FileWriter fw = new FileWriter("MyFile.txt")){
			fw.write("This should be written in the file");
			System.out.println("File updated successful");
		} catch (IOException e) {
			e.printStackTrace();
		} 
		
		//Reading using filereader
		try(
			FileReader fr = new FileReader("MyFile.txt");){
			char[] content = new char[50]; //for first 50 characters
			int ch = fr.read(content);
			for(char i : content)
				System.out.print(i);
			System.out.println();
		} catch (FileNotFoundException e){
			e.printStackTrace();
		}
		
		//Reading with the help of Scanner
		try{
			File obj = new File("MyFile.txt");
			Scanner sc = new Scanner(obj);
			while(sc.hasNextLine()){
				String data = sc.nextLine();
				System.out.println(data);
			}
			sc.close();
		} catch (Exception e){
			e.printStackTrace();
		}
		
		
		//Deleting a File
		File obj = new File("MyFile.txt");
		if(obj.delete()){
			System.out.println("File deleted successfully");
		} else {
			System.out.println("File not deleted, Something went wrong!!!");
		}			
		
	}
}