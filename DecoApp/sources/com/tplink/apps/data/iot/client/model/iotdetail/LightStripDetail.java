package com.tplink.apps.data.iot.client.model.iotdetail;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.iotfunction.lightstrip.DegreeLinearChangeFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.lightstrip.LightStripLengthFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.lightstrip.LightingEffectFunction;
import d5.a;
import java.io.Serializable;
import org.json.JSONObject;

public class LightStripDetail extends LightDetail implements a, Serializable, Cloneable {
    private DegreeLinearChangeFunction degreeLinearChangeFunction;
    private LightStripLengthFunction lightStripLengthFunction;
    private LightingEffectFunction lightingEffectFunction;

    public LightStripDetail() {
    }

    public LightStripDetail(i iVar) {
        super(iVar);
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("light_strip_effect")) {
                this.lightingEffectFunction = new LightingEffectFunction(t10);
            }
            if (t10.d0("diming_linear_change")) {
                this.degreeLinearChangeFunction = new DegreeLinearChangeFunction(t10);
            }
            if (t10.d0("light_strip_length")) {
                this.lightStripLengthFunction = new LightStripLengthFunction(t10);
            }
        }
    }

    public LightStripDetail(JSONObject jSONObject) {
        super(jSONObject);
        if (jSONObject != null) {
            if (jSONObject.has("light_strip_effect")) {
                this.lightingEffectFunction = new LightingEffectFunction(jSONObject);
            }
            if (jSONObject.has("diming_linear_change")) {
                this.degreeLinearChangeFunction = new DegreeLinearChangeFunction(jSONObject);
            }
            if (jSONObject.has("light_strip_length")) {
                this.lightStripLengthFunction = new LightStripLengthFunction(jSONObject);
            }
        }
    }

    public LightStripDetail clone() {
        LightStripDetail lightStripDetail;
        Throwable th2;
        try {
            lightStripDetail = (LightStripDetail) super.clone();
            try {
                if (getColorModeFunction() != null) {
                    lightStripDetail.setColorModeFunction(getColorModeFunction().clone());
                }
                if (getOnOffFunction() != null) {
                    lightStripDetail.setOnOffFunction(getOnOffFunction().clone());
                }
                if (getDimingDegreeFunction() != null) {
                    lightStripDetail.setDimingDegreeFunction(getDimingDegreeFunction().clone());
                }
                if (getColorFunction() != null) {
                    lightStripDetail.setColorFunction(getColorFunction().clone());
                }
                if (getColorTemperatureFunction() != null) {
                    lightStripDetail.setColorTemperatureFunction(getColorTemperatureFunction().clone());
                }
                if (getTimeUsageFunction() != null) {
                    lightStripDetail.setTimeUsageFunction(getTimeUsageFunction().clone());
                }
                if (getEnergyUsageFunction() != null) {
                    lightStripDetail.setEnergyUsageFunction(getEnergyUsageFunction().clone());
                }
                LightingEffectFunction lightingEffectFunction2 = this.lightingEffectFunction;
                if (lightingEffectFunction2 != null) {
                    lightStripDetail.setLightingEffectFunction(lightingEffectFunction2.clone());
                }
                DegreeLinearChangeFunction degreeLinearChangeFunction2 = this.degreeLinearChangeFunction;
                if (degreeLinearChangeFunction2 != null) {
                    lightStripDetail.setDegreeLinearChangeFunction(degreeLinearChangeFunction2.clone());
                }
                LightStripLengthFunction lightStripLengthFunction2 = this.lightStripLengthFunction;
                if (lightStripLengthFunction2 != null) {
                    lightStripDetail.setLightStripLengthFunction(lightStripLengthFunction2.clone());
                }
            } catch (Throwable th3) {
                th2 = th3;
                th2.printStackTrace();
                return lightStripDetail;
            }
        } catch (Throwable th4) {
            Throwable th5 = th4;
            lightStripDetail = null;
            th2 = th5;
            th2.printStackTrace();
            return lightStripDetail;
        }
        return lightStripDetail;
    }

    public DegreeLinearChangeFunction getDegreeLinearChangeFunction() {
        return this.degreeLinearChangeFunction;
    }

    public LightStripLengthFunction getLightStripLengthFunction() {
        return this.lightStripLengthFunction;
    }

    public LightingEffectFunction getLightingEffectFunction() {
        return this.lightingEffectFunction;
    }

    public void setDegreeLinearChangeFunction(DegreeLinearChangeFunction degreeLinearChangeFunction2) {
        this.degreeLinearChangeFunction = degreeLinearChangeFunction2;
    }

    public void setLightStripLengthFunction(LightStripLengthFunction lightStripLengthFunction2) {
        this.lightStripLengthFunction = lightStripLengthFunction2;
    }

    public void setLightingEffectFunction(LightingEffectFunction lightingEffectFunction2) {
        this.lightingEffectFunction = lightingEffectFunction2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0089  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.tplink.apps.data.iot.client.model.iotfunction.common.OnOffFunction r2 = r3.getOnOffFunction()
            if (r2 == 0) goto L_0x0020
            java.lang.String r2 = "is_on"
            r0.add(r2)
            com.tplink.apps.data.iot.client.model.iotfunction.common.OnOffFunction r2 = r3.getOnOffFunction()
            java.lang.Boolean r2 = r2.is_on()
            r1.add(r2)
        L_0x0020:
            com.tplink.apps.data.iot.client.model.iotfunction.light.DimingDegreeFunction r2 = r3.getDimingDegreeFunction()
            if (r2 == 0) goto L_0x0036
            java.lang.String r2 = "diming_degree"
            r0.add(r2)
            com.tplink.apps.data.iot.client.model.iotfunction.light.DimingDegreeFunction r2 = r3.getDimingDegreeFunction()
            java.lang.Integer r2 = r2.getDiming_degree()
            r1.add(r2)
        L_0x0036:
            com.tplink.apps.data.iot.client.model.iotfunction.light.ColorFunction r2 = r3.getColorFunction()
            if (r2 == 0) goto L_0x004d
            java.lang.String r2 = "color"
            r0.add(r2)
            com.tplink.apps.data.iot.client.model.iotfunction.light.ColorFunction r2 = r3.getColorFunction()
            java.lang.Integer r2 = r2.getColor()
        L_0x0049:
            r1.add(r2)
            goto L_0x0061
        L_0x004d:
            com.tplink.apps.data.iot.client.model.iotfunction.light.ColorTemperatureFunction r2 = r3.getColorTemperatureFunction()
            if (r2 == 0) goto L_0x0061
            java.lang.String r2 = "color_temperature"
            r0.add(r2)
            com.tplink.apps.data.iot.client.model.iotfunction.light.ColorTemperatureFunction r2 = r3.getColorTemperatureFunction()
            java.lang.Integer r2 = r2.getColor_temperature()
            goto L_0x0049
        L_0x0061:
            com.tplink.apps.data.iot.client.model.iotfunction.lightstrip.LightingEffectFunction r2 = r3.lightingEffectFunction
            if (r2 == 0) goto L_0x0073
            java.lang.String r2 = "light_strip_effect"
            r0.add(r2)
            com.tplink.apps.data.iot.client.model.iotfunction.lightstrip.LightingEffectFunction r2 = r3.lightingEffectFunction
            com.tplink.apps.data.iot.client.model.base.LightingEffectBean r2 = r2.getLightStripEffect()
            r1.add(r2)
        L_0x0073:
            com.tplink.apps.data.iot.client.model.iotfunction.lightstrip.DegreeLinearChangeFunction r2 = r3.degreeLinearChangeFunction
            if (r2 == 0) goto L_0x0085
            java.lang.String r2 = "diming_linear_change"
            r0.add(r2)
            com.tplink.apps.data.iot.client.model.iotfunction.lightstrip.DegreeLinearChangeFunction r2 = r3.degreeLinearChangeFunction
            java.lang.Boolean r2 = r2.getDimingLinearChange()
            r1.add(r2)
        L_0x0085:
            com.tplink.apps.data.iot.client.model.iotfunction.lightstrip.LightStripLengthFunction r2 = r3.lightStripLengthFunction
            if (r2 == 0) goto L_0x009b
            java.lang.String r2 = "light_strip_length"
            r0.add(r2)
            com.tplink.apps.data.iot.client.model.iotfunction.lightstrip.LightStripLengthFunction r2 = r3.lightStripLengthFunction
            int r2 = r2.getLightStripLength()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.add(r2)
        L_0x009b:
            java.lang.String r0 = com.tplink.apps.data.iot.client.util.a.a(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail.toString():java.lang.String");
    }
}
