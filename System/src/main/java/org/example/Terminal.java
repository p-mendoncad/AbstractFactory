package org.example;

public class Terminal {

    private IUpdate update;
    private IUpgrade upgrade;
    private IInstall install;

    public Terminal(IPackageManagerFactory factory) {
        this.update = factory.createUpdate();
        this.upgrade = factory.createUpgrade();
        this.install = factory.createInstall();
    }

    public String getUpdate() {
        return this.update.getCommand();
    }

    public String getUpgrade() {
        return this.upgrade.getCommand();
    }

    public String getInstall(String pkg) {
        return this.install.getCommand(pkg);
    }
}
