package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerdetail;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.libtpnetwork.utils.b;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.common.TriggerTemperatureFunction;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.sensor.TriggerBatterySensorFunction;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.sensor.TriggerCOSensorFunction;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.sensor.TriggerCOSmokeSensorFunction;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.sensor.TriggerContactSensorFunction;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.sensor.TriggerFireSensorFunction;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.sensor.TriggerMotionSensorFunction;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.sensor.TriggerSmokeSensorFunction;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.sensor.TriggerStandCIESensorFunction;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.sensor.TriggerWaterSensorFunction;
import java.io.Serializable;
import java.util.ArrayList;

public class TriggerSensorDetailBean implements Serializable, Cloneable {
    private TriggerBatterySensorFunction triggerBatterySensorFunction;
    private TriggerCOSensorFunction triggerCOSensorFunction;
    private TriggerCOSmokeSensorFunction triggerCOSmokeSensorFunction;
    private TriggerContactSensorFunction triggerContactSensorFunction;
    private TriggerFireSensorFunction triggerFireSensorFunction;
    private TriggerMotionSensorFunction triggerMotionSensorFunction;
    private TriggerSmokeSensorFunction triggerSmokeSensorFunction;
    private TriggerStandCIESensorFunction triggerStandCIESensorFunction;
    private TriggerTemperatureFunction triggerTemperatureFunction;
    private TriggerWaterSensorFunction triggerWaterSensorFunction;

    public TriggerSensorDetailBean() {
    }

