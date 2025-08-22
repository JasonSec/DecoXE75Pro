package com.tplink.apps.network.kasa.base.devices.system;

import com.tplink.apps.network.kasa.base.client.Module;
import com.tplink.apps.network.kasa.base.devices.system.methods.Reset;
import com.tplink.apps.network.kasa.base.devices.system.methods.SetDevAlias;

public class System extends Module {
    public Reset reset;
    public SetDevAlias set_dev_alias;

    public System() {
    }

    public System(Reset reset2) {
        this.reset = reset2;
    }

    public System(SetDevAlias setDevAlias) {
        this.set_dev_alias = setDevAlias;
    }
}
