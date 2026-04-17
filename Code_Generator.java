package VM;

import java.util.Arrays;
import java.util.List;

public class Code_Generator {

    public static String Static(String m) {
        return "@Foo."+m+"\n" +
                "D=M\n" +
                "@SP\n" +
                "A=M\n" +
                "M=D\n" +
                "@SP\n" +
                "M=M+1";
    }

    public static String popLocal(String m) {
        return "@SP\n" +
                "AM=M-1\n" +
                "D=M\n" +
                "@LCL\n" +
                "A=M\n" +
                "A=A+"+m+"\n" +
                "M=D";
    }

    public static String popArgument(String m) {
        return "@SP\n" +
                "AM=M-1\n" +
                "D=M\n" +
                "@ARG\n" +
                "A=M+"+m+"\n" +
                "M=D";
    }

    public static String popThis(String m) {
        return "@SP\n" +
                "AM=M-1\n" +
                "D=M\n" +
                "@THIS\n" +
                "A=M+"+m+"\n" +
                "M=D";
    }

    public static String popThat(String m) {
        return "@SP\n" +
                "AM=M-1\n" +
                "D=M\n" +
                "@THAT\n" +
                "A=M+"+m+"\n" +
                "M=D";
    }

    public static String popPointer(String m) {
        return "@SP\n" +
                "AM=M-1\n" +
                "D=M\n" +
                "@" + (m.equals("0") ? "THIS" : "THAT") + "\n" +
                "M=D";
    }

    public static String popStatic(String m) {
        return "@SP\n" +
                "AM=M-1\n" +
                "D=M\n" +
                "@Foo." + m + "\n" +
                "M=D";
    }

    public static String popTemp(String m) {
        return "@SP\n" +
                "AM=M-1\n" +
                "D=M\n" +
                "@R5\n" +
                "A=M+" + m + "\n" +
                "M=D";
    }

    public static List<String> convertStringToList(String input) {
        return Arrays.asList(input.split("\\s+"));
    }
    public  static String local(String input){
        return "@LCL\n" +
                "D=M\n" +
                "@"+input + "\n" +
                "A=D+A\n" +
                "D=M\n" +
                "@SP\n" +
                "A=M\n" +
                "M=D\n" +
                "@SP\n" +
                "M=M+1";
    }
    public static String constant(String input){
        return "@"+input+"\n" +
                "D=A\n" +
                "@SP\n" +
                "A=M\n" +
                "M=D\n" +
                "@SP\n" +
                "M=M+1";
    }
    public static String Argument(String input){
        return "@ARG\n" +
                "D=M\n" +
                "@"+input+"\n" +
                "A=D+A\n" +
                "D=M\n" +
                "@SP\n" +
                "A=M\n" +
                "M=D\n" +
                "@SP\n" +
                "M=M+1";
    }
    public static String That(String input){
        return "@THAT\n" +
                "D=M\n" +
                "@"+input+"\n" +
                "A=D+A\n" +
                "D=M\n" +
                "@SP\n" +
                "A=M\n" +
                "M=D\n" +
                "@SP\n" +
                "M=M+1";
    }
    public static String This(String input){
        return "@THIS\n" +
                "D=M\n" +
                "@"+input+"\n" +
                "A=D+A\n" +
                "D=M\n" +
                "@SP\n" +
                "A=M\n" +
                "M=D\n" +
                "@SP\n" +
                "M=M+1";
    }
    public static String temp(String input) {
        return "@5\n" +
                "D=A\n" +
                "@" + input + "\n" +
                "A=D+A\n" +
                "D=M\n" +
                "@SP\n" +
                "A=M\n" +
                "M=D\n" +
                "@SP\n" +
                "M=M+1";
    }
    public static String pointer(String input){
        return " ";
    }
    public static String add(){
        return "@SP\n" +
                "M=M-1\n" +
                "A=M\n" +
                "D=M\n" +
                "@SP\n" +
                "M=M-1\n" +
                "A=M\n" +
                "M=M+D\n" +
                "@SP\n" +
                "M=M+1";
    }
    public static String neg() {
        return "@SP\n" +
                "M=M-1\n" +
                "A=M\n" +
                "M=-M\n" +
                "@SP\n" +
                "M=M+1";
    }
    public static String sub() {
        return "@SP\n" +
                "M=M-1\n" +
                "A=M\n" +
                "D=M\n" +
                "@SP\n" +
                "M=M-1\n" +
                "A=M\n" +
                "M=M-D\n" +
                "@SP\n" +
                "M=M+1";
    }
    public static String eq( ) {
        return "@SP\n" +
                "M=M-1\n" +
                "A=M\n" +
                "D=M\n" +
                "@SP\n" +
                "AM=M-1\n" +
                "D=M-D\n" +
                "@TRUE\n" +
                "D;JEQ\n" +
                "@SP\n" +
                "A=M\n" +
                "M=0\n" +
                "@CONTINUE\n" +
                "0;JMP\n" +
                "(TRUE)\n" +
                "@SP\n" +
                "A=M\n" +
                "M=-1\n" +
                "(CONTINUE)\n" +
                "@SP\n" +
                "M=M+1";
    }
    public static String not() {
        return "@SP\n" +
                "M=M-1\n" +
                "A=M\n" +
                "M=!M\n" +
                "@SP\n" +
                "M=M+1";
    }
    public static String or() {
        return "@SP\n" +
                "M=M-1\n" +
                "A=M\n" +
                "D=M\n" +
                "@SP\n" +
                "M=M-1\n" +
                "A=M\n" +
                "M=M|D\n" +
                "@SP\n" +
                "M=M+1";
    }
    public static String and() {
        return "@SP\n" +
                "M=M-1\n" +
                "A=M\n" +
                "D=M\n" +
                "@SP\n" +
                "M=M-1\n" +
                "A=M\n" +
                "M=M&D\n" +
                "@SP\n" +
                "M=M+1";
    }
    public static String lt() {
        return "@SP\n" +
                "M=M-1\n" +
                "A=M\n" +
                "D=M\n" +
                "@SP\n" +
                "AM=M-1\n" +
                "D=M-D\n" +
                "@TRUE\n" +
                "D;JLT\n" +
                "@SP\n" +
                "A=M\n" +
                "M=0\n" +
                "@CONTINUE\n" +
                "0;JMP\n" +
                "(TRUE)\n" +
                "@SP\n" +
                "A=M\n" +
                "M=-1\n" +
                "(CONTINUE)\n" +
                "@SP\n" +
                "M=M";
    }
    public static String gt(){
        return "@SP\n" +
                "M=M-1\n" +
                "A=M\n" +
                "D=M\n" +
                "@SP\n" +
                "AM=M-1\n" +
                "D=M-D\n" +
                "@TRUE\n" +
                "D;JGT\n" +
                "@SP\n" +
                "A=M\n" +
                "M=0\n" +
                "@CONTINUE\n" +
                "0;JMP\n" +
                "(TRUE)\n" +
                "@SP\n" +
                "A=M\n" +
                "M=-1\n" +
                "(CONTINUE)\n" +
                "@SP\n" +
                "M=M+1";
    }
}
