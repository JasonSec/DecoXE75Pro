package com.tplink.apps.data.iot.client.model.iotdetail;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.iotfunction.common.EnergyUsageFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.common.OnOffFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.common.TimeUsageFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.switchs.PowerLevelFunction;
import d5.a;
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONObject;

public class SwitchDetail implements a, Serializable, Cloneable {
    private EnergyUsageFunction energyUsageFunctionDetail;
    private OnOffFunction onOffFunctionDetail;
    private PowerLevelFunction powerLevelFunctionDetail;
    private TimeUsageFunction timeUsageFunctionDetail;

    public SwitchDetail() {
    }

    public SwitchDetail(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("is_on")) {
                this.onOffFunctionDetail = new OnOffFunction(t10);
            }
            if (t10.d0("time_usage_today") || t10.d0("time_usage_past7") || t10.d0("time_usage_past30")) {
                this.timeUsageFunctionDetail = new TimeUsageFunction(t10);
            }
            if (t10.d0("energy_usage_today") || t10.d0("energy_usage_past7") || t10.d0("energy_usage_past30")) {
                this.energyUsageFunctionDetail = new EnergyUsageFunction(t10);
            }
            if (t10.d0("power_level")) {
                this.powerLevelFunctionDetail = new PowerLevelFunction(t10);
            }
        }
    }

    public SwitchDetail(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (jSONObject.has("is_on")) {
                this.onOffFunctionDetail = new OnOffFunction(jSONObject);
            }
            if (jSONObject.has("time_usage_today") || jSONObject.has("time_usage_past7") || jSONObject.has("time_usage_past30")) {
                this.timeUsageFunctionDetail = new TimeUsageFunction(jSONObject);
            }
            if (jSONObject.has("energy_usage_today") || jSONObject.has("energy_usage_past7") || jSONObject.has("energy_usage_past30")) {
                this.energyUsageFunctionDetail = new EnergyUsageFunction(jSONObject);
            }
            if (jSONObject.has("power_level")) {
                this.powerLevelFunctionDetail = new PowerLevelFunction(jSONObject);
            }
        }
    }

    public SwitchDetail clone() {
        SwitchDetail switchDetail;
        CloneNotSupportedException e10;
        try {
            switchDetail = (SwitchDetail) super.clone();
            try {
                OnOffFunction onOffFunction = this.onOffFunctionDetail;
                if (onOffFunction != null) {
                    switchDetail.setOnOffFunctionDetail(onOffFunction.clone());
                }
                TimeUsageFunction timeUsageFunction = this.timeUsageFunctionDetail;
                if (timeUsageFunction != null) {
                    switchDetail.setTimeUsageFunctionDetail(timeUsageFunction.clone());
                }
                EnergyUsageFunction energyUsageFunction = this.energyUsageFunctionDetail;
                if (energyUsageFunction != null) {
                    switchDetail.setEnergyUsageFunctionDetail(energyUsageFunction.clone());
                }
                PowerLevelFunction powerLevelFunction = this.powerLevelFunctionDetail;
                if (powerLevelFunction != null) {
                    switchDetail.setPowerLevelFunctionDetail(powerLevelFunction.clone());
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return switchDetail;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            switchDetail = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return switchDetail;
        }
        return switchDetail;
    }

    public EnergyUsageFunction getEnergyUsageFunctionDetail() {
        return this.energyUsageFunctionDetail;
    }

    public OnOffFunction getOnOffFunctionDetail() {
        return this.onOffFunctionDetail;
    }

    public PowerLevelFunction getPowerLevelFunctionDetail() {
        return this.powerLevelFunctionDetail;
    }

    public int getPower_level() {
        PowerLevelFunction powerLevelFunction = this.powerLevelFunctionDetail;
        if (powerLevelFunction != null) {
            return powerLevelFunction.getPower_level().intValue();
        }
        return 0;
    }

    public TimeUsageFunction getTimeUsageFunctionDetail() {
        return this.timeUsageFunctionDetail;
    }

    public boolean is_on() {
        OnOffFunction onOffFunction = this.onOffFunctionDetail;
        return onOffFunction != null && onOffFunction.is_on().booleanValue();
    }

    public void setEnergyUsageFunctionDetail(EnergyUsageFunction energyUsageFunction) {
        this.energyUsageFunctionDetail = energyUsageFunction;
    }

    public void setOnOffFunctionDetail(OnOffFunction onOffFunction) {
        this.onOffFunctionDetail = onOffFunction;
    }

    public void setPowerLevelFunctionDetail(PowerLevelFunction powerLevelFunction) {
        this.powerLevelFunctionDetail = powerLevelFunction;
    }

    public void setTimeUsageFunctionDetail(TimeUsageFunction timeUsageFunction) {
        this.timeUsageFunctionDetail = timeUsageFunction;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.onOffFunctionDetail != null) {
            arrayList.add("is_on");
            arrayList2.add(this.onOffFunctionDetail.is_on());
        }
        if (this.powerLevelFunctionDetail != null) {
            arrayList.add("power_level");
            arrayList2.add(this.powerLevelFunctionDetail.getPower_level());
        }
        return com.tplink.apps.data.iot.client.util.a.a(arrayList, arrayList2);
    }
}
