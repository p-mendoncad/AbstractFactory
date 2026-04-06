package org.example;

public class DebianFactory implements IPackageManagerFactory{
    @Override
    public IUpdate createUpdate() {
        return new DebianUpdate();
    }

    @Override
    public IUpgrade createUpgrade() {
        return new DebianUpgrade();
    }

    @Override
    public IInstall createInstall() {
        return new DebianInstall();
    }
}
