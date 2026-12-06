# v1

org.slendersnax.waddup
│
├── Main.java
│
├── ui
│   ├── window
│   │   └── AppWindow.java
│   │
│   ├── picker
│   │   └── PickerPanel.java
│   │
│   ├── options
│   │   └── OptionsPanel.java
│   │
│   ├── config
│   │   ├── LoadConfigPanel.java
│   │   └── SaveConfigPanel.java
│   │
│   └── components
│       ├── IWADLabel.java
│       ├── WADPanel.java
│       ├── ItemPanel.java
│       └── VerticalBtnPanel.java
│
├── model
│   ├── WADModel.java
│   ├── WadSession.java        ← new
│   └── Settings.java          ← new
│
├── service
│   ├── LauncherService.java
│   └── GZDoomLauncher.java
│
├── infrastructure
│   ├── PropWrapper.java
│   └── SlenderConstants.java
│
└── controller
└── PickerController.java  ← new

# v2

org.slendersnax.waddup
├── Main.java
├── ui
│   ├── window/AppWindow.java
│   ├── picker/PickerPanel.java
│   ├── options/OptionsPanel.java
│   ├── config/LoadConfigPanel.java
│   ├── config/SaveConfigPanel.java
│   └── components/
│       ├── IWADLabel.java
│       ├── WADPanel.java
│       ├── ItemPanel.java
│       └── VerticalBtnPanel.java
├── model
│   ├── WADModel.java
│   ├── WadSession.java
│   └── Settings.java
├── service
│   └── GZDoomLauncher.java
└── infrastructure
    ├── PropWrapper.java
    └── SlenderConstants.java

# v3 - v0.96.3

org.slendersnax.waddup
├── exception
│   ├── InvalidConfigException.java
│   ├── InvalidSessionException.java
│   ├── NoSelectionException.java
│   └── RepositoryException.java
├── infrastructure
│   ├── AppDirectories.java
│   ├── Platform.java
│   └── SlenderConstants.java
├── Main.java
├── model
│   ├── ApplicationContext.java
│   ├── Config.java
│   ├── Settings.java
│   ├── WADModel.java
│   └── WADSession.java
├── repository
│   ├── ConfigRepository.java
│   └── SettingsRepository.java
├── service
│   └── GZDoomLauncher.java
└── ui
    ├── AppWindow.java
    ├── components
    │   ├── ItemPanel.java
    │   ├── IWADLabel.java
    │   ├── VerticalBtnPanel.java
    │   └── WADPanel.java
    ├── helpers
    │   └── NavigationHandler.java
    ├── LoadConfigPanel.java
    ├── OptionsPanel.java
    ├── PickerPanel.java
    └── SaveConfigPanel.java