package com.tplink.apps.data.iot.client.model.base.hue;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.base.IotLightBean;
import com.tplink.apps.data.iot.client.model.iotdetail.LightDetail;
import com.tplink.apps.data.iot.client.util.a;
import java.io.Serializable;
import java.util.ArrayList;

public class HueLightBean extends IotLightBean implements Serializable, b, Cloneable {
    private String bridge_id;
    private String unique_id;
    private String url;

    public static class HueLightDetail extends LightDetail {
        /* access modifiers changed from: private */
        public String bridge_id;
        /* access modifiers changed from: private */
        public String unique_id;
        /* access modifiers changed from: private */
        public String url;

        public HueLightDetail() {
        }

        public HueLightDetail(LightDetail lightDetail) {
            super(lightDetail);
        }

        public String getBridge_id() {
            return this.bridge_id;
        }

        public String getUnique_id() {
            return this.unique_id;
        }

        public String getUrl() {
            return this.url;
        }

        public void setBridge_id(String str) {
            this.bridge_id = str;
        }

        public void setUnique_id(String str) {
            this.unique_id = str;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public String toString() {
            Integer color_temperature;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (getOnOffFunction() != null) {
                arrayList.add("is_on");
                arrayList2.add(getOnOffFunction().is_on());
            }
            if (getDimingDegreeFunction() != null) {
                arrayList.add("diming_degree");
                arrayList2.add(getDimingDegreeFunction().getDiming_degree());
            }
            if (getColorFunction() != null) {
                arrayList.add("color");
                color_temperature = getColorFunction().getColor();
            } else {
                if (getColorTemperatureFunction() != null) {
                    arrayList.add("color_temperature");
                    color_temperature = getColorTemperatureFunction().getColor_temperature();
                }
                arrayList.add("unique_id");
                arrayList2.add(this.unique_id);
                arrayList.add("bridge_id");
                arrayList2.add(this.bridge_id);
                arrayList.add("url");
                arrayList2.add(this.url);
                return a.a(arrayList, arrayList2);
            }
            arrayList2.add(color_temperature);
            arrayList.add("unique_id");
            arrayList2.add(this.unique_id);
            arrayList.add("bridge_id");
            arrayList2.add(this.bridge_id);
            arrayList.add("url");
            arrayList2.add(this.url);
            return a.a(arrayList, arrayList2);
        }
    }

    public HueLightBean() {
    }

    public HueLightBean(i iVar) {
        super(iVar);
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("unique_id")) {
                this.unique_id = t10.Z("unique_id").G();
            }
            if (t10.d0("bridge_id")) {
                this.bridge_id = t10.Z("bridge_id").G();
            }
            if (t10.d0("url")) {
                this.url = t10.Z("url").G();
            }
        }
    }

    public HueLightBean clone() {
        HueLightBean hueLightBean = (HueLightBean) super.clone();
        hueLightBean.bridge_id = this.bridge_id;
        hueLightBean.url = this.url;
        hueLightBean.unique_id = this.unique_id;
        return hueLightBean;
    }

    public String getBridgeId() {
        return this.bridge_id;
    }

    public Object getDetail() {
        Object detail = super.getDetail();
        HueLightDetail hueLightDetail = detail instanceof LightDetail ? new HueLightDetail((LightDetail) detail) : new HueLightDetail();
        hueLightDetail.setBridge_id(this.bridge_id);
        hueLightDetail.setUnique_id(this.unique_id);
        hueLightDetail.setUrl(this.url);
        return hueLightDetail;
    }

    public String getUniqueid() {
        return this.unique_id;
    }

    public String getUrl() {
        return this.url;
    }

    public void setBridgeId(String str) {
        this.bridge_id = str;
    }

    public void setDetail(Object obj) {
        super.setDetail(obj);
        if (obj instanceof HueLightDetail) {
            HueLightDetail hueLightDetail = (HueLightDetail) obj;
            this.bridge_id = hueLightDetail.bridge_id;
            this.unique_id = hueLightDetail.unique_id;
            this.url = hueLightDetail.url;
        }
    }

    public void setUniqueid(String str) {
        this.unique_id = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
