package org.example;

public interface IPackageManagerFactory {
    IUpdate createUpdate();
    IUpgrade createUpgrade();
    IInstall createInstall();
}
