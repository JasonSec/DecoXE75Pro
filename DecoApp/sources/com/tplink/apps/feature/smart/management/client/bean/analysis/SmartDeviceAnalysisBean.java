package com.tplink.apps.feature.smart.management.client.bean.analysis;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.iot.client.model.base.IotLightStripBean;
import com.tplink.apps.data.iot.client.model.base.LightingEffectBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import rd.b;
import s8.a;

public class SmartDeviceAnalysisBean {
    private LightEffectSimpleAnalysisBean effect;
    @SerializedName("gradually_change_enable")
    private boolean graduallyChangeEnable;
    @SerializedName("iot_client_id ")
    private String iotClientId;
    private float length;
    @SerializedName("schedule_count")
    private int scheduleCount;

    public static class LightEffectSimpleAnalysisBean {

        /* renamed from: id  reason: collision with root package name */
        private String f40162id;
        private String name;

        public String getId() {
            return this.f40162id;
        }

        public String getName() {
            return this.name;
        }

        public void setId(String str) {
            this.f40162id = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public String toString() {
            return b.a().z(this);
        }
    }

    public SmartDeviceAnalysisBean() {
    }

    public SmartDeviceAnalysisBean(IotLightStripBean iotLightStripBean, List<AutomationTaskBean> list) {
        if (iotLightStripBean != null) {
            this.graduallyChangeEnable = iotLightStripBean.isDegreeLinearChangeSupport() && iotLightStripBean.getDegreeLinearChange();
            this.length = ((float) iotLightStripBean.getLightStripLength()) / 10.0f;
            this.iotClientId = iotLightStripBean.getIot_client_id();
            this.effect = new LightEffectSimpleAnalysisBean();
            LightingEffectBean lightingEffect = iotLightStripBean.getLightingEffect();
            if (lightingEffect != null && a.e(lightingEffect)) {
                this.effect.setId(lightingEffect.getId());
                this.effect.setName(lightingEffect.getName());
            }
            ArrayList arrayList = new ArrayList();
            for (AutomationTaskBean next : list) {
                if (Objects.equals(next.getAction_list().get(0).getIot_client_list().get(0).getIot_client_id(), iotLightStripBean.getIot_client_id())) {
                    arrayList.add(next);
                }
            }
            this.scheduleCount = arrayList.size();
        }
    }

    public String toString() {
        return b.a().z(this);
    }
}
