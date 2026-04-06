package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TerminalTest {

    // --- TESTES DEBIAN 13 (APT) ---

    @Test
    void shouldReturnUpdateDebian() {
        IPackageManagerFactory factory = new DebianFactory();
        Terminal terminal = new Terminal(factory);
        assertEquals("sudo apt update", terminal.getUpdate());
    }

    @Test
    void shouldReturnUpgradeDebian() {
        IPackageManagerFactory factory = new DebianFactory();
        Terminal terminal = new Terminal(factory);
        assertEquals("sudo apt upgrade -y", terminal.getUpgrade());
    }

    @Test
    void shouldReturnInstallDebian() {
        IPackageManagerFactory factory = new DebianFactory();
        Terminal terminal = new Terminal(factory);
        assertEquals("sudo apt install vim -y", terminal.getInstall("vim"));
    }

    // --- TESTES ARCH (PACMAN) ---

    @Test
    void shouldReturnUpdateArch() {
        IPackageManagerFactory factory = new ArchFactory();
        Terminal terminal = new Terminal(factory);
        assertEquals("sudo pacman -Sy", terminal.getUpdate());
    }

    @Test
    void shouldReturnUpgradeArch() {
        IPackageManagerFactory factory = new ArchFactory();
        Terminal terminal = new Terminal(factory);
        assertEquals("sudo pacman -Su --noconfirm", terminal.getUpgrade());
    }

    @Test
    void shouldReturnInstallArch() {
        IPackageManagerFactory factory = new ArchFactory();
        Terminal terminal = new Terminal(factory);
        assertEquals("sudo pacman -S vim --noconfirm", terminal.getInstall("vim"));
    }

    // --- TESTES FEDORA (DNF) ---

    @Test
    void shouldReturnUpdateFedora() {
        IPackageManagerFactory factory = new FedoraFactory();
        Terminal terminal = new Terminal(factory);
        assertEquals("sudo dnf check-update", terminal.getUpdate());
    }

    @Test
    void shouldReturnUpgradeFedora() {
        IPackageManagerFactory factory = new FedoraFactory();
        Terminal terminal = new Terminal(factory);
        assertEquals("sudo dnf upgrade -y", terminal.getUpgrade());
    }

    @Test
    void shouldReturnInstallFedora() {
        IPackageManagerFactory factory = new FedoraFactory();
        Terminal terminal = new Terminal(factory);
        assertEquals("sudo dnf install vim -y", terminal.getInstall("vim"));
    }
}