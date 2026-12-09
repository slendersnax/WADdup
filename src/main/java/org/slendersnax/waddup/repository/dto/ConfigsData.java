package org.slendersnax.waddup.repository.dto;

import org.slendersnax.waddup.model.Config;
import org.slendersnax.waddup.model.WADModel;
import org.slendersnax.waddup.model.WADSession;

import java.util.ArrayList;
import java.util.List;

/** JSON representation of the saved configurations file. */
public class ConfigsData {
    private List<ConfigData> configs = new ArrayList<>();

    public ConfigsData() {}

    public ConfigsData(List<Config> sourceConfigs) {
        for (Config config : sourceConfigs) {
            configs.add(new ConfigData(config));
        }
    }

    public List<Config> toConfigs() {
        List<Config> result = new ArrayList<>();

        if (configs != null) {
            for (ConfigData config : configs) {
                result.add(config.toConfig());
            }
        }

        return result;
    }

    private static class ConfigData {
        private String name;
        private WadData iwad;
        private List<WadData> pwads = new ArrayList<>();

        public ConfigData() {}

        private ConfigData(Config config) {
            name = config.getName();
            WADSession session = config.getWadSession();
            iwad = new WadData(session.getiWAD());

            for (WADModel wad : session.getpWADs()) {
                pwads.add(new WadData(wad));
            }
        }

        private Config toConfig() {
            WADModel iwadModel = iwad.toWadModel();
            ArrayList<WADModel> pwadModels = new ArrayList<>();

            if (pwads != null) {
                for (WadData wad : pwads) {
                    pwadModels.add(wad.toWadModel());
                }
            }

            return new Config(name, new WADSession(iwadModel, pwadModels));
        }
    }

    private static class WadData {
        private String name;
        private String path;

        public WadData() {}

        private WadData(WADModel wad) {
            name = wad.getWadName();
            path = wad.getWADPath();
        }

        private WADModel toWadModel() {
            return new WADModel(name, path);
        }
    }
}
