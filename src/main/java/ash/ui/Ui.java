package ash.ui;

/**
 * Represents the UI elements for displaying messages with indentation and borders.
 */
public class Ui {
    private final String border = "     ____________________________________________________________\n";
    private final String Indent = "     ";

    /**
     * Gets the indentation string.
     *
     * @return the indentation string
     */
   String getIndent(){
       return Indent;
   }

    /**
     * Gets the border string.
     *
     * @return the border string
     */
   String getBorder(){
       return border;
   }
}
