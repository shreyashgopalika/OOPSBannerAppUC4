public class OOPSBannerAppUC4 {

    public static void main(String[] args) {

        String[] bannerLines = {

            String.join("  ",
                    " OOOO ",
                    " OOOO ",
                    " PPPP ",
                    " SSSS "),

            String.join("  ",
                    "O    O",
                    "O    O",
                    "P   P ",
                    "S     "),

            String.join("  ",
                    "O    O",
                    "O    O",
                    "PPPP  ",
                    " SSSS "),

            String.join("  ",
                    "O    O",
                    "O    O",
                    "P     ",
                    "     S"),

            String.join("  ",
                    " OOOO ",
                    " OOOO ",
                    "P     ",
                    " SSSS ")
        };

        // Loop to print banner
        for (String line : bannerLines) {
            System.out.println(line);
        }
    }
}
