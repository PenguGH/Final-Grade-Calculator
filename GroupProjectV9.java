//good FINAL VERSION OF GROUP PROJECT
//group project
//Group Members: Carter Phung, Shawn Arlantico, Tyler Nguyen-Uyemori
import java.io.*;
import java.util.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
public class GroupProjectV9 {

//Any -1 value in the program/text files is used to denote that it is empty and does not have a score.

//Useful for when a text file does not exist. Must add this whenever text file does not exist to have it print out text file does not exist.

// // Open file
// File fileName = new File(file + ".txt");

// // Ensure that file exist
// if(!fileName.exists()){
//     System.out.println("The file " + file + ".txt does not exist.");
//     System.exit(0);
// }


//1 ImportFile (Carter Phung)
	private static void ImportFile(String FileName) throws IOException {
       // Create Scanner Object
       Scanner input = new Scanner(System.in);

       // Prompt user for file name
       //Ex: ImportFile1
       System.out.println("Enter the file name without .txt: ");
       String fileName = input.nextLine();
   
       // Open file
       File file = new File(fileName + ".txt");
   
       // Ensure that file exist
       if(!file.exists()){
           System.out.println("The file " + fileName + ".txt does not exist.");
           System.exit(0);
       }
   
       // Instantiate Scanner with file
       Scanner inputFile = new Scanner(file);
   
       // Store line
       String line;
   
       // Counter
       int counter = 0;
       
   
   
       //inputFile.close();
       //input.close();
   
       //below is how to output the contents of the text file
       File[] files = {new File(fileName + ".txt")};
       // Fetching all the files
       for (File file2 : files) {
           if(file.isFile()) {
               BufferedReader inputStream = null;
               String line2;
               try {
                   inputStream = new BufferedReader(new FileReader(file));
                   while ((line = inputStream.readLine()) != null) {
                       System.out.println(line);
                   }
               }catch(IOException e) {
                   System.out.println(e);
               }
               finally {
                   if (inputStream != null) {
                       inputStream.close();
                   }
               }
           }
       }
       }



//2 Add Score (Shawn Arlantico) 
private static void AddScore(String filePath, String oldString, String newString) throws IOException
{
    File fileMod = new File(filePath);
     
    String oldContent = "";
     
    BufferedReader reader = null;
     
    FileWriter writer = null;
     
    try
    {
        reader = new BufferedReader(new FileReader(fileMod));
         
        //Reading all the lines of input text file into oldContent
         
        String line = reader.readLine();
         
        while (line != null) 
        {
            oldContent = oldContent + line + System.lineSeparator();
             
            line = reader.readLine();
        }
         
        //Replacing oldString with newString in the oldContent
         
        String newContent = oldContent.replaceAll(oldString, newString);
         
        //Rewriting the input text file with newContent
         
        writer = new FileWriter(fileMod);
         
        writer.write(newContent);
    }
    catch (IOException e)
    {
        e.printStackTrace();
    }
    finally
    {
        try
        {
            //Closing the resources
             
            reader.close();
             
            writer.close();
        } 
        catch (IOException e) 
        {
            e.printStackTrace();
        }
    }
     
    System.out.println("done");

}



//3 Add student and their respective scores (Carter Phung)
    private static void AddStudent() throws IOException 
    {
    Scanner scnr = new Scanner(System.in);
    System.out.println("Please enter the name of the file you want to add a student and their scores to. Ex: ImportFile1");
    String file = scnr.next();
 
        
    System.out.println();
        // Open the file in append mode.
        //choose a text file manually by putting it in the next line
        FileWriter fw = new FileWriter(file + ".txt",true); //this creates a new text file
        PrintWriter out = new PrintWriter(fw);

        // Append the name and respective scores that you want to the file
        Scanner scnr2 = new Scanner(System.in);
        System.out.println("Note: Please keep the format and line spacing of Names and Scores the same as in the original text file to have the data align nicely.");
        System.out.println("Please type the name and scores of the student you want to be added to the existing text file:");
        String NameAndScoresToBeAdded = scnr2.nextLine();
        out.println(NameAndScoresToBeAdded);
        System.out.println();
        System.out.println("The name and scores have been added to the existing text file. Please open the text file again to see the new changes!");

        // Close the file.
        out.close();
    }



//4 Delete student and their respective scores (Carter Phung)
private static void DeleteStudent() throws IOException 
{
    Scanner scnr = new Scanner(System.in);
    System.out.println("Please enter the name of the file you want to add a student and their scores to. Ex: ImportFile1");
        String file = scnr.next();
    
        System.out.println();

        
   
  // Open file
  File fileName = new File(file + ".txt");

       // Ensure that file exist
       if(!fileName.exists()){
           System.out.println("The file " + file + ".txt does not exist.");
           System.exit(0);
       }

        Scanner input = new Scanner(System.in);
        File input_file = new File("path to the .txt file");
        File temp_file = new File("path to the .txt file");
        BufferedReader my_reader = new BufferedReader(new FileReader(file + ".txt")); //This is the read file (original file/input)
        BufferedWriter my_writer = new BufferedWriter(new FileWriter("OutputFile5.txt")); //This is the write file (new file/output)
        System.out.println("Note: Please keep the format and line spacing of Names and Scores the same as in the original text file to have the data align nicely.");
        System.out.println("And to delete all data from the specified user. You must type the exact line of Nmaes and scores that you want to delete for it to be deleted.");
        System.out.println("Please type the name and scores of the student you want to be deleted from the existing text file:");

        String lineToRemove = input.nextLine();

        Scanner lineToRemoveSearch = new Scanner(new File(file + ".txt"));
        boolean lineToRemoveFound = false;
        //Iterate through file
        while (lineToRemoveSearch.hasNext()) {
            String line = lineToRemoveSearch.nextLine();
            //Check to see if each line contains the specified name
            if (line.contains(lineToRemove)) {
                lineToRemoveFound = true;
                System.out.println();
                System.out.println("The name and scores have been deleted from the existing text file. Please open the specified WriteFile/OutputFile called OutputFile5.txt");
                System.out.println("to see the new changes!");
                String current_line;
                while((current_line = my_reader.readLine()) != null) {
                String trimmedLine = current_line.trim();
                    if(trimmedLine.equals(lineToRemove)) continue;
                    my_writer.write(current_line + System.getProperty("line.separator"));
                }
            my_writer.close();
            my_reader.close();
            boolean is_success = temp_file.renameTo(input_file);
            } 
        }  
        //Determines if the name entered was found
        if (!lineToRemoveFound){
            String current_line;
                while((current_line = my_reader.readLine()) != null) {
                String trimmedLine = current_line.trim();
                    if(trimmedLine.equals(lineToRemove)) continue;
                    my_writer.write(current_line + System.getProperty("line.separator"));
                }
            my_writer.close();
            my_reader.close();
            boolean is_success = temp_file.renameTo(input_file);
            System.out.println();
            System.out.println("No such student exists.");
            System.out.println("The name and scores were not deleted from the existing text file. As this student and their scores do not exist.");
            System.out.println("Please open the specified WriteFile/OutputFile called OutputFile5.txt to see that no changes were made!");
        }
        //scnr.close();
        input.close();
        lineToRemoveSearch.close();
    
    }



// 5 Change Name (Shawn Arlantico)
private static void ChangeName(String filePath, String oldString, String newString) throws IOException
{
    File fileMod = new File(filePath);
     
    String oldContent = "";
     
    BufferedReader reader = null;
     
    FileWriter writer = null;
     
    try
    {
        reader = new BufferedReader(new FileReader(fileMod));
         
        //Reading all the lines of input text file into oldContent
         
        String line = reader.readLine();
         
        while (line != null) 
        {
            oldContent = oldContent + line + System.lineSeparator();
             
            line = reader.readLine();
        }
         
        //Replacing oldString with newString in the oldContent
         
        String newContent = oldContent.replaceAll(oldString, newString);
         
        //Rewriting the input text file with newContent
         
        writer = new FileWriter(fileMod);
         
        writer.write(newContent);
    }
    catch (IOException e)
    {
        e.printStackTrace();
    }
    finally
    {
        try
        {
            //Closing the resources
             
            reader.close();
             
            writer.close();
        } 
        catch (IOException e) 
        {
            e.printStackTrace();
        }
    }
     
    System.out.println("done");

}



// 6 Change Score (Shawn Arlantico)
private static void ChangeScore(String filePath, String oldString, String newString) throws IOException
{
    File fileMod = new File(filePath);
     
    String oldContent = "";
     
    BufferedReader reader = null;
     
    FileWriter writer = null;
     
    try
    {
        reader = new BufferedReader(new FileReader(fileMod));
         
        //Reading all the lines of input text file into oldContent
         
        String line = reader.readLine();
         
        while (line != null) 
        {
            oldContent = oldContent + line + System.lineSeparator();
             
            line = reader.readLine();
        }
         
        //Replacing oldString with newString in the oldContent
         
        String newContent = oldContent.replaceAll(oldString, newString);
         
        //Rewriting the input text file with newContent
         
        writer = new FileWriter(fileMod);
         
        writer.write(newContent);
    }
    catch (IOException e)
    {
        e.printStackTrace();
    }
    finally
    {
        try
        {
            //Closing the resources
             
            reader.close();
             
            writer.close();
        } 
        catch (IOException e) 
        {
            e.printStackTrace();
        }
    }
     
    System.out.println("done");

}



// 7 Get Final Score (Tyler Nguyen-Uyemori)
static double[] finalGrades;
private static void GetFinalScore() throws IOException
{
    Scanner importer = new Scanner(System.in);
    System.out.println("Please enter the File name with .txt: ");
    String file = importer.next();
    Scanner scanner = null;
    Scanner inScanner=null;
    try {
        scanner = new Scanner(new File(file));
        inScanner = new Scanner(System.in);
    } catch (FileNotFoundException e) {
        System.out.println("Error: File not found");
        System.exit(1);
    }
    Path path = Paths.get(file);
    // Create a variable to store the number of students
    int numStudents = (int)Files.lines(path).count();
    String[] grades =new String[5];
    double[] finalGrades = new double[numStudents-1];
    int k=0;
    String line = scanner.nextLine();
    // Read the input file line by line
    while (scanner.hasNextLine()) {
        // Read the next line from the input file
        line = scanner.nextLine();
      
        // Split the line into tokens using whitespace as the delimiter
        grades = line.split("\\s+");
      
        System.out.println(Arrays.toString(grades));
      
        for(int i=1;i<5;i++){
          if(Double.parseDouble(grades[i])==-1){
            switch(i){
              case(1):
                System.out.println("Quiz grade for "+grades[0]+" is missing, please enter their grade:");
                break;
              case(2):
                System.out.println("Midterm grade for "+grades[0]+" is missing, please enter their grade:");
                break;
              case(3):
                System.out.println("Homework grade for "+grades[0]+" is missing, please enter their grade:");
                break;
              case(4):
                System.out.println("Final grade for "+grades[0]+" is missing, please enter their grade:");
                break;
            }
            // Loop until a valid score is entered
            while (true) {
              try {
                grades[i] = inScanner.nextLine();
                double score = Double.parseDouble(grades[i]);
                if (score < 0 || score > 100) {
                  System.out.println("Error: Please enter a valid score between 0 and 100");
                } else {
                  break;
                }
              } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid score (a number between 0 and 100)");
              }
            }
          }
        }
        finalGrades[k] = 0.2 * Double.parseDouble(grades[1]) + 0.3 * Double.parseDouble(grades[2]) + 0.2 * Double.parseDouble(grades[3]) + 0.3 * Double.parseDouble(grades[4]);
        k++;
      }
    System.out.println("Final grades are "+ Arrays.toString(finalGrades));
    System.out.println("Grades have been sent to FinalGradesOutput.txt.");
    BufferedWriter writer = null;
      // create a new file writer and specify the file to write to
      writer = new BufferedWriter(new FileWriter("FinalGradesOutput.txt"));

