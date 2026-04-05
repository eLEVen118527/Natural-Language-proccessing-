import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class MyNLP {

private ArrayList<String> firstNames;   // The list of first names 
private ArrayList<String> lastNames;   // The list of last names 
private ArrayList <String> detectedNames; // the names detected 
  // TODO: Create 1-2 meaningful ArrayLists 

// TODO: assigned initial values for your instance variables
public MyNLP() {
firstNames = FileReader.toStringList("first-names.txt");
lastNames = FileReader.toStringList("last-names.txt");
detectedNames = new ArrayList<String>(); 
}
  /**
   * Scans given sentence for first and last names 
   * when a match is found, it gets added to the detected names list 
   * The parameter sentence is used to analyze for names
   */
private void detectNames(String sentence) {
    detectedNames.clear();
String[] words = sentence.split(" ");
for (int i = 0; i < words.length - 1; i++) {
  String first = words[i];
  String last = words[i + 1];
  // if first and last name are found, it will be printed in the console
if (firstNames.contains(first) && lastNames.contains(last)) {
  detectedNames.add(first + " " + last);
}
}
}
  /**
   * Starts the app and gets user input
   */
  public void prompt() {
    Scanner input = new Scanner(System.in);
    // first sentence for user input 
    System. out.println("Enter a sentence for a potential name!");
    String sentence = input.nextLine(); // collect userInput
    detectNames(sentence);
  }


  /**
   * Prints the summary of my NLP project
   */
  public void printSummary() {
    if(detectedNames.size() == 0) {
   System.out.println("there was no potential name found.");
    } else {
       System.out.println("Detected names: ");
      for(String name : detectedNames) {
         System.out.println(name);
      }
    }
  }

}