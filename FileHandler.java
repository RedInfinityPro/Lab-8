
import java.io.*;
import java.util.*;

public class FileHandler {

    String inputFile;
    String outputFile;
    Scanner input;
    PrintWriter output;

    public FileHandler(String inputFile, String outputFile) {
        this.inputFile = inputFile;
        this.outputFile = outputFile;
    }

    public void setInputFile(String inputFile) {
        this.inputFile = inputFile;
    }

    public void setOutputFile(String outputFile) {
        this.outputFile = outputFile;
    }

    public String getInputFile() {
        return this.inputFile;
    }

    public String getOutputFile() {
        return this.outputFile;
    }

    //TODO: Write a method that opens the file based on the attribute inputFile.
    //Throws an error if the file does not open.
    public void openInput() {
        try {
            input = new Scanner(new File(inputFile));
        } catch (FileNotFoundException e) {
            throw new RuntimeException("could not open input file: " + inputFile);
        }
    }

    //TODO: Write a method that reads a line from the input file. The input is a 
    //line of integers seperated by commas. Read the line of integers from the file
    //and return an array of ints to the user. Throw an exception if their are no more
    //lines to read in the file or if the file is not open.
    public ArrayList<Long> readInput() {
        ArrayList<Long> results = new ArrayList<>();
        if (input == null) {
            throw new IllegalStateException("Input file is not open.");
        }
        if (!input.hasNextLine()) {
            throw new NoSuchElementException("No more lines to read from input file.");
        }
        String line = input.nextLine().trim();
        if (line.isEmpty()) {
            return new ArrayList<>();
        }
        String[] parts = line.split(",");
        for (String part : parts) {
            results.add(Long.parseLong(part.trim()));
        }
        return results;
    }

    public void closeInput() {
        this.input.close();
    }

    //TODO: Write a method that will open the output file based on the outputFile 
    //string attribute and assign it to the PrintWriter attribute output. Throw 
    //an exception if the file could not be open/
    public void openOutput() {
        try {
            output = new PrintWriter(outputFile);
        } catch (FileNotFoundException e) {
            throw new RuntimeException("Could not open output file: " + outputFile);
        }
    }

    //TODO: Write a method that write the string to the output file as a single line.
    //Throw an exception if the output file is not open.
    public void writeOutput(String o) {
        if (output == null) {
            throw new IllegalStateException("Output file is not open.");
        }
        output.println(o);
    }

    public void closeOutput() {
        this.output.close();
    }
}
