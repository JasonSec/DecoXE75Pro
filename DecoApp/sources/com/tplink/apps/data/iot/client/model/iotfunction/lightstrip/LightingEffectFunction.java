package com.tplink.apps.data.iot.client.model.iotfunction.lightstrip;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.base.LightingEffectBean;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;
import rd.b;

public class LightingEffectFunction implements Serializable, Cloneable {
    @SerializedName("light_strip_effect")
    private LightingEffectBean lightStripEffect;

    public LightingEffectFunction() {
    }

    public LightingEffectFunction(k kVar) {
        if (kVar != null && kVar.d0("light_strip_effect")) {
            this.lightStripEffect = (LightingEffectBean) b.a().i(kVar.Z("light_strip_effect"), LightingEffectBean.class);
        }
    }

    public LightingEffectFunction(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("light_strip_effect")) {
            this.lightStripEffect = (LightingEffectBean) b.a().n(b.a().z(jSONObject.opt("light_strip_effect")), LightingEffectBean.class);
        }
    }

    public LightingEffectFunction clone() {
        try {
            return (LightingEffectFunction) super.clone();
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
        return (obj instanceof LightingEffectFunction) && c.a(this.lightStripEffect, ((LightingEffectFunction) obj).getLightStripEffect());
    }

    public LightingEffectBean getLightStripEffect() {
        return this.lightStripEffect;
    }

    public void setLightStripEffect(LightingEffectBean lightingEffectBean) {
        this.lightStripEffect = lightingEffectBean;
    }

    @NonNull
    public String toString() {
        return this.lightStripEffect != null ? b.a().z(this.lightStripEffect) : "";
    }
}
