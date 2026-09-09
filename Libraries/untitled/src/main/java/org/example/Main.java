package org.example;

import org.smooks.Smooks;
import org.smooks.api.ExecutionContext;
import org.smooks.io.payload.StringSource;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {

        // ✅ Example 1: Pure file path usage (recommended for RC2)
        String filePath = "D:/javaWorkspace/Libraries/untitled/src/main/resources/input.txt";
//        convertEdifactFileToDat(filePath);

        // ✅ Example 2: (Optional) You have string data → write to temp file → process file

        String edifactContent = "UNA:+.? '\n" +
                                "UNB+UNOC:3+SENDERID+RECEIVERID+250515:1200+000000001'\n" +
                                "UNH+1+INVOIC:D:97A:UN'\n" +
                                "BGM+380+INV123456+9'\n" +
                                "DTM+137:20250515:102'\n" +
                                "NAD+BY+123456789::16++John Doe Company'\n" +
                                "UNT+6+1'\n" +
                                "UNZ+1+000000001'";
        convertEdifactStringViaTempFile(edifactContent);

    }

    // ✅ Primary method: File to file conversion (only safe way on RC2)
    public static void convertEdifactFileToDat(String filePath) throws Exception {
        try (InputStream smooksStream = Main.class.getResourceAsStream("/smooks-config.xml")) {
            if (smooksStream == null)
                throw new FileNotFoundException("smooks-config.xml not found in classpath");

            Smooks smooks = new Smooks(smooksStream);

            try (FileInputStream inputStream = new FileInputStream(filePath);
                 StringWriter writer = new StringWriter()) {

                smooks.filterSource(new StreamSource(inputStream), new StreamResult(writer));
                Files.writeString(Path.of("output.dat"), writer.toString(), StandardCharsets.UTF_8);
            } finally {
                smooks.close();
            }
        }
    }

    // ✅ Optional helper: for string content → write to temp file → convert
    public static void convertEdifactStringViaTempFile(String edifactText) throws Exception {
        Path tempFile = Files.createTempFile("edifact", ".txt");
        Files.writeString(tempFile, edifactText, StandardCharsets.UTF_8);

        convertEdifactFileToDat(tempFile.toString());

        // Optional: delete temp file afterwards
        Files.deleteIfExists(tempFile);
    }
}