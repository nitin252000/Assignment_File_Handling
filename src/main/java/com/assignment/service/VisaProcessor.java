package com.assignment.service;


import com.assignment.util.EmailValidator;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class VisaProcessor {

    public void process(String inputFile, String outputFile)
            throws IOException {

        List<String> lines = Files.readAllLines(Paths.get(inputFile));

        List<String> result = new ArrayList<>();

        result.add("Name,Category");

        for(String line : lines){

            String[] arr = line.split(",");

            if(arr.length < 4)
                continue;

            String name = arr[0].trim();

            String email = arr[arr.length-1].trim();

            String ageStr = arr[1].trim();

            StringBuilder addressBuilder =
                    new StringBuilder();

            for(int i=2;i<arr.length-1;i++){
                addressBuilder.append(arr[i]).append(" ");
            }

            String address =
                    addressBuilder.toString().trim();

            if(ageStr.isEmpty())
                continue;

            if(address.isEmpty())
                continue;

            if(!address.toLowerCase().contains("india"))
                continue;

            if(!EmailValidator.isValid(email))
                continue;

            int age = Integer.parseInt(ageStr);

            String category =
                    age >= 18 ? "Adult" : "Kid";

            result.add(name + "," + category);
        }

        Files.write(Paths.get(outputFile), result);
    }
}
