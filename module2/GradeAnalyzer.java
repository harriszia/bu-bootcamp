import java.io.*; 
import java.util.ArrayList;
 
public class GradeAnalyzer {
 
    public static void main(String[] args) {
        // Step 1: read scores from file
        String filename = "scores.txt";
        ArrayList<Integer> gradeScoreList = readScores(filename);
        
        // Step 2: calculate statistics
        double averageGrade = calculateAverage(gradeScoreList);

        int countA = 0, countB = 0, countC = 0, countD = 0, countF = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;
        for(int i = 0; i < gradeScoreList.size(); i++){
            
            //Find Highest and Lowest scores
            if(gradeScoreList.get(i) > highest){
                highest = gradeScoreList.get(i);
            }
             if(gradeScoreList.get(i) < lowest){
                lowest = gradeScoreList.get(i);
            }

            //Count Grade Bands
            if(gradeScoreList.get(i) >= 90){
                countA++;
            }else if(gradeScoreList.get(i) >= 80 && gradeScoreList.get(i) <= 89){
                countB++;
            }else if(gradeScoreList.get(i) >= 70 && gradeScoreList.get(i) <= 79){
                countC++;
            }else if(gradeScoreList.get(i) >= 60 && gradeScoreList.get(i) <= 69){
                countD++;
            }else if(gradeScoreList.get(i) < 60){
                countF++;
            }

        }

        //System.out.println("Highest grade is: " + highest + "\nLowest Grade is : "  +lowest);
        //System.out.println("Grade bands are A:" + countA + " B:" + countB + " C:" + countC + " D:" + countD + " F:" + countF);

        // Step 3: write and print report
        writeReport(gradeScoreList, averageGrade, highest, lowest, "report.txt", countA, countB, countC, countD, countF);
    } 
 

    // Returns a list of valid scores read from the file
    public static ArrayList<Integer> readScores(String filename) {
        ArrayList<Integer> gradeList = new ArrayList<>(); //syntax lookup https://www.geeksforgeeks.org/java/arraylist-in-java/

        try(BufferedReader reader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line = reader.readLine()) != null){
                try {
                    if(line.isEmpty()){System.out.println("Skipping blank value"); continue;} //blank line is skipped and while loop iterates immediately
                    int n = Integer.parseInt(line.trim()); 
                    //System.out.println("Number: " + n);
                    if(n > 100){System.out.println("Skipping invalid grade value: " + n); continue;} //Any integer above 100 will be skipped
                    gradeList.add(n);

                } catch (NumberFormatException e) {
                    System.out.println("Skipping invalid value: " + line);
                }
            }

        }catch (IOException e){
            System.out.println("Could not read file: " + e.getMessage());
        }
        return gradeList;
    }
 
    // Returns the average of a list of scores, or 0.0 if the list is empty
    public static double calculateAverage(ArrayList<Integer> scores) {
        double averageGrade;
        double sumGrades = 0.0;

        if(scores.isEmpty()){
            return 0.0;
        }
        for(int i = 0; i < scores.size(); i++){
            sumGrades += scores.get(i);
        }
        averageGrade = sumGrades/scores.size();
        return averageGrade;
    } 
     
    // Writes and prints the report
    public static void writeReport(ArrayList<Integer> scores,
                                   double avg, int high, int low,
                                   String outputFile, 
                                   int countA, int countB, int countC, int countD, int countF) {
        
        if(scores.size() == 0){
            System.out.println("Report failed to generate because scores.txt file is empty or has all invalid entries.");
        } else {
            try(BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            
                writer.write(String.format("=== Grade Analysis Report ==="));
                writer.newLine();
                writer.write(String.format("Total scores processed:  %d%n", scores.size()));
                writer.newLine();
                writer.write(String.format("%-14s %3.2f%n", "Average score:", avg));
                writer.write(String.format("%-14s %3d%n", "Highest score:", high));
                writer.write(String.format("%-14s %3d%n", "Lowest score:", low));
                writer.newLine();
                writer.write(String.format("Grade distribution:%n"));
                writer.write(String.format(" %-15s %d%n", "A (90-100):", countA));
                writer.write(String.format(" %-15s %d%n", "B (80-89):", countB));
                writer.write(String.format(" %-15s %d%n", "C (70-79):", countC));
                writer.write(String.format(" %-15s %d%n", "D (60-69):", countD));
                writer.write(String.format(" %-15s %d%n", "F (below 60):", countF));
                System.out.print("report.txt generated.");

            } catch (IOException e){
                System.out.println("Could not write file: " + e.getMessage());
            }
        }
    }

} 

