package org.example;

public class ArchFactory implements IPackageManagerFactory{
    @Override
    public IUpdate createUpdate() {
        return new ArchUpdate();
    }

    @Override
    public IUpgrade createUpgrade() {
        return new ArchUpgrade();
    }

    @Override
    public IInstall createInstall() {
        return new ArchInstall();
    }
}
