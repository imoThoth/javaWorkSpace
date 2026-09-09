package org.example;

import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

            ProcessBuilder pb = new ProcessBuilder( "cmd",
                    "/c",
                    "start",
                    "",
                    "C:\\ProgramData\\Microsoft\\Windows\\Start Menu\\Programs\\Notepad++.lnk");

            ProcessBuilder pbEXE = new ProcessBuilder( "C:\\Program Files (x86)\\Notepad++\\notepad++.exe\"");
            Process process = pbEXE.start();
            System.out.println("IntelliJ IDEA started");

        }
    }
