package parser;

import scanner.*;
import environment.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import ast.Program;

/**
 * Tests the parser for the parser lab.
 * 
 * @author Serena Chi
 * @version 3/7/26
 */
public class ParserTester 
{
    /**
     * Tester method for the parser. Runs through a test file.
     * 
     * @param args default String array
     * @throws FileNotFoundException cannot find file
     * @throws ScanErrorException exception scanner throws
     */
    public static void main(String[] args) throws FileNotFoundException, ScanErrorException
    {
        FileInputStream inStream = new FileInputStream(new File(
                "/Users/serenac/laptop drive/code/compiler/parser/parserTest12.txt"));
        scanner.Scanner scanner = new scanner.Scanner(inStream);
        Parser p = new Parser(scanner);
        Environment e = new Environment(null);
        
        Program prog = p.parseProgram();
        prog.exec(e);
        prog.compile("test12.asm");
    }
}
