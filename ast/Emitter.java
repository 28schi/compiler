package ast;
import java.io.*;

/**
 * Writes lines to a text file. This class will be used to output MIPS instructions to compile code.
 * 
 * @author Serena Chi
 * @version 5/17/26
 */
public class Emitter
{
    private PrintWriter out;
    private int id;
    private ProcedureDeclaration context;
    private int excessStackHeight;

    /**
     * Creates an emitter for writing to a new file with given name
     * 
     * @param outputFileName file name
     */
    public Emitter(String outputFileName)
    {
        try
        {
            out = new PrintWriter(new FileWriter(outputFileName), true);
        }
        catch(IOException e)
        {
            throw new RuntimeException(e);
        }
        id=0;
    }

    /**
     * Prints one line of code to file (with non-labels indented)
     * @param code line to be written
     */
    public void emit(String code)
    {
        if (!code.endsWith(":"))
            code = "\t" + code;
        out.println(code);
    }

    /**
     * Emits instructions to push onto the stack
     * 
     * @param reg register to push to
     */
    public void emitPush(String reg)
    {
        emit("subu $sp $sp 4");
        emit("sw "+reg+" ($sp)             # push "+reg+" onto the Stack");
        excessStackHeight = excessStackHeight + 4;
    }
    
    /**
     * Emits instructions to pop from the stack
     * 
     * @param reg register to pop from
     */
    public void emitPop(String reg)
    {
        emit("lw "+reg+" ($sp)");
        emit("addu $sp $sp 4             # pop to "+reg+" from the Stack");
        excessStackHeight = excessStackHeight - 4;
    }


    /**
     * Closes the file.  should be called after all calls to emit.
     */
    public void close()
    {
        out.close();
    }

    /**
     * Gets the next label ID for while loops, for loops, repeatUntil loops,
     * and if conditionals.
     * 
     * @return next label ID
     */
    public int nextLabelID()
    {
        id = id+1;
        return id;
    }

    /**
     * Gets the current label ID
     * 
     * @return id
     */
    public int getID()
    {
        return id;
    }

    /**
     * Remembers proc as current procedure context
     * @param proc curr procedure context
     */
    public void setProcedureContext(ProcedureDeclaration proc)
    {
        excessStackHeight = 0;
        context = proc;
    }

    /**
     * Clears current procedure context (remember null)
     */
    public void clearProcedureContext()
    {
        context = null;
    }

    /**
     * Checks whether the given variable corresponds to a local variable name
     * (the name of one of the current procedure declaration's parameter names)
     * or a global variable name (all unknown names are global)
     * 
     * @param varName variable name
     * @return true if local; false if global
     */
    public boolean isLocalVariable(String varName)
    {
        if (context==null)
        {
            return false;
        }
        if (varName.equals(context.getName()))
        {
            return true;
        }
        if (context.getLocalVars().contains(varName))
        {
            return true;
        }
        return context.getParms().contains(varName);
    }    

    /**
     * Returns the offset from $sp at which the named local variable's value
     * is stored on the stack.
     *
     * Precondition: localVarName is the name of a parameter of the procedure
     * currently being compiled.
     *
     * @param localVarName name of the local variable
     * @return offset from $sp in bytes
     */
    public int getOffset(String localVarName)
    {
        java.util.List<String> locals = context.getLocalVars();
        java.util.List<String> parms  = context.getParms();
        int numLocals = locals.size();
        int numParms  = parms.size();
 
        if (locals.contains(localVarName))
        {
            int idx = locals.indexOf(localVarName);
            return excessStackHeight - 4 * (numLocals - idx);
        }
 
        if (localVarName.equals(context.getName()))
        {
            return excessStackHeight;
        }
 
        int parmIdx = parms.indexOf(localVarName);
        return excessStackHeight + (numParms - parmIdx) * 4;
    }
}