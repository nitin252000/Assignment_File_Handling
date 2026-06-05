package com.assignment;

import com.assignment.service.VisaProcessor;

public class Main {

    public static void main(String[] args) {

        try {

            VisaProcessor processor =
                    new VisaProcessor();

            processor.process(
                    "visa.txt",
                    "visa.csv");

            System.out.println(
                    "CSV file generated successfully.");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}