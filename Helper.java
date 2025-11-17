public class Helper {
    
    public static enum Type{
        INT,
        UNINITIALIZED
    }

    public static void error(int i, int lineNumber){
        if(i == 404) {
            System.out.println("404 File not Found Error");
            System.out.println("Your program references a file that doesn't exist");
        }
        else if(i==11){
            System.err.println("Syntax Error in Line " + lineNumber);
            System.err.println("The line's operation takes a different number of parameters");
            System.err.println("Alternatively, the line may have excess white space");
        }
        else if(i==12) {
            System.err.println("Syntax Error in Line " + lineNumber);
            System.err.println("The line's operation may not supported in this interpreter");
            System.err.println("If you believe it is, check your spellng");
        }
        else if(i==13) {
            System.err.println("Syntax Error in Line " + lineNumber);
            System.err.println("This line is not in all caps");
            System.err.println("Facile lines need to be written in all caps");
        }
        else if(i==14) {
            System.err.println("Syntax Error");
            System.err.println("Your program does not end with '.'");
        }
        else if(i==15) {
            System.err.println("Syntax Error in Line " + lineNumber);
            System.err.println("This line is empty");
            System.err.println("Please delete it");
        }
        else if(i==101) {
            System.err.println("Infite Loop Error");
            System.err.println("Your program has likely entered an infinite loop");
            System.err.println("This has occured at or around line number " + lineNumber);
        }
        else if(i==55) {
            System.err.println("Syntax Error in Line " + lineNumber);
            System.err.println("An IF statement is not followed by a THEN statement");
            System.err.println("If you believe it is, check your spellng");
        }
        else if(i==56) {
            System.err.println("Syntax Error in Line " + lineNumber);
            System.err.println("The IF operation does not have a valid relational operator");
            System.err.println("IF can only check these operators: <, <=, >, >=, = and <>");
        }
        else if(i==57) {
            System.err.println("Syntax Error in Line " + lineNumber);
            System.err.println("In your IF statement, the argument after the THEN is not an integer");
            System.err.println("In IF statements, a line number must follow a THEN");
        }
        else if(i==63) {
            System.err.println("Jump Error in Line " + lineNumber);
            System.err.println("The line number your operator wants to jump to does not exist");
            System.err.println("It is either less than 0, or greater than the size of your program");
        }
        else if(i ==41){
            System.err.println("Variable Error");
            System.err.println("You tried to declare a variable with a length of greater than 1");
            System.err.println("In Facile variables can only be a single letter A through Z");

        }
        else if(i ==42){
            System.err.println("Syntax Error");
            System.err.println("Improper let statement");
            System.err.println("Let can only set a variable to an integer, not a variable");

        }
        else if(i ==43){
            System.err.println("Syntax Error");
            System.err.println("Return called while not inside a subroutine");
        }
        else if(i ==44){
            System.err.println("Error " + i + " at line " + lineNumber);
        }
        else if(i ==45){
            System.err.println("Error " + i + " at line " + lineNumber);
        }
        else if(i ==99){
            System.err.println("Variable error");
            System.err.println("You may have declared variable with a non alphabetical name");
            System.err.println("Alternatively, you may have tried to print a non-variable");
            System.err.println("The print operation only takes variables. You cannot print a number ");
        }
        else {
            System.out.println("ERROR.");
        }
        System.exit(-1);
    }

    public static boolean stringIsInt(String s){
        try{
            Integer.parseInt(s);
            return true;
        }  catch(NumberFormatException e){
            return false;
        }
    }

    public static int getLetter(String s) {
        if(s.length() != 1 ) Helper.error(45, 0);
        char c = s.toCharArray()[0];
        if (c < 'A' || c > 'Z') {
            error(99, 0);
        }
        return c - 'A';
    }
    

}
