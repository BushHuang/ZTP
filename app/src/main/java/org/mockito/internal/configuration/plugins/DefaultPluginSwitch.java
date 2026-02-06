package org.mockito.internal.configuration.plugins;

import org.mockito.plugins.PluginSwitch;

class DefaultPluginSwitch implements PluginSwitch {
    DefaultPluginSwitch() {
    }

    @Override
    public boolean isEnabled(String str) {
        return true;
    }
}
