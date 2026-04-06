package org.example;

public class DebianUpdate implements IUpdate{
    public String getCommand() {
        return "sudo apt update";
    }
}
