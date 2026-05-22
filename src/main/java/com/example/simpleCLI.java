package com.example;

import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

@Command(name = "company")
public class simpleCLI implements Runnable {

    @Option(names = {"-n", "--name"}, required = true)
    String name;

    @Override
    public void run() {
        System.out.println(name);
    }

    public static void main(String[] args) {
        System.exit(new CommandLine(new simpleCLI()).execute(args));
    }
}