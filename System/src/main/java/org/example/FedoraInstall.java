package org.example;

public class FedoraInstall implements IInstall {
    @Override
    public String getCommand(String pkg) {
        return "sudo dnf install " + pkg + " -y";
    }
}
