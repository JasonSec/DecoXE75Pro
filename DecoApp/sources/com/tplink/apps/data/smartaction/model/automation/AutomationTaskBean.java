package com.tplink.apps.data.smartaction.model.automation;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean;
import com.tplink.apps.extensions.json.Base64TypeAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import xd.a;

public class AutomationTaskBean implements Serializable, Cloneable {
    private List<ShortcutActionBean> action_list = new ArrayList();
    private int from_time;
    private boolean is_enable;
    private int repeat_time;
    @SerializedName("sub_type")
    private String subType = "automation";
    private String task_id;
    private String task_mode;
    @JsonAdapter(Base64TypeAdapter.class)
    private String task_name;
    private int to_time;
    private List<AutomationTriggerBean> trigger_list = new ArrayList();

    public AutomationTaskBean clone() {
        AutomationTaskBean automationTaskBean;
        CloneNotSupportedException e10;
        try {
            automationTaskBean = (AutomationTaskBean) super.clone();
            try {
                List<AutomationTriggerBean> list = this.trigger_list;
                if (list != null && list.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (AutomationTriggerBean clone : this.trigger_list) {
                        arrayList.add(clone.clone());
                    }
                    automationTaskBean.setTrigger_list(arrayList);
                }
                List<ShortcutActionBean> list2 = this.action_list;
                if (list2 != null && list2.size() > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    for (ShortcutActionBean clone2 : this.action_list) {
                        arrayList2.add(clone2.clone());
                    }
                    automationTaskBean.setAction_list(arrayList2);
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return automationTaskBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            automationTaskBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return automationTaskBean;
        }
        return automationTaskBean;
    }

    public List<ShortcutActionBean> getAction_list() {
        return this.action_list;
    }

    public int getFrom_time() {
        return this.from_time;
    }

    public int getRepeat_time() {
        return this.repeat_time;
    }

    public String getSubType() {
        return this.subType;
    }

    public String getTask_id() {
        return this.task_id;
    }

    public String getTask_mode() {
        return this.task_mode;
    }

    public String getTask_name() {
        return this.task_name;
    }

    public int getTo_time() {
        return this.to_time;
    }

    public List<AutomationTriggerBean> getTrigger_list() {
        return this.trigger_list;
    }

    public boolean isSubTypeAutomation() {
        return "automation".equals(this.subType);
    }

    public boolean isSubTypeSchedule() {
        return "schedule".equals(this.subType);
    }

    public boolean is_enable() {
        return this.is_enable;
    }

    public void merge(AutomationTaskBean automationTaskBean) {
        String str = automationTaskBean.task_id;
        if (str != null) {
            this.task_id = str;
        }
        String str2 = automationTaskBean.task_name;
        if (str2 != null) {
            this.task_name = str2;
        }
        String str3 = automationTaskBean.task_mode;
        if (str3 != null) {
            this.task_mode = str3;
        }
        this.from_time = automationTaskBean.from_time;
        this.to_time = automationTaskBean.to_time;
        this.repeat_time = automationTaskBean.repeat_time;
        this.is_enable = automationTaskBean.is_enable;
        this.subType = automationTaskBean.subType;
        List<AutomationTriggerBean> list = automationTaskBean.trigger_list;
        if (list != null && !list.isEmpty()) {
            if (this.trigger_list == null) {
                this.trigger_list = new ArrayList();
            }
            this.trigger_list.clear();
            for (AutomationTriggerBean clone : automationTaskBean.trigger_list) {
                this.trigger_list.add(clone.clone());
            }
        }
        List<ShortcutActionBean> list2 = automationTaskBean.action_list;
        if (list2 != null && !list2.isEmpty()) {
            if (this.action_list == null) {
                this.action_list = new ArrayList();
            }
            this.action_list.clear();
            for (ShortcutActionBean clone2 : automationTaskBean.action_list) {
                this.action_list.add(clone2.clone());
            }
        }
    }

    public void setAction_list(List<ShortcutActionBean> list) {
        this.action_list = list;
    }

    public void setFrom_time(int i10) {
        this.from_time = i10;
    }

    public void setIs_enable(boolean z10) {
        this.is_enable = z10;
    }

    public void setRepeat_time(int i10) {
        this.repeat_time = i10;
    }

    public void setSubType(String str) {
        this.subType = str;
    }

    public void setTask_id(String str) {
        this.task_id = str;
    }

    public void setTask_mode(String str) {
        this.task_mode = str;
    }

    public void setTask_name(String str) {
        this.task_name = str;
    }

    public void setTo_time(int i10) {
        this.to_time = i10;
    }

    public void setTrigger_list(List<AutomationTriggerBean> list) {
        this.trigger_list = list;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.task_id != null) {
            arrayList.add("task_id");
            arrayList2.add(this.task_id);
        }
        if (this.task_name != null) {
            arrayList.add("task_name");
            arrayList2.add(a.e(this.task_name));
        }
        if (this.task_mode != null) {
            arrayList.add("task_mode");
            arrayList2.add(this.task_mode);
            if (this.task_mode.equals("certain_time") || this.task_mode.equals("period")) {
                arrayList.add("from_time");
                arrayList2.add(Integer.valueOf(this.from_time));
            }
            if (this.task_mode.equals("period")) {
                arrayList.add("to_time");
                arrayList2.add(Integer.valueOf(this.to_time));
            }
        }
        arrayList.add("is_enable");
        arrayList2.add(Boolean.valueOf(this.is_enable));
        arrayList.add("repeat_time");
        arrayList2.add(Integer.valueOf(this.repeat_time));
        arrayList.add("sub_type");
        arrayList2.add(this.subType);
        if (this.trigger_list != null) {
            arrayList.add("trigger_list");
            arrayList2.add(this.trigger_list);
        }
        if (this.action_list != null) {
            arrayList.add("action_list");
            arrayList2.add(this.action_list);
        }
        return com.tplink.apps.data.iot.client.util.a.a(arrayList, arrayList2);
    }
}
