package org.example;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc =  new Scanner(System.in);

        System.out.print("Please enter a website URL: ");
        String website = sc.nextLine();

        String lowercase = website.toLowerCase();
        int firstDot = lowercase.indexOf('.');
        int lastDot = lowercase.lastIndexOf('.');

        String heading = lowercase.substring(0, firstDot);
        String company = lowercase.substring(firstDot + 1, lastDot);
        String extension = lowercase.substring(lastDot + 1);

        System.out.printf("\nWebsite: %s", lowercase);
        System.out.printf("\nHeading: %s", heading);
        System.out.printf("\nCompany: %s", company);
        System.out.printf("\nExtension: %s", extension);


    }
}
