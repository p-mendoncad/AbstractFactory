package org.example;

public class ArchUpgrade implements IUpgrade {
    @Override
    public String getCommand() {
        return "sudo pacman -Su --noconfirm";
    }
}
