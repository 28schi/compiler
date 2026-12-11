package ast;

import environment.*;

/**
 * Represents a condition.
 * 
 * @author Serena Chi 
 * @version 4/6/26
 */
public class Condition 
{
    private Expression exp1;
    private String relop;
    private Expression exp2;


    /**
     * Constructs a new condition with a LHS, relop, and RHS.
     * 
     * @param c1 left hand expression
     * @param r relative operator
     * @param c2 right hand expression
     */
    public Condition(Expression c1, String r, Expression c2)
    {
        exp1 = c1;
        exp2 = c2;
        relop = r;
    }

    /**
     * Returns true or false after evaluating the conditional
     * 
     * @param e environment in which evaluation takes place
     * @return boolean
     */
    public boolean eval(Environment e)
    {
        boolean res;
        if (relop.equals("="))
        {
            res = exp1.eval(e) == exp2.eval(e);
        }
        else if (relop.equals("<>"))
        {
            res = exp1.eval(e) != exp2.eval(e);
        }
        else if (relop.equals("<"))
        {
            res = exp1.eval(e) < exp2.eval(e);
        }
        else if (relop.equals(">"))
        {
            res = exp1.eval(e) > exp2.eval(e);
        }
        else if (relop.equals("<="))
        {
            res = exp1.eval(e) <= exp2.eval(e);
        }
        else
        {
            res = exp1.eval(e) >= exp2.eval(e);
        }
        return res;
    }

    /**
     * Writes MIPS instructions for a condition in a while loop, for loop,
     * repeatUntil loop, or a conditional.
     * 
     * @param e emitter
     */
    public void compile(Emitter e)
    {
        exp1.compile(e);
        e.emitPush("$v0");
        exp2.compile(e);
        e.emitPop("$t0");
        if (relop.equals("="))
        {
            e.emit("bne $t0 $v0 endif"+e.nextLabelID());
        }
        else if (relop.equals("<>"))
        {
            e.emit("beq $t0 $v0 endif"+e.nextLabelID());
        }
        else if (relop.equals("<"))
        {
            e.emit("bge $t0 $v0 endif"+e.nextLabelID());
        }
        else if (relop.equals(">"))
        {
            e.emit("ble $t0 $v0 endif"+e.nextLabelID());
        }
        else if (relop.equals("<="))
        {
            e.emit("bgt $t0 $v0 endif"+e.nextLabelID());
        }
        else
        {
            e.emit("blt $t0 $v0 endif"+e.nextLabelID());
        }
    }
}
