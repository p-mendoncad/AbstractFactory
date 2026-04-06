package org.example;

public class ArchUpdate implements IUpdate {
    @Override
    public String getCommand() {
        return "sudo pacman -Sy";
    }
}
