package com.tplink.tpm5.component.smart.smartaction.base.bean;

import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTriggerBean;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickActionBean;
import com.tplink.tpm5.component.smart.smartaction.trigger.bean.SmartTriggerTimeBean;
import java.io.Serializable;
import java.util.List;

public class TempSmartBean implements Serializable {
    private OneClickActionBean actionBean;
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

    public TempSmartBean(String str, OneClickActionBean oneClickActionBean) {
        this.isAvailable = true;
        this.key = str;
        this.actionBean = oneClickActionBean;
    }

    public TempSmartBean(String str, OneClickActionBean oneClickActionBean, boolean z10) {
        this.key = str;
        this.actionBean = oneClickActionBean;
        this.isAvailable = z10;
    }

    public OneClickActionBean getActionBean() {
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

    public void setActionBean(OneClickActionBean oneClickActionBean) {
        this.actionBean = oneClickActionBean;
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
