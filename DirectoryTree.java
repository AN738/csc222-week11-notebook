// DirectoryTree.java
// Demonstrates recursion with nested folders and files.

import java.io.File;

public class DirectoryTree {

    /**
     * Prints the structure of a directory.
     * @param folder  the starting folder
     * @param indent  indentation used for visual nesting
     */
    public static void printTree(File folder, String indent) {
        // Base case: if folder doesn't exist, stop.
        if (!folder.exists()) {
            System.out.println(indent + "[Missing] " + folder.getName());
            return;
        } //ends our if !folder exists

        // Print current file or folder name
        if (folder.isDirectory()) {
            System.out.println(indent + "[DIR] " + folder.getName());
            // Recursive case: call printTree for each subfile/subfolder
            File[] contents = folder.listFiles();
            if (contents != null) {
                for (File item : contents) {
                    printTree(item, indent + "   ");  // recursive call
                }//ends for loop
            }//ends our if contents != null
        }  //ends our if folder is a directory


        else {
            // Base case: regular file (no recursion)
            System.out.println(indent + "File: " + folder.getName());
        }//ends our else
    }//ends our prinTree method

    public static void main(String[] args) {
        // Start from the current working directory
        File start = new File("C:\\csc222fall25");
        System.out.println("here is what is in our start: " + start);
        printTree(start, "");
    }//ends our main method/driver
}//ends our DirectoryTree class