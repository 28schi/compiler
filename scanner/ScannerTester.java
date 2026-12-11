package scanner;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/**
 * ScannerTester is tests the simple scanner for Compilers and Interpreters
 * @author Serena Chi
 * @version 1/28/26
 */
public class ScannerTester
{
    /**
     * Tester for the Scanner class. Checks if the above methods work using test texts.
     *
     * @param args default param for main
     * @throws FileNotFoundException error thrown when file cannot be found
     * @throws ScanErrorException error thrown by scanner if problem occurs
     */
    public static void main(String[] args) throws FileNotFoundException, ScanErrorException
    {
        FileInputStream inStream = new FileInputStream(new File(
                "/Users/serenac/laptop drive/code/compiler/parser/parserTest6_5.txt"));
        scanner.Scanner scanner = new scanner.Scanner(inStream);

        System.out.println();

        while(scanner.hasNext())
        {
            System.out.println(scanner.nextToken());
        }
    }
}
