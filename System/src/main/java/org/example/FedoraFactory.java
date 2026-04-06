package org.example;

public class FedoraFactory implements IPackageManagerFactory{
    @Override
    public IUpdate createUpdate() {
        return new FedoraUpdate();
    }

    @Override
    public IUpgrade createUpgrade() {
        return new FedoraUpgrade();
    }

    @Override
    public IInstall createInstall() {
        return new FedoraInstall();
    }
}
