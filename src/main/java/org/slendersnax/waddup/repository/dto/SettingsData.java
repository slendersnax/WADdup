package org.slendersnax.waddup.repository.dto;

import org.slendersnax.waddup.model.Settings;

/** JSON representation of the persisted application settings. */
public class SettingsData {
    private String wadDirectory;
    private Integer preferredWidth;
    private Integer preferredHeight;
    private Integer fontSize;
    private Boolean usePortable;
    private Boolean useWine;
    private Boolean useWinePrefix;
    private Boolean useGamemode;
    private String portableExecutable;
    private String windowsExecutable;
    private String wineExecutable;
    private String winePrefix;

    public SettingsData() {}

    public SettingsData(Settings settings) {
        wadDirectory = settings.getWadDirectory();
        preferredWidth = settings.getPreferredWidth();
        preferredHeight = settings.getPreferredHeight();
        fontSize = settings.getFontSize();
        usePortable = settings.isUsePortable();
        useWine = settings.isUseWine();
        useWinePrefix = settings.isUseWinePrefix();
        useGamemode = settings.isUseGamemode();
        portableExecutable = settings.getPortableExecutable();
        windowsExecutable = settings.getWindowsExecutable();
        wineExecutable = settings.getWineExecutable();
        winePrefix = settings.getWinePrefix();
    }

    public Settings toSettings() {
        Settings settings = new Settings();

        if (wadDirectory != null) { settings.setWadDirectory(wadDirectory); }
        if (preferredWidth != null) { settings.setPreferredWidth(preferredWidth); }
        if (preferredHeight != null) { settings.setPreferredHeight(preferredHeight); }
        if (fontSize != null) { settings.setFontSize(fontSize); }
        if (usePortable != null) { settings.setUsePortable(usePortable); }
        if (useWine != null) { settings.setUseWine(useWine); }
        if (useWinePrefix != null) { settings.setUseWinePrefix(useWinePrefix); }
        if (useGamemode != null) { settings.setUseGamemode(useGamemode); }
        if (portableExecutable != null) { settings.setPortableExecutable(portableExecutable); }
        if (windowsExecutable != null) { settings.setWindowsExecutable(windowsExecutable); }
        if (wineExecutable != null) { settings.setWineExecutable(wineExecutable); }
        if (winePrefix != null) { settings.setWinePrefix(winePrefix); }

        return settings;
    }
}
