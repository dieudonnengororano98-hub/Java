import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.Writer;
import java.io.IOException;



public class Fibonacci {
    public static void main(String[] args){
        try(Writer writer = new FileWriter("fibonacci.CSV");
        BufferedWriter bufferedWriter = new BufferedWriter(writer)){

            long A = 0;
            long B = 1;
            for(long i = 0; i <= 59; i++){
                bufferedWriter.write(String.valueOf(A));
                bufferedWriter.newLine();
                long next = A + B;
                A = B;
                B = next;
            }

            bufferedWriter.flush();

        } catch (IOException e){
            e.printStackTrace();

        }
    }

}