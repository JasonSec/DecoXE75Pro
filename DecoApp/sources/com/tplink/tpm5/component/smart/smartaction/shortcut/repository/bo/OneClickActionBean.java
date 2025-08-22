package com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.i;
import com.tplink.apps.data.iot.client.model.iotdetail.LightDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.LightStripDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.LockDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.NetworkDeviceActionDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.NotificationActionDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.OccupancyTagDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.SensorDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.SwitchDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.ThermostatDetail;
import com.tplink.apps.feature.security.homeshield.bean.analysis.AntivirusAnalysis;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.libtpnetwork.utils.b;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.TriggerActionClientBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import xd.a;

public class OneClickActionBean implements Serializable, Cloneable {
    private String action_id;
    @JsonAdapter(Base64TypeAdapter.class)
    private String action_name;
    private EnumIotCategoryType category;
    private boolean delay_switch;
    private int delay_time;
    private boolean duration_switch;
    private int duration_time;
    private List<TriggerActionClientBean> iot_client_list = new ArrayList();
    @SerializedName("detail")
    private i jsonDetail;
    private Object realDetail;
    private String scene_id;
    private int subcategory;
    private String task_id;

    public OneClickActionBean clone() {
        OneClickActionBean oneClickActionBean;
        CloneNotSupportedException e10;
        Object clone;
        try {
            oneClickActionBean = (OneClickActionBean) super.clone();
            try {
                Object obj = this.realDetail;
                if (obj != null) {
                    if (obj instanceof LightStripDetail) {
                        clone = ((LightStripDetail) obj).clone();
                    } else if (obj instanceof LightDetail) {
                        clone = ((LightDetail) obj).clone();
                    } else if (obj instanceof LockDetail) {
                        clone = ((LockDetail) obj).clone();
                    } else if (obj instanceof SwitchDetail) {
                        clone = ((SwitchDetail) obj).clone();
                    } else if (obj instanceof OccupancyTagDetail) {
                        clone = ((OccupancyTagDetail) obj).clone();
                    } else if (obj instanceof SensorDetail) {
                        clone = ((SensorDetail) obj).clone();
                    } else if (obj instanceof ThermostatDetail) {
                        clone = ((ThermostatDetail) obj).clone();
                    } else if (obj instanceof NetworkDeviceActionDetail) {
                        clone = ((NetworkDeviceActionDetail) obj).clone();
                    } else if (obj instanceof NotificationActionDetail) {
                        clone = ((NotificationActionDetail) obj).clone();
                    }
                    oneClickActionBean.setDetail(clone);
                }
                List<TriggerActionClientBean> list = this.iot_client_list;
                if (list != null && list.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (TriggerActionClientBean clone2 : this.iot_client_list) {
                        arrayList.add(clone2.clone());
                    }
                    oneClickActionBean.setIot_client_list(arrayList);
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return oneClickActionBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            oneClickActionBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return oneClickActionBean;
        }
        return oneClickActionBean;
    }

    public String getAction_id() {
        return this.action_id;
    }

    public String getAction_name() {
        return this.action_name;
    }

    public EnumIotCategoryType getCategory() {
        return this.category;
    }

    public int getDelay_time() {
        return this.delay_time;
    }

    public Object getDetail() {
        return this.realDetail;
    }

    public int getDuration_time() {
        return this.duration_time;
    }

    public List<TriggerActionClientBean> getIot_client_list() {
        return this.iot_client_list;
    }

    public i getJsonDetail() {
        return this.jsonDetail;
    }

    public String getScene_id() {
        return this.scene_id;
    }

    public int getSubcategory() {
        return this.subcategory;
    }

    public String getTask_id() {
        return this.task_id;
    }

    public boolean isDelay_switch() {
        return this.delay_switch;
    }

    public boolean isDuration_switch() {
        return this.duration_switch;
    }

    public void setAction_id(String str) {
        this.action_id = str;
    }

    public void setAction_name(String str) {
        this.action_name = str;
    }

    public void setCategory(EnumIotCategoryType enumIotCategoryType) {
        this.category = enumIotCategoryType;
    }

    public void setDelay_switch(boolean z10) {
        this.delay_switch = z10;
    }

    public void setDelay_time(int i10) {
        this.delay_time = i10;
    }

    public void setDetail(Object obj) {
        this.realDetail = obj;
    }

    public void setDuration_switch(boolean z10) {
        this.duration_switch = z10;
    }

    public void setDuration_time(int i10) {
        this.duration_time = i10;
    }

    public void setIot_client_list(List<TriggerActionClientBean> list) {
        this.iot_client_list = list;
    }

    public void setJsonDetail(i iVar) {
        this.jsonDetail = iVar;
    }

    public void setScene_id(String str) {
        this.scene_id = str;
    }

    public void setSubcategory(int i10) {
        this.subcategory = i10;
    }

    public void setTask_id(String str) {
        this.task_id = str;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.task_id != null) {
            arrayList.add("task_id");
            arrayList2.add(this.task_id);
        }
        if (this.scene_id != null) {
            arrayList.add("scene_id");
            arrayList2.add(this.scene_id);
        }
        if (this.action_id != null) {
            arrayList.add("action_id");
            arrayList2.add(this.action_id);
        }
        if (this.action_name != null) {
            arrayList.add("action_name");
            arrayList2.add(a.e(this.action_name));
        }
        if (this.category != null) {
            arrayList.add("category");
            arrayList2.add(this.category.toString());
            EnumIotCategoryType enumIotCategoryType = this.category;
            if (enumIotCategoryType == EnumIotCategoryType.LIGHT || enumIotCategoryType == EnumIotCategoryType.LIGHT_STRIP || enumIotCategoryType == EnumIotCategoryType.SWITCH || enumIotCategoryType == EnumIotCategoryType.NETWORK_DEVICE) {
                arrayList.add("duration_switch");
                arrayList2.add(Boolean.valueOf(this.duration_switch));
                arrayList.add("duration_time");
                arrayList2.add(Integer.valueOf(this.duration_time));
            }
        }
        arrayList.add("delay_switch");
        arrayList2.add(Boolean.valueOf(this.delay_switch));
        arrayList.add("delay_time");
        arrayList2.add(Integer.valueOf(this.delay_time));
        arrayList.add("subcategory");
        arrayList2.add(Integer.valueOf(this.subcategory));
        if (this.realDetail != null) {
            arrayList.add(AntivirusAnalysis.LABEL_SECURITY_LOCATION_TYPE_DETAIL);
            arrayList2.add(this.realDetail);
        }
        if (this.iot_client_list != null) {
            arrayList.add("iot_client_list");
            arrayList2.add(this.iot_client_list);
        }
        return b.c(arrayList, arrayList2);
    }
}