      // create a new print writer that uses the buffered writer as its output
      PrintWriter printWriter = new PrintWriter(writer);

      // write the result of calling the toString method on the array to the file
      double temp;
      for (int i = 0;i < finalGrades.length; i++){
        temp = finalGrades[i];
        String write = Double.toString(temp);
        printWriter.write(write + " ");
      }
      printWriter.close();
      importer.close();
}



// 8 Curve Grade (Tyler Nguyen-Uyemori) Curve grades can only be called after getfinalscore has been run once because it is dependent on the output file created by it
private static void CurveGrade() throws IOException
{
    String data="";
    String[] temp;
    
    try {
      File myObj = new File("FinalGradesOutput.txt");
      Scanner scanner = new Scanner(myObj);
        data = scanner.nextLine();
      
      scanner.close();
    } catch (FileNotFoundException e) {
      System.out.println("An error occurred.");
      e.printStackTrace();
    }
    temp = data.split("\\s+");
    Double[] finalGradesLocal=new Double[temp.length];
    for(int i=0;i<temp.length;i++){

        finalGradesLocal[i]=Double.parseDouble(temp[i]);
    }
    System.out.println(Arrays.toString(finalGradesLocal));

    String[] letterGrade=new String[finalGradesLocal.length];
    for(int i = 0;i<finalGradesLocal.length;i++){
        if(finalGradesLocal[i] >= 90){
            letterGrade[i]="A";
        } else if (finalGradesLocal[i] >= 80){
            letterGrade[i] = "B";
        } else if (finalGradesLocal[i] >= 70){
            letterGrade[i] = "C";
        } else if (finalGradesLocal[i] >= 60){
            letterGrade[i] = "D";
        } else {
            letterGrade[i] = "F";
        }
    }
    System.out.println(Arrays.toString(letterGrade));
}



