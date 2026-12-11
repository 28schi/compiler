package environment;

import java.util.*;
import ast.*;

/**
 * Creates an environment for evaluations and executions of an abstract
 * syntax tree to take place.
 * 
 * @author Serena Chi
 * @version 3/27/26
 */
public class Environment 
{
    Map<String, Integer> vars = new HashMap<String, Integer>();
    Map<String, ProcedureDeclaration> prcds = new HashMap<String, ProcedureDeclaration>();
    Environment parent;

    /**
     * Creates a new Environment object that traces back to a parent Environment object.
     * @param p parent environment
     */
    public Environment(Environment p)
    {
        parent = p;
    }

    /**
     * Checks whether the variable is in the vars instance variable
     * 
     * @param varName name of the variable to check
     * @return true if the variable exists in the current environment
     */
    public boolean hasVariable(String varName)
    {
        return vars.containsKey(varName);
    }

    /**
     * Gets the parent field
     * 
     * @return the parent of the current environment
     */
    public Environment getParent()
    {
        return parent;
    }

    /**
     * Associates the given variable name with the given value if the variable exists in
     * the current environment. If not, checks the global environment for the variable.
     * If the variable exists in the global environment, it edits the variable there.
     * Otherwise, it declares a new variable in the child environment.
     * 
     * @param variable variable name
     * @param value value of variable
     */
    public void setVariable(String variable, int value)
    {
        if (!vars.isEmpty() && vars.containsKey(variable))
        {
            vars.replace(variable, value);
        }
        else if (parent!=null && parent.hasVariable(variable))
        {
            parent.declareVariable(variable, value);
        }
        else
        {
            declareVariable(variable, value);
        }
    }
    
    /**
     * Declares a new variable with a given value in the current environment.
     * 
     * @param variable name of variable
     * @param value value of variable
     */
    public void declareVariable(String variable, int value)
    {
        if (!vars.isEmpty() && vars.containsKey(variable))
        {
            vars.replace(variable, value);
        }
        else
        {
            vars.put(variable, value);
        }
    }


    /**
     * Returns the value associated with the given variable name in either the child
     * environment, or in the global environment. If the variable doesn't exist,
     * returns 0.
     * 
     * @param variable name of variable
     * @return value associated with variable name; 0 if variable doesn't exist in child 
     *         or global environment
     */
    public int getVariable(String variable)
    {
        if (vars.containsKey(variable))
        {
            return vars.get(variable);
        } 
        else
        {
            if (parent != null)
            {
                return parent.getVariable(variable);
            }
            return 0;
        }
    }

    /**
     * Sets the procedure in the global (root) environment.
     * 
     * @param prodname procedure name
     * @param prd declaration associated with procedure name
     */
    public void setProcedure(String prodname, ProcedureDeclaration prd)
    {
        if (parent==null)
        {
            if (!prcds.isEmpty() && prcds.containsKey(prodname))
            {
                prcds.replace(prodname, prd);
            }
            else
            {
                prcds.put(prodname, prd);
            }
        }
        else
        {
            parent.setProcedure(prodname, prd);    
        }
    }
    
    /**
     * Gets the procedure from the global environment.
     * 
     * @param prodname name of procedure
     * @return declaration associated with procedure name
     */
    public ProcedureDeclaration getProcedure(String prodname)
    {
        if (parent==null)
        {
            return prcds.get(prodname);
        }
        return parent.getProcedure(prodname);
    }
}
