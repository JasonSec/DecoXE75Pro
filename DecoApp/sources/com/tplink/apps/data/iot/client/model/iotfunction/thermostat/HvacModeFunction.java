package com.tplink.apps.data.iot.client.model.iotfunction.thermostat;

import com.google.gson.f;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class HvacModeFunction implements Serializable, Cloneable {
    private String hvac_mode;
    private List<String> hvac_mode_list;
    private String hvac_state;

    public HvacModeFunction() {
    }

    public HvacModeFunction(k kVar) {
        f p10;
        if (kVar != null) {
            if (kVar.d0("hvac_mode")) {
                this.hvac_mode = kVar.Z("hvac_mode").G();
            }
            if (kVar.d0("hvac_state")) {
                this.hvac_state = kVar.Z("hvac_state").G();
            }
            if (kVar.d0("hvac_mode_list") && (p10 = kVar.Z("hvac_mode_list").p()) != null && p10.size() > 0) {
                this.hvac_mode_list = new ArrayList();
                for (int i10 = 0; i10 < p10.size(); i10++) {
                    String G = p10.a0(i10).G();
                    if (p10.a0(i10) != null) {
                        this.hvac_mode_list.add(G);
                    }
                }
            }
        }
    }

    public HvacModeFunction(JSONObject jSONObject) {
        JSONArray optJSONArray;
        if (jSONObject != null) {
            if (jSONObject.has("hvac_mode")) {
                this.hvac_mode = jSONObject.optString("hvac_mode");
            }
            if (jSONObject.has("hvac_state")) {
                this.hvac_state = jSONObject.optString("hvac_state");
            }
            if (jSONObject.has("hvac_mode_list") && (optJSONArray = jSONObject.optJSONArray("hvac_mode_list")) != null && optJSONArray.length() > 0) {
                this.hvac_mode_list = new ArrayList();
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    String str = (String) optJSONArray.opt(i10);
                    if (str != null) {
                        this.hvac_mode_list.add(str);
                    }
                }
            }
        }
    }

    public HvacModeFunction clone() {
        try {
            return (HvacModeFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HvacModeFunction)) {
            return false;
        }
        HvacModeFunction hvacModeFunction = (HvacModeFunction) obj;
        return c.a(this.hvac_mode, hvacModeFunction.getHvac_mode()) && c.a(this.hvac_state, hvacModeFunction.getHvac_state()) && c.a(this.hvac_mode_list, hvacModeFunction.getHvac_mode_list());
    }

    public String getHvac_mode() {
        return this.hvac_mode;
    }

    public List<String> getHvac_mode_list() {
        return this.hvac_mode_list;
    }

    public String getHvac_state() {
        return this.hvac_state;
    }

    public void setHvac_mode(String str) {
        this.hvac_mode = str;
    }

    public void setHvac_mode_list(List<String> list) {
        this.hvac_mode_list = list;
    }

    public void setHvac_state(String str) {
        this.hvac_state = str;
    }
}
