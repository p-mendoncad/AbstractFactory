package org.example;

public class FedoraUpdate implements IUpdate {
    @Override
    public String getCommand() {
        return "sudo dnf check-update";
    }
}
