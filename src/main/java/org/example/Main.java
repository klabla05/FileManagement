package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        FileManagement fileManagement = new  FileManagement();
        fileManagement.listFilesInDirectory("/Users/klaud/Downloads");
        fileManagement.sortFilesInDirectory("/Users/klaud/Downloads");

    }
}
