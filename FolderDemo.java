public class FolderDemo {
    public static void explore(String folder, int depth) {
        System.out.println("  ".repeat(depth) + "📁 " + folder);
        if (depth == 2) { // Base case
            System.out.println("  ".repeat(depth) + "  (Reached max depth)");
            return;
        }//ends pur base cade if depth == 1
        System.out.println("  ".repeat(depth) + "→ Going deeper into " + folder + "/A");
        explore(folder + "/A", depth + 1);
        System.out.println("  ".repeat(depth) + "→ Going deeper into " + folder + "/B");
        explore(folder + "/B", depth + 1);
        System.out.println("  ".repeat(depth) + "← Returning from " + folder);
    }//ends our explore method

    public static void main(String[] args) {
        explore("root", 0);
    }// ends our main method/driver
}//Ends our FolderDemo class