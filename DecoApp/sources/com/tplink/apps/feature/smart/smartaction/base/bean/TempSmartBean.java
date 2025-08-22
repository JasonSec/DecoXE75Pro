package com.tplink.apps.feature.smart.smartaction.base.bean;

import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.smartaction.model.automation.AutomationTriggerBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean;
import com.tplink.apps.feature.smart.smartaction.trigger.bean.SmartTriggerTimeBean;
import java.io.Serializable;
import java.util.List;

public class TempSmartBean implements Serializable {
    private ShortcutActionBean actionBean;
    private List<EnumIotCategoryType> categoryTypeList;
    private List<String> existIds;
    private boolean isAvailable;
    private String key;
    private SmartTriggerTimeBean timeBean;
    private AutomationTriggerBean triggerBean;

    public TempSmartBean() {
        this.isAvailable = true;
    }

    public TempSmartBean(String str, AutomationTriggerBean automationTriggerBean) {
        this.isAvailable = true;
        this.key = str;
        this.triggerBean = automationTriggerBean;
    }

    public TempSmartBean(String str, AutomationTriggerBean automationTriggerBean, boolean z10) {
        this.key = str;
        this.triggerBean = automationTriggerBean;
        this.isAvailable = z10;
    }

    public TempSmartBean(String str, ShortcutActionBean shortcutActionBean) {
        this.isAvailable = true;
        this.key = str;
        this.actionBean = shortcutActionBean;
    }

    public TempSmartBean(String str, ShortcutActionBean shortcutActionBean, boolean z10) {
        this.key = str;
        this.actionBean = shortcutActionBean;
        this.isAvailable = z10;
    }

    public ShortcutActionBean getActionBean() {
        return this.actionBean;
    }

    public List<EnumIotCategoryType> getCategoryTypeList() {
        return this.categoryTypeList;
    }

    public List<String> getExistIds() {
        return this.existIds;
    }

    public String getKey() {
        return this.key;
    }

    public SmartTriggerTimeBean getTimeBean() {
        return this.timeBean;
    }

    public AutomationTriggerBean getTriggerBean() {
        return this.triggerBean;
    }

    public boolean isAvailable() {
        return this.isAvailable;
    }

    public void setActionBean(ShortcutActionBean shortcutActionBean) {
        this.actionBean = shortcutActionBean;
    }

    public void setAvailable(boolean z10) {
        this.isAvailable = z10;
    }

    public void setCategoryTypeList(List<EnumIotCategoryType> list) {
        this.categoryTypeList = list;
    }

    public void setExistIds(List<String> list) {
        this.existIds = list;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public SmartTriggerTimeBean setTimeBean(SmartTriggerTimeBean smartTriggerTimeBean) {
        this.timeBean = smartTriggerTimeBean;
        return smartTriggerTimeBean;
    }

    public void setTriggerBean(AutomationTriggerBean automationTriggerBean) {
        this.triggerBean = automationTriggerBean;
    }
}
