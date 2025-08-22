package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.thermostat;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotThermostatAwayHomeMode;
import java.io.Serializable;

public class TriggerAwayHomeFunction implements Serializable, Cloneable {
    private EnumIotThermostatAwayHomeMode away_home_mode;

    public TriggerAwayHomeFunction() {
    }

    public TriggerAwayHomeFunction(i iVar) {
        String G;
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("away_home_mode") && (G = t10.Z("away_home_mode").G()) != null) {
                this.away_home_mode = EnumIotThermostatAwayHomeMode.fromString(G);
            }
        }
    }

    public TriggerAwayHomeFunction clone() {
        try {
            return (TriggerAwayHomeFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public EnumIotThermostatAwayHomeMode getAway_home_mode() {
        return this.away_home_mode;
    }

    public void setAway_home_mode(EnumIotThermostatAwayHomeMode enumIotThermostatAwayHomeMode) {
        this.away_home_mode = enumIotThermostatAwayHomeMode;
    }
}
