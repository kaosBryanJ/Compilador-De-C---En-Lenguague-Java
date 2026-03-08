package scanner;

import java.io.*;

public class LexicalScanner {

    private BufferedReader reader;
    private int currentChar;

    public LexicalScanner(String fileName) throws IOException {
        reader = new BufferedReader(new FileReader(fileName));
        currentChar = reader.read();
    }

    private void advance() throws IOException {
        currentChar = reader.read();
    }

    public Token getNextToken() throws IOException {

        while (currentChar != -1) {

            char c = (char) currentChar;

            if (Character.isWhitespace(c)) {
                advance();
                continue;
            }

            if (Character.isDigit(c)) {
                return number();
            }

            if (Character.isLetter(c)) {
                return identifier();
            }

            switch (c) {
                case '+':
                case '-':
                case '*':
                case ';':
                case ',':
                case '(':
                case ')':
                case '{':
                case '}':
                    advance();
                    return new Token("SYMBOL", String.valueOf(c));
            }

            advance();
            return new Token("ERROR", String.valueOf(c));
        }

        return null;
    }

    private Token number() throws IOException {

        StringBuilder result = new StringBuilder();

        while (currentChar != -1 && Character.isDigit((char) currentChar)) {
            result.append((char) currentChar);
            advance();
        }

        return new Token("NUM", result.toString());
    }

    private Token identifier() throws IOException {

        StringBuilder result = new StringBuilder();

        while (currentChar != -1 &&
                Character.isLetterOrDigit((char) currentChar)) {

            result.append((char) currentChar);
            advance();
        }

        return new Token("ID", result.toString());
    }
}
