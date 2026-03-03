public class OOPSBannerUC6 {

    public static void main(String[] args) {

        System.out.println("OOPS Banner App - UC6");
        System.out.println();

        String[] oPattern = getOPattern();
        String[] pPattern = getPPattern();
        String[] sPattern = getSPattern();

        String[] banner = new String[7];

        for (int i = 0; i < 7; i++) {
            banner[i] = String.join(" ",
                    oPattern[i],
                    oPattern[i],
                    pPattern[i],
                    sPattern[i]);
        }

        for (String line : banner) {
            System.out.println(line);
        }
    }

    static String[] getOPattern() {
        return new String[]{
                "*********",
                "**     **",
                "**     **",
                "**     **",
                "**     **",
                "**     **",
                "*********"
        };
    }

    static String[] getPPattern() {
        return new String[]{
                "*********",
                "**     **",
                "**     **",
                "*********",
                "**      ",
                "**      ",
                "**      "
        };
    }

    static String[] getSPattern() {
        return new String[]{
                " ********",
                "**      ",
                "**      ",
                " ********",
                "       **",
                "       **",
                "******** "
        };
    }
}