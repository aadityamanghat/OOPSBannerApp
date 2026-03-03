public class OOPSBannerUC4 {

    public static void main(String[] args) {

        System.out.println("OOPS Banner App - UC4");
        System.out.println();

        
        String[] banner = new String[7];

        
        banner[0] = String.join(" ",
                "*********",
                "*********",
                "*********",
                " ********");

        banner[1] = String.join(" ",
                "**     **",
                "**     **",
                "**     **",
                "**      ");

        banner[2] = String.join(" ",
                "**     **",
                "**     **",
                "**     **",
                "**      ");

        banner[3] = String.join(" ",
                "**     **",
                "**     **",
                "*********",
                " ********");

        banner[4] = String.join(" ",
                "**     **",
                "**     **",
                "**      ",
                "       **");

        banner[5] = String.join(" ",
                "**     **",
                "**     **",
                "**      ",
                "       **");

        banner[6] = String.join(" ",
                "*********",
                "*********",
                "**      ",
                "******** ");

        
        for (String line : banner) {
            System.out.println(line);
        }
    }
}