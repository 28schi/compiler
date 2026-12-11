package ast;

import environment.*;

/**
 * Represents a while loop.
 * 
 * @author Serena
 * @version 4/6/26
 */
public class For extends Statement
{
    private Assignment start;
    private Expression end;
    private Statement stmt;

    /**
     * Constructs a new while object with a condition and an action.
     * 
     * @param a assignment
     * @param e2 ending index
     * @param t the do statement
     */
    public For(Assignment a, Expression e2, Statement t)
    {
        start = a;
        end = e2;
        stmt = t;
    }

    /**
     * Executes the statement while the condition is true.
     * 
     * @param e environment where execution takes place
     */
    public void exec(Environment e)
    {
        start.exec(e);
        for (int i = e.getVariable(start.getName()); i<=end.eval(e); i++)
        {
            stmt.exec(e);
            e.setVariable(start.getName(), e.getVariable(start.getName())+1);
        }
    }

    /**
     * Writes MIPS instructions for a for loop
     * 
     * @param e emitter
     */
    public void compile(Emitter e)
    {
        start.compile(e);
        int id = e.getID()+1;
        e.emit("for"+id+":");
        e.emit("lw $v0 var"+start.getName());
        e.emitPush("$v0");
        end.compile(e);
        e.emitPop("$t0");
        e.emit("bgt $t0 $v0 endif"+e.nextLabelID());
        stmt.compile(e);
        e.emit("lw $v0 var"+start.getName());
        e.emitPush("$v0");
        e.emit("li $v0 1");
        e.emitPop("$t0");
        e.emit("addu $v0 $t0 $v0");
        e.emit("sw $v0 var"+start.getName()+"       # increments counter by 1");
        e.emit("j for"+id);
        e.emit("endif"+id+":");
    }
}
