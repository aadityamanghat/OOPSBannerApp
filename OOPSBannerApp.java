import java.util.HashMap;
import java.util.Map;

public class OOPSBannerApp {

    static class BannerCharacterArray {
        String[] pattern;

        BannerCharacterArray(String[] pattern) {
            this.pattern = pattern;
        }

        String[] getPattern() {
            return pattern;
        }
    }

    public static Map<Character, BannerCharacterArray> buildCharacterPatternMap() {

        Map<Character, BannerCharacterArray> map = new HashMap<>();

        map.put('O', new BannerCharacterArray(new String[]{
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        }));

        map.put('P', new BannerCharacterArray(new String[]{
                "*****  ",
                "*    * ",
                "*****  ",
                "*      ",
                "*      "
        }));

        map.put('S', new BannerCharacterArray(new String[]{
                " ***** ",
                "*      ",
                " ***** ",
                "      *",
                " ***** "
        }));

        return map;
    }

    public static void renderBanner(String message, Map<Character, BannerCharacterArray> map) {

        int height = 5;

        for (int row = 0; row < height; row++) {

            StringBuilder line = new StringBuilder();

            for (char ch : message.toCharArray()) {

                BannerCharacterArray pattern = map.get(ch);

                if (pattern != null) {
                    line.append(pattern.getPattern()[row]).append("  ");
                }
            }

            System.out.println(line.toString());
        }
    }

    public static void main(String[] args) {

        String message = "OOPS";

        Map<Character, BannerCharacterArray> patternMap = buildCharacterPatternMap();

        renderBanner(message, patternMap);
    }
}