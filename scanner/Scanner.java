package scanner;

import java.io.*;

/**
 * ScannerLab.Scanner is a simple scanner for Compilers and Interpreters (2014-2015) lab exercise 1
 * @author Serena Chi
 * @version 1/28/26
 * Usage:
 * Scanner lex = new Scanner(inStream);
 *
 */
public class Scanner
{
    private BufferedReader in;
    private char currentChar;
    private boolean eof;
    /**
     * Scanner constructor for construction of a scanner that
     * uses an InputStream object for input.  
     * Usage: 
     * FileInputStream inStream = new FileInputStream(new File(file_name);
     * Scanner lex = new Scanner(inStream);
     * @param inStream the input stream to use
     */
    public Scanner(InputStream inStream)
    {
        in = new BufferedReader(new InputStreamReader(inStream));
        eof = false;
        getNextChar();
    }
    /**
     * ScannerLab.Scanner constructor for constructing a scanner that
     * scans a given input string.  It sets the end-of-file flag and then reads
     * the first character of the input string into the instance field currentChar.
     * Usage: ScannerLab.Scanner lex = new ScannerLab.Scanner(input_string);
     *
     * @param inString the string to scan
     */
    public Scanner(String inString)
    {
        in = new BufferedReader(new StringReader(inString));
        eof = false;
        getNextChar();
    }
    /**
     * The getNextChar method attempts to get the next character from the input.
     * It sets the eof flag true if the end of file is reached on the input
     * stream. Otherwise, it reads the next character from the stream and saves
     * it to currentChar.
     */
    private void getNextChar()
    {
        try
        {
            int inp = in.read();
            if (inp == -1 || inp=='.')
            {
                eof = true;
            }
            else
            {
                currentChar = (char) inp;
            }
        }
        catch (IOException e)
        {
            e.printStackTrace();
            System.exit(-1);
        }
    }

    /**
     * Helper method for getNextChar().
     *
     * Gets the next character if the current char equals an inputted expected character.
     *
     * @param expected the object to verify with
     */
    private void eat(char expected) throws ScanErrorException
    {
        if (expected==currentChar)
        {
            getNextChar();
        }
        else
        {
            throw(new IllegalArgumentException("Expected: '" + expected +
                    "', but found: '" + currentChar + "'"));
        }
    }

    /**
     * Checks whether the character is a white space.
     * @param c the character
     * @return true if white space; false otherwise
     */
    public static boolean isWhiteSpace(char c)
    {
        return c==' ' || c=='\r' || c=='\t'|| c=='\n';
    }

    /**
     * Checks whether the character is a letter.
     * @param c the character
     * @return true if letter; false otherwise
     */
    public static boolean isLetter(char c)
    {
        return c>='A' && c<='z';
    }

    /**
     * Checks whether the character is a digit.
     * @param c the character
     * @return true if digit; false otherwise
     */
    public static boolean isDigit(char c)
    {
        return c>='0' && c<='9';
    }

    /**
     * Checks whether the character is a digit.
     * @param c the character
     * @return true if digit; false otherwise
     */
    public static boolean isOperand(char c)
    {
        return c=='='||c=='+'||c=='/'||c=='*'||c=='-'
                ||c=='(' ||c==')'||c=='%' || c==';'
                ||c==':' || c=='<'|| c=='>' || c==',';
    }

    /**
     * Checks whether the scanner is at the end of the file
     * @return true if end of file is true; false otherwise
     */
    public boolean hasNext()
    {
        return !eof;
    }

    /**
     * Reads and returns the next token as an identifier.
     *
     * @return the current character and the following characters as long as they
     *         are a letter or digit
     * @throws ScanErrorException exception thrown by scanner if problem occurs
     */
    private String scanIdentifier() throws ScanErrorException
    {
        String word = "";
        while (hasNext() &&  (isLetter(currentChar) || isDigit(currentChar)))
        {
            word+=currentChar;
            eat(currentChar);
        }
        return word;
    }

    /**
     * Reads and returns the next token as a number.
     *
     * @return the current character and the following characters as long as they
     *         are a digit
     * @throws ScanErrorException exception thrown by scanner if problem occurs
     */
    private String scanNumber() throws ScanErrorException
    {
        String num = "";
        while (hasNext() && isDigit(currentChar))
        {
            num+=currentChar;
            eat(currentChar);
        }
        return num;
    }



    /**
     * Reads and returns the next token as an operand.
     *
     * @return the current character if it is an operand
     * @throws ScanErrorException exception thrown by scanner if problem occurs
     */
    private String scanOperand() throws ScanErrorException
    {
        String operand = "";
        if (isOperand(currentChar))
        {
            operand+=currentChar;
            if (currentChar == '<')
            {
                eat(currentChar);
                if (currentChar=='='||currentChar=='>')
                {
                    operand+=currentChar;
                    eat(currentChar);
                }
            }
            else if (currentChar == '>' || currentChar == ':')
            {
                eat(currentChar);
                if (currentChar=='=')
                {
                    operand+=currentChar;
                    eat(currentChar);
                }
            }
            else 
            {
                eat(currentChar);
            }
        }
        return operand;
    }

    /**
     * Method: nextToken
     * Reads the next token from the input stream and returns it as a String. Token must follow
     * the following regex.
     * Identifier: letter(letter|digit)*
     * Number: digit(digit)*
     * Operand: ['=' '+' '-' '/' '*' '%' '(' ')' ';' ':' '<' '>']
     *
     * @return string of the next token
     * @throws ScanErrorException scanner error
     */
    public String nextToken() throws ScanErrorException
    {
        if (eof)
        {
            return "EOF";
        }
        while (hasNext() && isWhiteSpace(currentChar))
        {
            eat(currentChar);
        }
        while (currentChar=='/')
        {
            eat('/');
            if (currentChar=='/')
            {
                //System.out.println("cc="+currentChar);
                //eat('/');
                while (hasNext() && currentChar!='\n')
                {
                    eat(currentChar);
                }
                if (hasNext())
                {
                    eat('\n');
                }
            }
            else
            {
                return "/";
            }
        }
        while (hasNext() && isWhiteSpace(currentChar))
        {
            eat(currentChar);
        }
        if (hasNext() && isLetter(currentChar))
        {
            return scanIdentifier();
        }
        else if (hasNext() && isDigit(currentChar))
        {
            return scanNumber();
        }
        else if (hasNext() && isOperand(currentChar))
        {
            return scanOperand();
        }
        else if (!hasNext())
        {
            return "EOF";
        }
        else
        {
            throw (new ScanErrorException("Illegal character read <" + currentChar
                + "> does not belong in language."));
        }
    }
}
