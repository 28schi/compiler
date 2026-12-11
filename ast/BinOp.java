package ast;

import environment.*;

/**
 * Represents a binary operation expression.
 * 
 * @author Serena
 * @version 3/23
 */
public class BinOp extends Expression
{
    private String op;
    private Expression exp1;
    private Expression exp2;

    /**
     * Constructor for BinOp Class. Saves a binary operation expression as an object.
     * 
     * @param left the expression on the left hand side
     * @param right the expression on the right hand side
     * @param o the binary operation being used
     */
    public BinOp(Expression left, Expression right, String o)
    {
        exp1 = left;
        exp2 = right;
        op = o;
    }    

    /**
     * Evaluates the binary operation and returns.
     * 
     * @param e environment in which evaluation takes place
     * @return numerical value of binary operation
     */
    public int eval(Environment e)
    {
        if (op.equals("+"))
        {
            return exp1.eval(e) + exp2.eval(e);
        }
        if (op.equals("-"))
        {
            return exp1.eval(e) - exp2.eval(e);
        }
        if (op.equals("/"))
        {
            return exp1.eval(e) / exp2.eval(e);
        }
        return exp1.eval(e) * exp2.eval(e);
    }

    /**
     * Writes MIPS instructions for executing a binary operation.
     * 
     * @param e emitter
     */
    public void compile(Emitter e)
    {
        exp1.compile(e);
        e.emitPush("$v0");
        exp2.compile(e);
        e.emitPop("$t0");

        if (op.equals("+"))
        {
            e.emit("addu $v0 $t0 $v0");
        }
        else if (op.equals("-"))
        {
            e.emit("subu $v0 $t0 $v0");
        }
        else if (op.equals("/"))
        {
            e.emit("div $v0 $t0 $v0");
        }
        else
        {
            e.emit("mul $v0 $t0 $v0");
        }
    }
}
