package org.vishal;

import org.vishal.document.DocumentEditor;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean continueChat = true;
        DocumentEditor editor = new DocumentEditor();
        while(continueChat) {
            System.out.println("Press 1 for Text and 2 for Image");
            int textType = sc.nextInt();
            sc.nextLine();
            switch(textType) {
                case 1 :
                    System.out.println("ENter the data");
                    String data = sc.nextLine();
                    editor.addText(data);
                    break;

                case 2:
                    System.out.println("Give the path");
                    String path = sc.nextLine();
                    editor.addText(path);
                    break;

                default:
                    System.out.println("Wrong input");
                    break;

            }
            System.out.println("DO you wish to continue, if yes press y or press n");
            char check = sc.next().charAt(0);
            if (check == 'Y' || check == 'y') {
                continueChat = true;
            } else {
                continueChat = false;
            }
        }
        editor.saveToFile("document.txt");
        System.out.println("Document saved successfully!");
        sc.close();
    }
}
