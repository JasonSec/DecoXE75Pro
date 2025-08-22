package com.tplink.apps.data.iot.client.model.iotdetail;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.iotfunction.sensor.BatterySensorFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.sensor.COSensorFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.sensor.ContactSensorFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.sensor.FireSensorFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.sensor.MotionSensorFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.sensor.SmokeSensorFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.sensor.StandCIESensorFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.sensor.TemperatureSensorFunction;
import com.tplink.apps.data.iot.client.model.iotfunction.sensor.WaterSensorFunction;
import d5.a;
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONObject;

public class SensorDetail implements a, Serializable, Cloneable {
    private BatterySensorFunction batterySensorFunctionDetail;
    private COSensorFunction coSensorFunctionDetail;
    private ContactSensorFunction contactSensorFunctionDetail;
    private FireSensorFunction fireSensorFunctionDetail;
    private MotionSensorFunction motionSensorFunctionDetail;
    private SmokeSensorFunction smokeSensorFunctionDetail;
    private StandCIESensorFunction standCIESensorFunctionDetail;
    private TemperatureSensorFunction temperatureSensorFunctionDetail;
    private WaterSensorFunction waterSensorFunctionDetail;

    public SensorDetail() {
    }

    public SensorDetail(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("alarm")) {
                this.standCIESensorFunctionDetail = new StandCIESensorFunction(t10);
            }
            if (t10.d0("presence")) {
                this.motionSensorFunctionDetail = new MotionSensorFunction(t10);
            }
            if (t10.d0("open")) {
                this.contactSensorFunctionDetail = new ContactSensorFunction(t10);
            }
            if (t10.d0("fire")) {
                this.fireSensorFunctionDetail = new FireSensorFunction(t10);
            }
            if (t10.d0("water")) {
                this.waterSensorFunctionDetail = new WaterSensorFunction(t10);
            }
            if (t10.d0("smoke")) {
                this.smokeSensorFunctionDetail = new SmokeSensorFunction(t10);
            }
            if (t10.d0("co")) {
                this.coSensorFunctionDetail = new COSensorFunction(t10);
            }
            if (t10.d0("battery")) {
                this.batterySensorFunctionDetail = new BatterySensorFunction(t10);
            }
            if (t10.d0("temp_get") || t10.d0("temp_c") || t10.d0("temp_f") || t10.d0("temp_scale")) {
                this.temperatureSensorFunctionDetail = new TemperatureSensorFunction(t10);
            }
        }
    }

    public SensorDetail(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (jSONObject.has("alarm")) {
                this.standCIESensorFunctionDetail = new StandCIESensorFunction(jSONObject);
            }
            if (jSONObject.has("presence")) {
                this.motionSensorFunctionDetail = new MotionSensorFunction(jSONObject);
            }
            if (jSONObject.has("open")) {
                this.contactSensorFunctionDetail = new ContactSensorFunction(jSONObject);
            }
            if (jSONObject.has("fire")) {
                this.fireSensorFunctionDetail = new FireSensorFunction(jSONObject);
            }
            if (jSONObject.has("water")) {
                this.waterSensorFunctionDetail = new WaterSensorFunction(jSONObject);
            }
            if (jSONObject.has("smoke")) {
                this.smokeSensorFunctionDetail = new SmokeSensorFunction(jSONObject);
            }
            if (jSONObject.has("co")) {
                this.coSensorFunctionDetail = new COSensorFunction(jSONObject);
            }
            if (jSONObject.has("battery")) {
                this.batterySensorFunctionDetail = new BatterySensorFunction(jSONObject);
            }
            if (jSONObject.has("temp_get") || jSONObject.has("temp_c") || jSONObject.has("temp_f") || jSONObject.has("temp_scale")) {
                this.temperatureSensorFunctionDetail = new TemperatureSensorFunction(jSONObject);
            }
        }
    }

    public SensorDetail clone() {
        SensorDetail sensorDetail;
        CloneNotSupportedException e10;
        try {
            sensorDetail = (SensorDetail) super.clone();
            try {
                StandCIESensorFunction standCIESensorFunction = this.standCIESensorFunctionDetail;
                if (standCIESensorFunction != null) {
                    sensorDetail.setStandCIESensorFunctionDetail(standCIESensorFunction.clone());
                }
                MotionSensorFunction motionSensorFunction = this.motionSensorFunctionDetail;
                if (motionSensorFunction != null) {
                    sensorDetail.setMotionSensorFunctionDetail(motionSensorFunction.clone());
                }
                ContactSensorFunction contactSensorFunction = this.contactSensorFunctionDetail;
                if (contactSensorFunction != null) {
                    sensorDetail.setContactSensorFunctionDetail(contactSensorFunction.clone());
                }
                FireSensorFunction fireSensorFunction = this.fireSensorFunctionDetail;
                if (fireSensorFunction != null) {
                    sensorDetail.setFireSensorFunctionDetail(fireSensorFunction.clone());
                }
                WaterSensorFunction waterSensorFunction = this.waterSensorFunctionDetail;
                if (waterSensorFunction != null) {
                    sensorDetail.setWaterSensorFunctionDetail(waterSensorFunction.clone());
                }
                SmokeSensorFunction smokeSensorFunction = this.smokeSensorFunctionDetail;
                if (smokeSensorFunction != null) {
                    sensorDetail.setSmokeSensorFunctionDetail(smokeSensorFunction.clone());
                }
                COSensorFunction cOSensorFunction = this.coSensorFunctionDetail;
                if (cOSensorFunction != null) {
                    sensorDetail.setCoSensorFunctionDetail(cOSensorFunction.clone());
                }
                BatterySensorFunction batterySensorFunction = this.batterySensorFunctionDetail;
                if (batterySensorFunction != null) {
                    sensorDetail.setBatterySensorFunctionDetail(batterySensorFunction.clone());
                }
                TemperatureSensorFunction temperatureSensorFunction = this.temperatureSensorFunctionDetail;
                if (temperatureSensorFunction != null) {
                    sensorDetail.setTemperatureSensorFunctionDetail(temperatureSensorFunction.clone());
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return sensorDetail;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            sensorDetail = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return sensorDetail;
        }
        return sensorDetail;
    }

    public BatterySensorFunction getBatterySensorFunctionDetail() {
        return this.batterySensorFunctionDetail;
    }

    public COSensorFunction getCoSensorFunctionDetail() {
        return this.coSensorFunctionDetail;
    }

    public ContactSensorFunction getContactSensorFunctionDetail() {
        return this.contactSensorFunctionDetail;
    }

    public FireSensorFunction getFireSensorFunctionDetail() {
        return this.fireSensorFunctionDetail;
    }

    public MotionSensorFunction getMotionSensorFunctionDetail() {
        return this.motionSensorFunctionDetail;
    }

    public SmokeSensorFunction getSmokeSensorFunctionDetail() {
        return this.smokeSensorFunctionDetail;
    }

    public StandCIESensorFunction getStandCIESensorFunctionDetail() {
        return this.standCIESensorFunctionDetail;
    }

    public String getTemp_scale() {
        TemperatureSensorFunction temperatureSensorFunction = this.temperatureSensorFunctionDetail;
        if (temperatureSensorFunction != null) {
            return temperatureSensorFunction.getTemp_scale();
        }
        return null;
    }

    public TemperatureSensorFunction getTemperatureSensorFunctionDetail() {
        return this.temperatureSensorFunctionDetail;
    }

    public WaterSensorFunction getWaterSensorFunctionDetail() {
        return this.waterSensorFunctionDetail;
    }

    public void setBatterySensorFunctionDetail(BatterySensorFunction batterySensorFunction) {
        this.batterySensorFunctionDetail = batterySensorFunction;
    }

    public void setCoSensorFunctionDetail(COSensorFunction cOSensorFunction) {
        this.coSensorFunctionDetail = cOSensorFunction;
    }

    public void setContactSensorFunctionDetail(ContactSensorFunction contactSensorFunction) {
        this.contactSensorFunctionDetail = contactSensorFunction;
    }

    public void setFireSensorFunctionDetail(FireSensorFunction fireSensorFunction) {
        this.fireSensorFunctionDetail = fireSensorFunction;
    }

    public void setMotionSensorFunctionDetail(MotionSensorFunction motionSensorFunction) {
        this.motionSensorFunctionDetail = motionSensorFunction;
    }

    public void setSmokeSensorFunctionDetail(SmokeSensorFunction smokeSensorFunction) {
        this.smokeSensorFunctionDetail = smokeSensorFunction;
    }

    public void setStandCIESensorFunctionDetail(StandCIESensorFunction standCIESensorFunction) {
        this.standCIESensorFunctionDetail = standCIESensorFunction;
    }

    public void setTemperatureSensorFunctionDetail(TemperatureSensorFunction temperatureSensorFunction) {
        this.temperatureSensorFunctionDetail = temperatureSensorFunction;
    }

    public void setWaterSensorFunctionDetail(WaterSensorFunction waterSensorFunction) {
        this.waterSensorFunctionDetail = waterSensorFunction;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        StandCIESensorFunction standCIESensorFunction = this.standCIESensorFunctionDetail;
        if (!(standCIESensorFunction == null || standCIESensorFunction.getAlarm() == null)) {
            arrayList.add("alarm");
            arrayList2.add(this.standCIESensorFunctionDetail.getAlarm().toString());
        }
        MotionSensorFunction motionSensorFunction = this.motionSensorFunctionDetail;
        if (!(motionSensorFunction == null || motionSensorFunction.getPresence() == null)) {
            arrayList.add("presence");
            arrayList2.add(this.motionSensorFunctionDetail.getPresence().toString());
        }
        ContactSensorFunction contactSensorFunction = this.contactSensorFunctionDetail;
        if (!(contactSensorFunction == null || contactSensorFunction.getOpen() == null)) {
            arrayList.add("open");
            arrayList2.add(this.contactSensorFunctionDetail.getOpen().toString());
        }
        FireSensorFunction fireSensorFunction = this.fireSensorFunctionDetail;
        if (!(fireSensorFunction == null || fireSensorFunction.getFire() == null)) {
            arrayList.add("fire");
            arrayList2.add(this.fireSensorFunctionDetail.getFire().toString());
        }
        WaterSensorFunction waterSensorFunction = this.waterSensorFunctionDetail;
        if (!(waterSensorFunction == null || waterSensorFunction.getWater() == null)) {
            arrayList.add("water");
            arrayList2.add(this.waterSensorFunctionDetail.getWater().toString());
        }
        SmokeSensorFunction smokeSensorFunction = this.smokeSensorFunctionDetail;
        if (!(smokeSensorFunction == null || smokeSensorFunction.getSmoke() == null)) {
            arrayList.add("smoke");
            arrayList2.add(this.smokeSensorFunctionDetail.getSmoke().toString());
        }
        COSensorFunction cOSensorFunction = this.coSensorFunctionDetail;
        if (!(cOSensorFunction == null || cOSensorFunction.getCo() == null)) {
            arrayList.add("co");
            arrayList2.add(this.coSensorFunctionDetail.getCo().toString());
        }
        BatterySensorFunction batterySensorFunction = this.batterySensorFunctionDetail;
        if (!(batterySensorFunction == null || batterySensorFunction.getBattery() == null)) {
            arrayList.add("battery");
            arrayList2.add(this.batterySensorFunctionDetail.getBattery().toString());
        }
        if (this.temperatureSensorFunctionDetail != null) {
            arrayList.add("temp_scale");
            arrayList2.add(this.temperatureSensorFunctionDetail.getTemp_scale());
        }
        return com.tplink.apps.data.iot.client.util.a.a(arrayList, arrayList2);
    }
}
