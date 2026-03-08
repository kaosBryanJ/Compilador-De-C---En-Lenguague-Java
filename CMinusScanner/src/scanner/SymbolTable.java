import java.util.*;

public class SymbolTable {

    private List<String> symbols = new ArrayList<>();

    public SymbolTable() {

        // keywords iniciales
        symbols.add("if");
        symbols.add("else");
        symbols.add("void");
        symbols.add("int");
        symbols.add("while");
        symbols.add("break");
        symbols.add("switch");
        symbols.add("default");
        symbols.add("case");
        symbols.add("return");
        symbols.add("endif");
    }

    public void add(String id) {
        if (!symbols.contains(id)) {
            symbols.add(id);
        }
    }

    public List<String> getSymbols() {
        return symbols;
    }
}