// 9 Check Student (Tyler Nguyen-Uyemori)
private static void CheckStudent() throws IOException
{
    Scanner importer = new Scanner(System.in);
    System.out.println("Please enter the File name with .txt: ");
    String file = importer.next();
    Scanner input = new Scanner(System.in);
    System.out.println("Please enter the student's name: ");
    String name = input.next();
    System.out.println("Here is their information: ");
    Scanner nameSearch = new Scanner(new File(file));
    boolean nameFound = false;
    //Iterate through file
    while (nameSearch.hasNext()) {
        String line = nameSearch.nextLine();
        //Check to see if each line contains the specified name
        if (line.contains(name)) {
            nameFound = true;
            System.out.println(line);
        } 
    }  
    //Determines if the name entered was found
    if (!nameFound){
        System.out.println("No such student exists.");
    }
    importer.close();
    input.close();
    nameSearch.close();
}



//10 New Feature Sorts File Alphabetically (Carter Phung)
private static void SortAlphabetically() throws IOException 
{
    Scanner scnr = new Scanner(System.in);
    System.out.println("Please enter the name of the file you want to sort alphabetically. Ex: ImportFile1");
    String file = scnr.next();
    String inputFile = file + ".txt";
    

  // Open file
  File fileName = new File(file + ".txt");

       // Ensure that file exist
       if(!fileName.exists()){
           System.out.println("The file " + file + ".txt does not exist.");
           System.exit(0);
       }
    
    //String inputFile = "ImportFile1.txt";
    String outputFile = "OutputFile1.txt";

    FileReader fileReader = new FileReader(inputFile);
    BufferedReader bufferedReader = new BufferedReader(fileReader);
    String inputLine;
    List<String> lineList = new ArrayList<String>();
    // while ((inputLine = bufferedReader.readLine()) != null) {
    //     lineList.add(inputLine);
    // }
     while ((inputLine = bufferedReader.readLine()) != null) {
        if (!inputLine.startsWith("Name")) //the outcome will not have the line with Name, points for quiz/hw/midterm/final because this splits if it Starts with Name. All files have Name in First line along with points for hw/quiz/midterm/final
        lineList.add(inputLine);
    }
    fileReader.close();

    Collections.sort(lineList);

    FileWriter fileWriter = new FileWriter(outputFile);
    PrintWriter out = new PrintWriter(fileWriter);
    for (String outputLine : lineList) {
        out.println(outputLine);
    }
    out.flush();
    out.close();
    fileWriter.close();
}



