package org.example;

public class FedoraUpgrade implements IUpgrade {
    @Override
    public String getCommand() {
        return "sudo dnf upgrade -y";
    }
}
