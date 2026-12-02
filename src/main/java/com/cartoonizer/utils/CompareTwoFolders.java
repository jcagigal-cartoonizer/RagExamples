package com.cartoonizer.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * Created by Taxitronic (jcagigal)
 */
public class CompareTwoFolders {

    public static void main(String[] args) {
        String path1 = "/Cagi/Portfolio/Compose/ActivityToTestAgent/app/src/main/java/com/";
        String path2 = "/Cagi/Portfolio/RagUtils/OpenAiCustomAssistant/CustomAssistant/src/main/resources/output/app/src/main/java/com/";
        System.out.println("Comparar 1 amb 2");
        fitxersProcessats = 0;
        fitxersInexistents = 0;
        fitxersAmbDiferencies = 0;
        totalLiniesDiferents = 0;
        compararFitxers(path1, path2);
        System.out.println("\n\nPROCESSATS = " + fitxersProcessats + " INEXISTENTS = " + fitxersInexistents + " AMB DIFERENCIES = " + fitxersAmbDiferencies + " mapLiniesDiferents = " + mapLiniesDiferents.size() +  " totalLiniesDiferents = " + totalLiniesDiferents);
        for (Map.Entry<String, HashMap<String, String>> entry : mapLiniesDiferents.entrySet()) {
            HashMap<String, String> difer = entry.getValue();
            System.out.println("----- " + entry.getKey() + " lin diferents = " + difer.size());
            for (Map.Entry<String, String> entry1 : difer.entrySet()) {
                System.out.println("     OLD " + entry1.getKey() + "\n     NEW " + entry1.getValue());
            }
        }
//        fitxersProcessats = 0;
//        fitxersInexistents = 0;
//        fitxersAmbDiferencies = 0;
//        System.out.println("Comparar 2 amb 1");
//        compararFitxers(path2, path1);
    }
    public static int fitxersProcessats = 0;
    public static int fitxersInexistents = 0;
    public static int fitxersAmbDiferencies = 0;
    public static int totalLiniesDiferents = 0;
    public static HashMap<String, HashMap<String, String>> mapLiniesDiferents = new HashMap<>();

    public static void compararFitxers(String originalPath, String destinationPath) {
        System.out.println("COMPARANT " + originalPath + " AMB " + destinationPath);
        processarFitxer(originalPath, originalPath, destinationPath);
    }

    private static void processarFitxer(String fitxerProcessat, String originalFolder, String destinationFolder) {
        File processat = new File(fitxerProcessat);
//        System.out.println("PROCESSANT " + processat.getAbsolutePath());
        if (processat.isFile()) {
            if (!processat.getAbsolutePath().contains(".DS_Store")) {
                fitxersProcessats++;
                compararFitxer(processat, originalFolder, destinationFolder);
            }
        } else {
            compararCarpeta(processat, originalFolder, destinationFolder);
        }
    }

    private static void compararFitxer(File processat, String originalFolder, String destinationFolder) {
        File desti = new File(processat.getAbsolutePath().replaceAll(originalFolder, destinationFolder));
//        System.out.println("=== COMPARANT fitxer " + processat.getAbsolutePath() + " AMB " + desti.getAbsolutePath());
        HashMap<Integer, String> mapOne = new HashMap<>();
        HashMap<Integer, String> mapTwo = new HashMap<>();
        try {
            BufferedReader readerOne = new BufferedReader(new FileReader(processat));
            String linia = null;
            Integer numLinia = 0;
            while ((linia = readerOne.readLine()) != null) {
                numLinia++;
                mapOne.put(numLinia, linia.trim());
            }
            if (desti.exists()) {
                BufferedReader readerTwo = new BufferedReader(new FileReader(desti));
                linia = null;
                numLinia = 0;
                while ((linia = readerTwo.readLine()) != null) {
                    numLinia++;
                    mapTwo.put(numLinia, linia.trim());
                }
            } else {
                System.out.println("INEXISTENT -> " + desti.getAbsolutePath());
            }
            if (mapOne.size() != mapTwo.size()) {
                if (mapTwo.size() == 0) {
                    fitxersInexistents++;
//                    System.out.println("*** DESPRES CARREGAR FITXERS " + desti.getAbsolutePath() + " NO EXISTEIX ");
                } else {
//                    System.out.println("=== DESPRES CARREGAR FITXERS " + processat.getAbsolutePath() + " with " + mapOne.size() + " lines; " + desti.getName() + " with " + mapTwo.size());
                }
            } else {
//                    System.out.println("=== BUSCANT LINIES DIFERENTS a " + processat.getAbsolutePath());
                int liniesDiferents = 0;
                for (Map.Entry<Integer, String> entry : mapOne.entrySet()) {
                    String ori = entry.getValue();
                    String dest = mapTwo.get(entry.getKey());
                    if (!ori.equals(dest) && !ori.contains("//  source: src/main/java")) {
//                        System.out.println("DIFERENT " + ori);
                        HashMap<String, String> difer = mapLiniesDiferents.get(processat.getAbsolutePath());
                        if (difer == null) {
                            difer = new HashMap<>();
                        }
                        difer.put(ori, dest);
                        mapLiniesDiferents.put(processat.getAbsolutePath(), difer);
                        totalLiniesDiferents++;
                        liniesDiferents++;
                    }
                }
                if (liniesDiferents > 0) {
//                    System.out.println("****** " + liniesDiferents + " linies diferents a " + processat.getName());
                    fitxersAmbDiferencies++;
                }
            }

        } catch (Exception e) {
            System.out.println("EXCEPTION in " + processat.getName() + ": " + e);
        }

    }

    private static void compararCarpeta(File processat, String originalFolder, String destinationFolder) {
//        System.out.println("COMPARANT carpeta " + processat.getAbsolutePath() + " AMB " + destinationFolder);
        File[] fitxers = processat.listFiles();
        for (int i = 0; fitxers != null && i < fitxers.length; i++) {
            File fitxer = fitxers[i];
            processarFitxer(fitxer.getAbsolutePath(), originalFolder, destinationFolder);
        }
    }
}