//This is the main program and how to call all the methods
	public static void main(String[] args) throws IOException {
       
//The Menu below using a loop w/ if else statements to prompt user to select the specific methods they want to use was created by Carter Phung    
        int option;
        try (Scanner scnr = new Scanner(System.in)) {
            //Endless/Forever If else loop
            for ( ; ; )
            {   //If you enter a number that is not from the options given it will loop continuously.
                //It will only stop if you enter 11 or after a break;
                System.out.println("Below are options. Enter the number for the desired option");
                System.out.println("1 = ImportFile");
                System.out.println("2 = AddScore");
                System.out.println("3 = AddStudent");
                System.out.println("4 = DeleteStudent");
                System.out.println("5 = ChangeName");
                System.out.println("6 = ChangeScore");
                System.out.println("7 = GetFinalScore");
                System.out.println("8 = CurveGrade");
                System.out.println("9 = CheckStudent");
                System.out.println("10 = SortAlphabetically");
                System.out.println("11 to stop the loop");
                System.out.print("Enter option: ");
                option = scnr.nextInt();
                System.out.println("");
        
               
                    if (option == 0) {
                        break;
                    }
                    else if (option == 1) {
                        ImportFile(null);
                         //break; //break is what exits the loop but we do not need it in most of the other methods as we can continuously access all methods until we enter 11 to stop the loop
                        System.out.println();
                    }
                    else if (option == 2) {
                        AddScore("ImportFile1.txt","Larry			23			            -1","Larry			23			            90");
                        System.out.println("Please open the original text file you added the score to again to see the changes");
                        System.out.println();
                    }
                    else if (option == 3) {
                        AddStudent();
                        System.out.println();
                    }
                    else if (option == 4) {
                        DeleteStudent();
                        System.out.println();
                        break;
                    }
                    else if (option == 5) {
                        //You need to manually put the old name and the new name that is replacing it in the line below
                        ChangeName("ImportFile1.txt","Amelia","Ryan");
                        System.out.println("Please open the original text file you changed the name in again to see the changes");
                        System.out.println();
                    }
                    else if (option == 6) {
                        //You need to manually put the old score and the new score that is replacing it in the line below
                        ChangeScore("ImportFile1.txt","89","91");
                        System.out.println("Please open the original text file you changed the score in again to see the changes");
                        System.out.println();
                    }
                    else if (option == 7) {
                        GetFinalScore();
                        System.out.println("Please open the file FinalGradesOutput.txt to view the final scores");
                        System.out.println();
                        break;
                    }
                    else if (option == 8) {
                        System.out.println("The curved grades are shown below");
                        System.out.println("");
                        CurveGrade();
                        System.out.println();
                        break;
                    }
                    else if (option == 9) {
                        CheckStudent();
                        System.out.println();
                        break;
                    }
                    else if (option == 10) {
                        SortAlphabetically();
                        System.out.println("The file you entered has been sorted alphabetically. Please open the file OuputFile1.txt to view the changes");
                        System.out.println();
                    }
                    else if(option == 11)
                        {
                            System.exit(0);
                            break;
                        }
                }
            }
        
                
    
		 
	
	}
 

}
