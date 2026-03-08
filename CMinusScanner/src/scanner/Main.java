package scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        LexicalScanner scanner = new LexicalScanner("input.txt");

        Token token;

        while ((token = scanner.getNextToken()) != null) {
            System.out.println(token);
        }
    }
}

