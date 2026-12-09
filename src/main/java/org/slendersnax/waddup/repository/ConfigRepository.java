package org.slendersnax.waddup.repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import org.slendersnax.waddup.exception.RepositoryException;
import org.slendersnax.waddup.infrastructure.AppDirectories;
import org.slendersnax.waddup.model.Config;
import org.slendersnax.waddup.model.WADModel;
import org.slendersnax.waddup.model.WADSession;
import org.slendersnax.waddup.repository.dto.ConfigsData;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Properties;

public class ConfigRepository {
    private static final String ITEM_SEPARATOR = ";;";

    private final Path configsJsonFile;
    private final Path legacyConfigsFile;
    private final Gson gson;

    public ConfigRepository() throws RepositoryException {
        configsJsonFile = AppDirectories.getConfigsJsonFile();
        legacyConfigsFile = AppDirectories.getConfigsFile();
        gson = new GsonBuilder().setPrettyPrinting().create();

        try {
            Files.createDirectories(configsJsonFile.getParent());
        }
        catch (IOException ex) {
            throw new RepositoryException("Failed to initialise the configs repository.");
        }
    }

    public List<Config> load() {
        if (Files.exists(configsJsonFile)) {
            return sortConfigs(loadJson());
        }

        List<Config> configs = Files.exists(legacyConfigsFile)
                ? loadLegacyXml()
                : new ArrayList<>();
        save(configs);
        return sortConfigs(configs);
    }

    public void save(List<Config> configs) {
        ConfigsData data = new ConfigsData(configs);

        try (Writer writer = Files.newBufferedWriter(configsJsonFile, StandardCharsets.UTF_8)) {
            gson.toJson(data, writer);
        }
        catch (IOException ex) {
            throw new RuntimeException("Failed to save configs to JSON.", ex);
        }
    }

    private List<Config> loadJson() {
        try (Reader reader = Files.newBufferedReader(configsJsonFile, StandardCharsets.UTF_8)) {
            ConfigsData data = gson.fromJson(reader, ConfigsData.class);
            if (data == null) {
                throw new IllegalStateException("Configs JSON file is empty.");
            }
            return data.toConfigs();
        }
        catch (IOException | JsonParseException ex) {
            throw new RuntimeException("Failed to load configs from JSON.", ex);
        }
    }

    private List<Config> loadLegacyXml() {
        List<Config> configs = new ArrayList<>();
        Properties configsProps = new Properties();

        try (InputStream input = Files.newInputStream(legacyConfigsFile)) {
            configsProps.loadFromXML(input);

            for (String key : configsProps.stringPropertyNames()) {
                String[] wadPaths = configsProps.getProperty(key).split(ITEM_SEPARATOR);
                WADModel iwad = new WADModel(wadPaths[0]);
                ArrayList<WADModel> pwads = new ArrayList<>();

                for (int i = 1; i < wadPaths.length; i++) {
                    pwads.add(new WADModel(wadPaths[i]));
                }

                configs.add(new Config(key, new WADSession(iwad, pwads)));
            }
        }
        catch (IOException ex) {
            throw new RuntimeException("Failed to migrate legacy configs XML.", ex);
        }

        return configs;
    }

    private List<Config> sortConfigs(List<Config> configs) {
        configs.sort(Comparator.comparing(Config::getName, String.CASE_INSENSITIVE_ORDER));
        return configs;
    }
}
