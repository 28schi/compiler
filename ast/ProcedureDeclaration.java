package ast;

import java.util.*;

import environment.*;

/**
 * ProcedureDeclaration represents the declaration of a procedure in PASCAL.
 * 
 * @author Serena Chi
 * @version 4/17/26
 */
public class ProcedureDeclaration extends Statement
{
    String prodname;
    List<String> parms;
    List<String> localVars;
    Statement action;

    /**
     * Creates a new ProcedureDeclaration object, which creates a new procedure 
     * that can be called later.
     * 
     * @param name name of procedure
     * @param p parameters of procedure
     * @param lv local variables declared in procedure
     * @param a action associated with procedure
     */
    public ProcedureDeclaration(String name, List<String> p, List<String> lv, Statement a)
    {
        prodname = name;
        parms = p;
        localVars = lv;
        action = a;
    }

    /**
     * Executes the procedure declaration by adding it to the procedure map in the environment
     * 
     * @param e environment in which execution will take place
     */
    public void exec(Environment e)
    {
        e.setProcedure(prodname, this);
    }

    /**
     * Accessor for the action field
     * 
     * @return action field
     */
    public Statement getAction()
    {
        return action;
    }

    /**
     * Accessor for parameters field
     * @return parms field
     */
    public List<String> getParms()
    {
        return parms;
    }

    /**
     * Accessor for name field
     * @return prodname
     */
    public String getName()
    {
        return prodname;
    }

    /**
     * Accessor for local variables field (Exercise 13)
     * @return localVars field
     */
    public List<String> getLocalVars()
    {
        return localVars;
    }

    /**
     * Compiles a procedure declaration to MIPS assembly.
     * Emits the procedure label, saves $ra on the stack (Exercise 3),
     * compiles the body, restores $ra, and returns via jr $ra.
     *
     * @param e the emitter
     */
    public void compile(Emitter e)
    {
        e.emit("proc" + prodname + ":");
        e.emitPush("$zero");
        e.setProcedureContext(this);
        
        for (int i = localVars.size() - 1; i >= 0; i--)
        {
            e.emitPush("$zero");
        }

        action.compile(e);

        for (int i = 0; i < localVars.size(); i++)
        {
            e.emitPop("$a0");
        }
        
        e.clearProcedureContext();
        e.emitPop("$v0");
        e.emit("jr $ra");
    }
}