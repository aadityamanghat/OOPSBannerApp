/**
 * OOPSBannerApp - UC2
 *
 * Prints "OOPS" in a banner format using * and spaces.
 * Each character is represented in 7 lines and width 9.
 * 
 * @author YourName
 * @version 1.1
 */
public class OOPSBannerApp {

    public static void main(String[] args) {

        String O = 
            "*********\n" +
            "*       *\n" +
            "*       *\n" +
            "*       *\n" +
            "*       *\n" +
            "*       *\n" +
            "*********";

        String P = 
            "*********\n" +
            "*       *\n" +
            "*       *\n" +
            "*********\n" +
            "*\n" +
            "*\n" +
            "*";

        String S = 
            "*********\n" +
            "*\n" +
            "*\n" +
            "*********\n" +
            "        *\n" +
            "        *\n" +
            "*********";

        // Combine letters with spacing
        String bannerLine1 = "*********   *********   *********   *********";
        String bannerLine2 = "*       *   *       *   *       *   *       *";
        String bannerLine3 = "*       *   *       *   *       *   *       *";
        String bannerLine4 = "*       *   *       *   *********   *********";
        String bannerLine5 = "*       *   *       *   *           *       *";
        String bannerLine6 = "*       *   *       *   *           *       *";
        String bannerLine7 = "*********   *********   *           *********";

        System.out.println(bannerLine1);
        System.out.println(bannerLine2);
        System.out.println(bannerLine3);
        System.out.println(bannerLine4);
        System.out.println(bannerLine5);
        System.out.println(bannerLine6);
        System.out.println(bannerLine7);

    }
}