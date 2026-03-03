public class OOPSBannerUC7 {

    private static class CharacterPatternMap {

        private final char character;
        private final String[] pattern;

        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    public static StringBuilder[] initializeBannerLines(int height) {
        StringBuilder[] bannerLines = new StringBuilder[height];
        for (int i = 0; i < height; i++) {
            bannerLines[i] = new StringBuilder();
        }
        return bannerLines;
    }

    public static void appendCharacterPattern(StringBuilder[] bannerLines, CharacterPatternMap patternMap) {
        String[] pattern = patternMap.getPattern();
        for (int i = 0; i < bannerLines.length; i++) {
            bannerLines[i].append(pattern[i]).append("  ");
        }
    }

    public static void printBanner(StringBuilder[] bannerLines) {
        for (StringBuilder line : bannerLines) {
            System.out.println(line.toString());
        }
    }

    public static void main(String[] args) {

        String[] oPattern = {
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        };

        String[] pPattern = {
                " ***** ",
                "*     *",
                "*     *",
                " ***** ",
                "*      ",
                "*      ",
                "*      "
        };

        String[] sPattern = {
                " ***** ",
                "*      ",
                "*      ",
                " ***** ",
                "      *",
                "      *",
                " ***** "
        };

        CharacterPatternMap charO1 = new CharacterPatternMap('O', oPattern);
        CharacterPatternMap charO2 = new CharacterPatternMap('O', oPattern);
        CharacterPatternMap charP = new CharacterPatternMap('P', pPattern);
        CharacterPatternMap charS = new CharacterPatternMap('S', sPattern);

        CharacterPatternMap[] word = {charO1, charO2, charP, charS};

        StringBuilder[] bannerLines = initializeBannerLines(7);

        for (CharacterPatternMap character : word) {
            appendCharacterPattern(bannerLines, character);
        }

        printBanner(bannerLines);
    }
}