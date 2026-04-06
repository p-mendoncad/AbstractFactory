package org.example;

public class DebianInstall implements IInstall{
    public String getCommand(String pkg) {
        return "sudo apt install " + pkg + " -y";
    }
}
