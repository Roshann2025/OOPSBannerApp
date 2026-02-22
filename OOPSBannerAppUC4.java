public class OOPSBannerAppUC4 {
    public static void main(String[] args) {
        
        // 1. Construct each line of the "OOPS" banner using String.join()
        String line1 = String.join("   ", " OOOO ", " OOOO ", "PPPP  ", " SSSS ");
        String line2 = String.join("   ", "O    O", "O    O", "P   P ", "S     ");
        String line3 = String.join("   ", "O    O", "O    O", "PPPP  ", " SSS  ");
        String line4 = String.join("   ", "O    O", "O    O", "P     ", "    S ");
        String line5 = String.join("   ", " OOOO ", " OOOO ", "P     ", "SSSS  ");

        // 2. Store all banner lines in a centralized String array
        String[] banner = { line1, line2, line3, line4, line5 };

        System.out.println("Displaying OOPS Banner (UC4):");
        System.out.println("-----------------------------");

        // 3. Output traversal using an enhanced for-loop
        for (String bannerLine : banner) {
            System.out.println(bannerLine);
        }
    }
}
