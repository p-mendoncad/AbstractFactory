package org.example;

public class ArchInstall implements IInstall {

    @Override
    public String getCommand(String pkg) {
        return "sudo pacman -S " + pkg + " --noconfirm";
    }
}
