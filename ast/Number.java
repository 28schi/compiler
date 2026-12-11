package ast;
import environment.*;


/**
 * Represents a number.
 * 
 * @author Serena
 * @version 3/23
 */
public class Number extends Expression
{
    private int value;

    /**
     * Constructor for Number Class. Saves value to instance variable.
     * @param v value of number
     */
    public Number(int v)
    {
        value = v;
    }    

    /**
     * Returns the value instance variable.
     * 
     * @param e environment in which evaluation takes place
     * @return value number
     */
    public int eval(Environment e)
    {
        return value;
    }

    /**
     * Pushes value to stack in MIPS.
     * 
     * @param e emitter
     */
    public void compile(Emitter e)
    {
        e.emit("li $v0, " + value);
    }
}
