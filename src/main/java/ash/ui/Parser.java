package ash.ui;

public class Parser {
    public String parseToDo(String input){
        return input.substring(5);
    }

    public String[] parseDeadline(String input) {
        return input.substring(9).split("/", 2);
    }

    public String[] parseEvent(String input) {
        return input.substring(6).split("/", 3);
    }

    public String parseFindKeyword(String input) {
        return input.substring(5);
    }
}
