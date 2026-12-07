package lab.memoria;

public class StringPoolLab {

    public static void main(String[] args) {
        String literal = "Transportadora X";
        String outroLiteral = "Transportadora X";
        String nova = new String(literal);
        String internada = nova.intern();

        System.out.println("literal == outro literal: " + (literal == outroLiteral));
        System.out.println("literal == nova String: " + (literal == nova));
        System.out.println("literal.equals(nova String): " + literal.equals(nova));
        System.out.println("literal == nova String.intern(): " + (literal == internada));
    }
}
