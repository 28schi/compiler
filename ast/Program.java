package ast;

import java.util.List;
import environment.*;

/**
 * Represents the entire program within a file and follows this production:
 * program --> PROCEDURE id ( maybeparms ) ; stmt program | stmt .
 * 
 * @author Serena Chi
 * @version 4/25/26
 */
public class Program 
{
    Statement main;
    List<ProcedureDeclaration> prds;
    List<String> global;

    /**
     * Creates a new Program object with a given list of procedures and action.
     * 
     * @param a the main block of code following all procedures
     * @param ps list of procedures declared before main block
     * @param g list of global variables decalred before code
     */
    public Program(Statement a, List<ProcedureDeclaration> ps, List<String> g)
    {
        main = a;
        global = g;
        prds = ps;
    }

    /**
     * Executes the program by declaring all procedures and then executing the main code.
     * 
     * @param e global environment that program will execute in
     */
    public void exec(Environment e)
    {
        for (ProcedureDeclaration i:prds)
        {
            i.exec(e);
        }
        main.exec(e);
    }

    /**
     * Writes the MIPS instructions of code to a given file.
     * 
     * @param filename file name to write to
     */
    public void compile(String filename)
    {
        Emitter e = new Emitter(filename);
        e.emit("# @author Serena Chi");
        e.emit("# @version 5/22/26");
        e.emit(".data");
        for (String i:global)
        {
            e.emit("var"+i+": .word 0");
        }
        e.emit(".text");
        e.emit(".globl main");
        e.emit("main:");
        main.compile(e);        
        e.emit("li $v0 10");
        e.emit("syscall");

        for (ProcedureDeclaration pd : prds)
        {
            pd.compile(e);
        }

        e.close();
    }
}
