import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.BufferedReader;


class FileHandling {
    public static void main(String args[]) {

        // ===== WRITING TO FILE =====
        try {
            // FileWriter is used to create or overwrite a file
            FileWriter fw = new FileWriter("output.txt"); 
            fw.write("Hello world\n");                     // writes text into the file
            fw.append("Welcome to our class\n");           // appends additional text
            fw.close();                                    // close the writer to save changes
            System.out.println("FileWriter: success!");
        } 
        catch (Exception e) {
            System.out.println("Something happened in FileWriter: " + e);
        }

        // ===== USING BUFFEREDWRITER =====
        try {
            // FileWriter with 'true' enables append mode (adds new text instead of overwriting)
            FileWriter fw2 = new FileWriter("output.txt", true);
            
            // BufferedWriter provides faster writing by storing data temporarily in a buffer
            BufferedWriter bw = new BufferedWriter(fw2);

            bw.write("Hello man");         // write a line
            bw.newLine();                  // move to next line
            bw.write("How are you?");      // write another line
            bw.newLine();                  // new line

            bw.flush();                    // forces any remaining data to be written to the file
            bw.close();                    // close to release resources

            System.out.println("BufferedWriter: done!");
        } 
        catch (Exception e) {
            System.out.println("Error in BufferedWriter: " + e);
        }

        // ===== READING FROM FILE =====
        try {
            // FileReader is used to read the file character by character
            FileReader fr = new FileReader("output.txt");

            // BufferedReader reads the file line by line (more efficient than FileReader alone)
            BufferedReader br = new BufferedReader(fr);

            System.out.println("\nReading content from file:");
            String line;

            // readLine() reads one line at a time until it reaches the end of the file (null)
            while ((line = br.readLine()) != null) {
                System.out.println(line);  // print each line to console
            }

            br.close(); // close reader to free system resources
        } 
        catch (Exception e) {
            System.out.println("Error while reading file: " + e);
        }
    }
}
