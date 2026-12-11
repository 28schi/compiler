package ast;

import environment.*;
import java.util.*;

/**
 * Represents a procedure call.
 * 
 * @author Serena Chi
 * @version 4/21/26
 */
public class ProcedureCall extends Expression
{
    String name;
    List<Expression> args;

    /**
     * Creates a new ProcedureCall object with a given procedure name and arguments.
     * 
     * @param n name of procedure
     * @param ags arguments
     */
    public ProcedureCall(String n, List<Expression> ags)
    {
        name = n;
        args = ags;
    }

    /**
     * Creates a local environment for the procedure to execute in. Then,
     * declares all arguments as variables in local environment before
     * executing the statement.
     * 
     * @param e environment procedure was called in
     * @return the expression the procedure returns
     */
    public int eval(Environment e)
    {
        Environment global = e;
        while (global.getParent() != null)
        {
            global = global.getParent();
        }

        Environment loc = new Environment(global);
        loc.declareVariable(name, 0);
        List<String> parmNames = e.getProcedure(name).getParms();
        for (int i=0; i<parmNames.size(); i++)
        {
            loc.declareVariable(parmNames.get(i), args.get(i).eval(e));
        }
        e.getProcedure(name).getAction().exec(loc);

        return loc.getVariable(name);
    }

    /**
     * Compiles a procedure call to MIPS assembly.
     * Emits a single jal instruction to jump to the procedure label
     * and save the return address in $ra. (Exercise 2)
     *
     * @param e the emitter
     */
    public void compile(Emitter e)
    {
        e.emitPush("$ra");
        for (Expression arg : args)
        {
            arg.compile(e);
            e.emitPush("$v0");
        }
        e.emit("jal proc" + name);
        
        for (int i = 0; i < args.size(); i++)
        {
            e.emitPop("$a0");
        }
        e.emitPop("$ra");
    }
}
