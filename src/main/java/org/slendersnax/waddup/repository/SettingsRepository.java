package org.slendersnax.waddup.repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import org.slendersnax.waddup.exception.RepositoryException;
import org.slendersnax.waddup.infrastructure.AppDirectories;
import org.slendersnax.waddup.model.Settings;
import org.slendersnax.waddup.repository.dto.SettingsData;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class SettingsRepository {
    private final Path settingsJsonFile;
    private final Path legacySettingsFile;
    private final Gson gson;

    public SettingsRepository() throws RepositoryException {
        settingsJsonFile = AppDirectories.getSettingsJsonFile();
        legacySettingsFile = AppDirectories.getSettingsFile();
        gson = new GsonBuilder().setPrettyPrinting().create();

        try {
            Files.createDirectories(settingsJsonFile.getParent());
        }
        catch (IOException ex) {
            throw new RepositoryException("Failed to initialise the settings repository.");
        }
    }

    public Settings load() {
        if (Files.exists(settingsJsonFile)) {
            return loadJson();
        }

        Settings settings = Files.exists(legacySettingsFile)
                ? loadLegacyXml()
                : new Settings();
        save(settings);
        return settings;
    }

    public void save(Settings settings) {
        SettingsData data = new SettingsData(settings);

        try (Writer writer = Files.newBufferedWriter(settingsJsonFile, StandardCharsets.UTF_8)) {
            gson.toJson(data, writer);
        }
        catch (IOException ex) {
            throw new RuntimeException("Failed to save settings to JSON.", ex);
        }
    }

    private Settings loadJson() {
        try (Reader reader = Files.newBufferedReader(settingsJsonFile, StandardCharsets.UTF_8)) {
            SettingsData data = gson.fromJson(reader, SettingsData.class);
            if (data == null) {
                throw new IllegalStateException("Settings JSON file is empty.");
            }
            return data.toSettings();
        }
        catch (IOException | JsonParseException ex) {
            throw new RuntimeException("Failed to load settings from JSON.", ex);
        }
    }

    private Settings loadLegacyXml() {
        Settings settings = new Settings();
        Properties settingsProps = new Properties();

        try (InputStream input = Files.newInputStream(legacySettingsFile)) {
            settingsProps.loadFromXML(input);

            settings.setWadDirectory(settingsProps.getProperty(Settings.WAD_DIRECTORY, settings.getWadDirectory()));

            settings.setPreferredWidth(intProperty(settingsProps, Settings.PREF_WIDTH, settings.getPreferredWidth()));
            settings.setPreferredHeight(intProperty(settingsProps, Settings.PREF_HEIGHT, settings.getPreferredHeight()));
            settings.setFontSize(intProperty(settingsProps, Settings.FONT_SIZE, settings.getFontSize()));

            settings.setUsePortable(booleanProperty(settingsProps, Settings.NIX_USE_PORTABLE, settings.isUsePortable()));
            settings.setUseWine(booleanProperty(settingsProps, Settings.NIX_USE_WINE, settings.isUseWine()));
            settings.setUseWinePrefix(booleanProperty(settingsProps, Settings.NIX_USE_WINE_PREFIX, settings.isUseWinePrefix()));
            settings.setUseGamemode(booleanProperty(settingsProps, Settings.NIX_USE_GAMEMODE, settings.isUseGamemode()));

            settings.setPortableExecutable(settingsProps.getProperty(Settings.NIX_PORTABLE_EXE, settings.getPortableExecutable()));
            settings.setWindowsExecutable(settingsProps.getProperty(Settings.WIN_EXE, settings.getWindowsExecutable()));
            settings.setWineExecutable(settingsProps.getProperty(Settings.NIX_WIN_EXE, settings.getWineExecutable()));
            settings.setWinePrefix(settingsProps.getProperty(Settings.WINE_PREFIX, settings.getWinePrefix()));
        }
        catch (IOException ex) {
            throw new RuntimeException("Failed to migrate legacy settings XML.", ex);
        }

        return settings;
    }

    private Integer intProperty(Properties props, String key, Integer defaultValue) {
        String value = props.getProperty(key, defaultValue.toString());

        try {
            return Integer.parseInt(value);
        }
        catch (NumberFormatException ex) {
            return defaultValue;
        }
    }

    private Boolean booleanProperty(Properties props, String key, Boolean defaultValue) {
        String value = props.getProperty(key, defaultValue.toString().toLowerCase());
        return Boolean.parseBoolean(value);
    }
}
