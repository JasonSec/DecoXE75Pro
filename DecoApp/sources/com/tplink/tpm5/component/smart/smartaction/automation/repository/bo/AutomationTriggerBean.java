package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.i;
import com.tplink.apps.feature.security.homeshield.bean.analysis.AntivirusAnalysis;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.libtpnetwork.utils.b;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerdetail.TriggerLightDetailBean;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerdetail.TriggerLockDetailBean;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerdetail.TriggerNetworkDeviceDetailBean;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerdetail.TriggerOccupancyTagDetailBean;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerdetail.TriggerSecurityDetailBean;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerdetail.TriggerSensorDetailBean;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerdetail.TriggerSwitchDetailBean;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerdetail.TriggerThermostatDetailBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import xd.a;

public class AutomationTriggerBean implements Serializable, Cloneable {
    private EnumIotCategoryType category;
    private List<TriggerActionClientBean> iot_client_list = new ArrayList();
    @SerializedName("detail")
    private i jsonDetail;
    private String logic_type;
    private Object realDetail;
    private String task_id;
    private String trigger_id;
    @JsonAdapter(Base64TypeAdapter.class)
    private String trigger_name;
    private int trigger_type;

    public AutomationTriggerBean clone() {
        AutomationTriggerBean automationTriggerBean;
        CloneNotSupportedException e10;
        Object clone;
        try {
            automationTriggerBean = (AutomationTriggerBean) super.clone();
            try {
                Object obj = this.realDetail;
                if (obj != null) {
                    if (obj instanceof TriggerLightDetailBean) {
                        clone = ((TriggerLightDetailBean) obj).clone();
                    } else if (obj instanceof TriggerLockDetailBean) {
                        clone = ((TriggerLockDetailBean) obj).clone();
                    } else if (obj instanceof TriggerSwitchDetailBean) {
                        clone = ((TriggerSwitchDetailBean) obj).clone();
                    } else if (obj instanceof TriggerThermostatDetailBean) {
                        clone = ((TriggerThermostatDetailBean) obj).clone();
                    } else if (obj instanceof TriggerOccupancyTagDetailBean) {
                        clone = ((TriggerOccupancyTagDetailBean) obj).clone();
                    } else if (obj instanceof TriggerSensorDetailBean) {
                        clone = ((TriggerSensorDetailBean) obj).clone();
                    } else if (obj instanceof TriggerNetworkDeviceDetailBean) {
                        clone = ((TriggerNetworkDeviceDetailBean) obj).clone();
                    } else if (obj instanceof TriggerSecurityDetailBean) {
                        clone = ((TriggerSecurityDetailBean) obj).clone();
                    }
                    automationTriggerBean.setDetail(clone);
                }
                List<TriggerActionClientBean> list = this.iot_client_list;
                if (list != null && list.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (TriggerActionClientBean clone2 : this.iot_client_list) {
                        arrayList.add(clone2.clone());
                    }
                    automationTriggerBean.setIot_client_list(arrayList);
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return automationTriggerBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            automationTriggerBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return automationTriggerBean;
        }
        return automationTriggerBean;
    }

    public EnumIotCategoryType getCategory() {
        return this.category;
    }

    public Object getDetail() {
        return this.realDetail;
    }

    public List<TriggerActionClientBean> getIot_client_list() {
        return this.iot_client_list;
    }

    public i getJsonDetail() {
        return this.jsonDetail;
    }

    public String getLogic_type() {
        return this.logic_type;
    }

    public String getTask_id() {
        return this.task_id;
    }

    public String getTrigger_id() {
        return this.trigger_id;
    }

    public String getTrigger_name() {
        return this.trigger_name;
    }

    public int getTrigger_type() {
        return this.trigger_type;
    }

    public void setCategory(EnumIotCategoryType enumIotCategoryType) {
        this.category = enumIotCategoryType;
    }

    public void setDetail(Object obj) {
        this.realDetail = obj;
    }

    public void setIot_client_list(List<TriggerActionClientBean> list) {
        this.iot_client_list = list;
    }

    public void setJsonDetail(i iVar) {
        this.jsonDetail = iVar;
    }

    public void setLogic_type(String str) {
        this.logic_type = str;
    }

    public void setTask_id(String str) {
        this.task_id = str;
    }

    public void setTrigger_id(String str) {
        this.trigger_id = str;
    }

    public void setTrigger_name(String str) {
        this.trigger_name = str;
    }

    public void setTrigger_type(int i10) {
        this.trigger_type = i10;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.trigger_id != null) {
            arrayList.add("trigger_id");
            arrayList2.add(this.trigger_id);
        }
        if (this.task_id != null) {
            arrayList.add("task_id");
            arrayList2.add(this.task_id);
        }
        if (this.trigger_name != null) {
            arrayList.add("trigger_name");
            arrayList2.add(a.e(this.trigger_name));
        }
        if (this.logic_type != null) {
            arrayList.add("logic_type");
            arrayList2.add(this.logic_type);
        }
        if (this.category != null) {
            arrayList.add("category");
            arrayList2.add(this.category.toString());
        }
        if (this.realDetail != null) {
            arrayList.add(AntivirusAnalysis.LABEL_SECURITY_LOCATION_TYPE_DETAIL);
            arrayList2.add(this.realDetail);
        }
        arrayList.add("trigger_type");
        arrayList2.add(Integer.valueOf(this.trigger_type));
        if (this.iot_client_list != null) {
            arrayList.add("iot_client_list");
            arrayList2.add(this.iot_client_list);
        }
        return b.c(arrayList, arrayList2);
    }
}
