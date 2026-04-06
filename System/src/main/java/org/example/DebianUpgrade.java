package org.example;

public class DebianUpgrade implements IUpgrade{
    public String getCommand() {
        return "sudo apt upgrade -y";
    }
}
