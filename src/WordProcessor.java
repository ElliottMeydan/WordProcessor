import exceptions.*;

public class WordProcessor {
    String text, formatText = "";

    public String toUpperCase() {
        formatText = text.toUpperCase();
        return formatText;
    }

    public String toLowerCase() {
        formatText = text.toLowerCase();
        return formatText;
    }

    public String toSnakeCase() {
        formatText = text.toLowerCase();
        formatText = text.trim().replaceAll("\\s+", "_");
        return formatText;
    }

    public String toCamelCase() {
        String[] words = text.trim().toLowerCase().split("\s+");
        StringBuilder result = new StringBuilder(words[0]);
        for (int i = 1; i < words.length; i++) {
            result.append(words[i].substring(0, 1).toUpperCase()).append(words[i].substring(1));
        }
        formatText = result.toString();
        return formatText;
    }


    public String toPascalCase() {
        String[] words = text.trim().toLowerCase().split("\s+");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            result.append(
                    word.substring(0, 1).toUpperCase() + word.substring(1)
            );
        }
        formatText = result.toString();
        return formatText;
    }


    public String toKebabCase() {
        formatText = text.toLowerCase();
        formatText = text.trim().replaceAll("\s+", "-");
        return formatText;
    }


    public String toTitleCase() {
        String[] words = text.trim().toLowerCase().split("\s+");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            result.append(
                    word.substring(0, 1).toUpperCase() + word.substring(1) + " "
            );
        }
        formatText = result.toString();
        return formatText;
    }

    public void setText(String textInput) throws StringFormatException {
    text = InputValidator.validateText(textInput);
    formatText = InputValidator.validateText(textInput);
}

    public String getText() {
        return text;
    }

    public String getFormatText () {
        return formatText;
    }
}
