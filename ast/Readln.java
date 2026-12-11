package ast;

import java.util.Scanner;

import environment.*;

/**
 * Represents a READLN statement.
 * 
 * @author Serena Chi
 * @version 4/6/26
 */
public class Readln extends Statement
{
    private String var;

    /**
     * Constructor for Readln Class. Saves inputted expression to instance variable.
     * 
     * @param s variable to save input to.
     */
    public Readln(String s)
    {
        var = s;
    }

    /**
     * Takes in a number from the user and saves it to a variable.
     * 
     * @param e environment in which execution takes place
     */
    public void exec(Environment e)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        e.setVariable(var, num);
        scanner.close();
    }

    /**
     * Writes MIPS instructions to take in a number from user
     * 
     * @param e emitter
     */
    public void compile(Emitter e)
    {
        e.emit("li $v0 5");
        e.emit("syscall           # takes in integer from user");
        if (e.isLocalVariable(var))
        {
            e.emit("sw $v0 " + e.getOffset(var) + "($sp)     # write to local var " + var);
        }
        else
        {
            e.emit("sw $v0 var"+var+"       # stores integer in memory");
        }
    }   
}