    public TriggerSensorDetailBean(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("alarm")) {
                this.triggerStandCIESensorFunction = new TriggerStandCIESensorFunction(t10);
            }
            if (t10.d0("presence")) {
                this.triggerMotionSensorFunction = new TriggerMotionSensorFunction(t10);
            }
            if (t10.d0("open")) {
                this.triggerContactSensorFunction = new TriggerContactSensorFunction(t10);
            }
            if (t10.d0("fire")) {
                this.triggerFireSensorFunction = new TriggerFireSensorFunction(t10);
            }
            if (t10.d0("water")) {
                this.triggerWaterSensorFunction = new TriggerWaterSensorFunction(t10);
            }
            if (t10.d0("smoke")) {
                this.triggerSmokeSensorFunction = new TriggerSmokeSensorFunction(t10);
            }
            if (t10.d0("co")) {
                this.triggerCOSensorFunction = new TriggerCOSensorFunction(t10);
            }
            if (t10.d0("battery")) {
                this.triggerBatterySensorFunction = new TriggerBatterySensorFunction(t10);
            }
            if (t10.d0("temp_scale") || t10.d0("amb_temp_min") || t10.d0("amb_temp_max")) {
                this.triggerTemperatureFunction = new TriggerTemperatureFunction(t10);
            }
            if (t10.d0("co_smoke")) {
                this.triggerCOSmokeSensorFunction = new TriggerCOSmokeSensorFunction(t10);
            }
        }
    }

    public TriggerSensorDetailBean clone() {
        TriggerSensorDetailBean triggerSensorDetailBean;
        CloneNotSupportedException e10;
        try {
            triggerSensorDetailBean = (TriggerSensorDetailBean) super.clone();
            try {
                TriggerStandCIESensorFunction triggerStandCIESensorFunction2 = this.triggerStandCIESensorFunction;
                if (triggerStandCIESensorFunction2 != null) {
                    triggerSensorDetailBean.setTriggerStandCIESensorFunction(triggerStandCIESensorFunction2.clone());
                }
                TriggerMotionSensorFunction triggerMotionSensorFunction2 = this.triggerMotionSensorFunction;
                if (triggerMotionSensorFunction2 != null) {
                    triggerSensorDetailBean.setTriggerMotionSensorFunction(triggerMotionSensorFunction2.clone());
                }
                TriggerContactSensorFunction triggerContactSensorFunction2 = this.triggerContactSensorFunction;
                if (triggerContactSensorFunction2 != null) {
                    triggerSensorDetailBean.setTriggerContactSensorFunction(triggerContactSensorFunction2.clone());
                }
                TriggerFireSensorFunction triggerFireSensorFunction2 = this.triggerFireSensorFunction;
                if (triggerFireSensorFunction2 != null) {
                    triggerSensorDetailBean.setTriggerFireSensorFunction(triggerFireSensorFunction2.clone());
                }
                TriggerWaterSensorFunction triggerWaterSensorFunction2 = this.triggerWaterSensorFunction;
                if (triggerWaterSensorFunction2 != null) {
                    triggerSensorDetailBean.setTriggerWaterSensorFunction(triggerWaterSensorFunction2.clone());
                }
                TriggerSmokeSensorFunction triggerSmokeSensorFunction2 = this.triggerSmokeSensorFunction;
                if (triggerSmokeSensorFunction2 != null) {
                    triggerSensorDetailBean.setTriggerSmokeSensorFunction(triggerSmokeSensorFunction2.clone());
                }
                TriggerCOSensorFunction triggerCOSensorFunction2 = this.triggerCOSensorFunction;
                if (triggerCOSensorFunction2 != null) {
                    triggerSensorDetailBean.setTriggerCOSensorFunction(triggerCOSensorFunction2.clone());
                }
                TriggerBatterySensorFunction triggerBatterySensorFunction2 = this.triggerBatterySensorFunction;
                if (triggerBatterySensorFunction2 != null) {
                    triggerSensorDetailBean.setTriggerBatterySensorFunction(triggerBatterySensorFunction2.clone());
                }
                TriggerTemperatureFunction triggerTemperatureFunction2 = this.triggerTemperatureFunction;
                if (triggerTemperatureFunction2 != null) {
                    triggerSensorDetailBean.setTriggerTemperatureFunction(triggerTemperatureFunction2.clone());
                }
                TriggerCOSmokeSensorFunction triggerCOSmokeSensorFunction2 = this.triggerCOSmokeSensorFunction;
                if (triggerCOSmokeSensorFunction2 != null) {
                    triggerSensorDetailBean.setTriggerCOSmokeSensorFunction(triggerCOSmokeSensorFunction2.clone());
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return triggerSensorDetailBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            triggerSensorDetailBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return triggerSensorDetailBean;
        }
        return triggerSensorDetailBean;
    }

    public TriggerBatterySensorFunction getTriggerBatterySensorFunction() {
        return this.triggerBatterySensorFunction;
    }

    public TriggerCOSensorFunction getTriggerCOSensorFunction() {
        return this.triggerCOSensorFunction;
    }

    public TriggerCOSmokeSensorFunction getTriggerCOSmokeSensorFunction() {
        return this.triggerCOSmokeSensorFunction;
    }

    public TriggerContactSensorFunction getTriggerContactSensorFunction() {
        return this.triggerContactSensorFunction;
    }

    public TriggerFireSensorFunction getTriggerFireSensorFunction() {
        return this.triggerFireSensorFunction;
    }

    public TriggerMotionSensorFunction getTriggerMotionSensorFunction() {
        return this.triggerMotionSensorFunction;
    }

    public TriggerSmokeSensorFunction getTriggerSmokeSensorFunction() {
        return this.triggerSmokeSensorFunction;
    }

    public TriggerStandCIESensorFunction getTriggerStandCIESensorFunction() {
        return this.triggerStandCIESensorFunction;
    }

    public TriggerTemperatureFunction getTriggerTemperatureFunction() {
        return this.triggerTemperatureFunction;
    }

    public TriggerWaterSensorFunction getTriggerWaterSensorFunction() {
        return this.triggerWaterSensorFunction;
    }

    public void setTriggerBatterySensorFunction(TriggerBatterySensorFunction triggerBatterySensorFunction2) {
        this.triggerBatterySensorFunction = triggerBatterySensorFunction2;
    }

    public void setTriggerCOSensorFunction(TriggerCOSensorFunction triggerCOSensorFunction2) {
        this.triggerCOSensorFunction = triggerCOSensorFunction2;
    }

    public void setTriggerCOSmokeSensorFunction(TriggerCOSmokeSensorFunction triggerCOSmokeSensorFunction2) {
        this.triggerCOSmokeSensorFunction = triggerCOSmokeSensorFunction2;
    }

    public void setTriggerContactSensorFunction(TriggerContactSensorFunction triggerContactSensorFunction2) {
        this.triggerContactSensorFunction = triggerContactSensorFunction2;
    }

    public void setTriggerFireSensorFunction(TriggerFireSensorFunction triggerFireSensorFunction2) {
        this.triggerFireSensorFunction = triggerFireSensorFunction2;
    }

    public void setTriggerMotionSensorFunction(TriggerMotionSensorFunction triggerMotionSensorFunction2) {
        this.triggerMotionSensorFunction = triggerMotionSensorFunction2;
    }

    public void setTriggerSmokeSensorFunction(TriggerSmokeSensorFunction triggerSmokeSensorFunction2) {
        this.triggerSmokeSensorFunction = triggerSmokeSensorFunction2;
    }

    public void setTriggerStandCIESensorFunction(TriggerStandCIESensorFunction triggerStandCIESensorFunction2) {
        this.triggerStandCIESensorFunction = triggerStandCIESensorFunction2;
    }

    public void setTriggerTemperatureFunction(TriggerTemperatureFunction triggerTemperatureFunction2) {
        this.triggerTemperatureFunction = triggerTemperatureFunction2;
    }

    public void setTriggerWaterSensorFunction(TriggerWaterSensorFunction triggerWaterSensorFunction2) {
        this.triggerWaterSensorFunction = triggerWaterSensorFunction2;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TriggerStandCIESensorFunction triggerStandCIESensorFunction2 = this.triggerStandCIESensorFunction;
        if (!(triggerStandCIESensorFunction2 == null || triggerStandCIESensorFunction2.getAlarm() == null)) {
            arrayList.add("alarm");
            arrayList2.add(this.triggerStandCIESensorFunction.getAlarm().toString());
        }
        TriggerMotionSensorFunction triggerMotionSensorFunction2 = this.triggerMotionSensorFunction;
        if (!(triggerMotionSensorFunction2 == null || triggerMotionSensorFunction2.getPresence() == null)) {
            arrayList.add("presence");
            arrayList2.add(this.triggerMotionSensorFunction.getPresence().toString());
        }
        TriggerContactSensorFunction triggerContactSensorFunction2 = this.triggerContactSensorFunction;
        if (!(triggerContactSensorFunction2 == null || triggerContactSensorFunction2.getOpen() == null)) {
            arrayList.add("open");
            arrayList2.add(this.triggerContactSensorFunction.getOpen().toString());
        }
        TriggerFireSensorFunction triggerFireSensorFunction2 = this.triggerFireSensorFunction;
        if (!(triggerFireSensorFunction2 == null || triggerFireSensorFunction2.getFire() == null)) {
            arrayList.add("fire");
            arrayList2.add(this.triggerFireSensorFunction.getFire().toString());
        }
        TriggerWaterSensorFunction triggerWaterSensorFunction2 = this.triggerWaterSensorFunction;
        if (!(triggerWaterSensorFunction2 == null || triggerWaterSensorFunction2.getWater() == null)) {
            arrayList.add("water");
            arrayList2.add(this.triggerWaterSensorFunction.getWater().toString());
        }
        TriggerSmokeSensorFunction triggerSmokeSensorFunction2 = this.triggerSmokeSensorFunction;
        if (!(triggerSmokeSensorFunction2 == null || triggerSmokeSensorFunction2.getSmoke() == null)) {
            arrayList.add("smoke");
            arrayList2.add(this.triggerSmokeSensorFunction.getSmoke().toString());
        }
        TriggerCOSensorFunction triggerCOSensorFunction2 = this.triggerCOSensorFunction;
        if (!(triggerCOSensorFunction2 == null || triggerCOSensorFunction2.getCo() == null)) {
            arrayList.add("co");
            arrayList2.add(this.triggerCOSensorFunction.getCo().toString());
        }
        TriggerBatterySensorFunction triggerBatterySensorFunction2 = this.triggerBatterySensorFunction;
        if (!(triggerBatterySensorFunction2 == null || triggerBatterySensorFunction2.getBattery() == null)) {
            arrayList.add("battery");
            arrayList2.add(this.triggerBatterySensorFunction.getBattery().toString());
        }
        if (this.triggerTemperatureFunction != null) {
            arrayList.add("temp_scale");
            arrayList2.add(this.triggerTemperatureFunction.getTemp_scale());
            arrayList.add("amb_temp_min");
            arrayList2.add(Double.valueOf(this.triggerTemperatureFunction.getAmb_temp_min()));
            arrayList.add("amb_temp_max");
            arrayList2.add(Double.valueOf(this.triggerTemperatureFunction.getAmb_temp_max()));
        }
        TriggerCOSmokeSensorFunction triggerCOSmokeSensorFunction2 = this.triggerCOSmokeSensorFunction;
        if (!(triggerCOSmokeSensorFunction2 == null || triggerCOSmokeSensorFunction2.getCo_smoke() == null)) {
            arrayList.add("co_smoke");
            arrayList2.add(this.triggerCOSmokeSensorFunction.getCo_smoke().toString());
        }
        return b.c(arrayList, arrayList2);
    }
}
