package com.tplink.tpm5.component.more.report.tm.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class AutomationBean implements Serializable {
    @SerializedName("execute_count")
    private int executeCount;
    @SerializedName("inactive_list")
    private List<ShortcutAutoInfoBean> inactiveList = new ArrayList();
    @SerializedName("most_popular")
    private ShortcutAutoInfoBean mostPopular;

    public int getExecuteCount() {
        return this.executeCount;
    }

    public List<ShortcutAutoInfoBean> getInactiveList() {
        return this.inactiveList;
    }

    public ShortcutAutoInfoBean getMostPopular() {
        return this.mostPopular;
    }

    public void setExecuteCount(int i10) {
        this.executeCount = i10;
    }

    public void setInactiveList(List<ShortcutAutoInfoBean> list) {
        this.inactiveList = list;
    }

    public void setMostPopular(ShortcutAutoInfoBean shortcutAutoInfoBean) {
        this.mostPopular = shortcutAutoInfoBean;
    }
}
