package com.tplink.apps.data.smartaction.model.shortcut;

import com.google.gson.annotations.JsonAdapter;
import com.tplink.apps.data.smartaction.model.automation.AutomationShortCutErrorBean;
import com.tplink.apps.extensions.json.Base64TypeAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ShortcutHistoryBean implements Serializable, Cloneable {
    private List<AutomationShortCutErrorBean> error_list = new ArrayList();
    private String history_id;
    private boolean is_success;
    private String scene_id;
    @JsonAdapter(Base64TypeAdapter.class)
    private String scene_name;
    private int scene_time;
    private EnumSceneType scene_type;

    public ShortcutHistoryBean clone() {
        ShortcutHistoryBean shortcutHistoryBean;
        CloneNotSupportedException e10;
        try {
            shortcutHistoryBean = (ShortcutHistoryBean) super.clone();
            try {
                List<AutomationShortCutErrorBean> list = this.error_list;
                if (list != null && list.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (AutomationShortCutErrorBean clone : this.error_list) {
                        arrayList.add(clone.clone());
                    }
                    shortcutHistoryBean.setError_list(arrayList);
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return shortcutHistoryBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            shortcutHistoryBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return shortcutHistoryBean;
        }
        return shortcutHistoryBean;
    }

    public List<AutomationShortCutErrorBean> getError_list() {
        return this.error_list;
    }

    public String getHistory_id() {
        return this.history_id;
    }

    public String getScene_id() {
        return this.scene_id;
    }

    public String getScene_name() {
        return this.scene_name;
    }

    public int getScene_time() {
        return this.scene_time;
    }

    public EnumSceneType getScene_type() {
        return this.scene_type;
    }

    public boolean is_success() {
        return this.is_success;
    }

    public void setError_list(List<AutomationShortCutErrorBean> list) {
        this.error_list = list;
    }

    public void setHistory_id(String str) {
        this.history_id = str;
    }

    public void setIs_success(boolean z10) {
        this.is_success = z10;
    }

    public void setScene_id(String str) {
        this.scene_id = str;
    }

    public void setScene_name(String str) {
        this.scene_name = str;
    }

    public void setScene_time(int i10) {
        this.scene_time = i10;
    }

    public void setScene_type(EnumSceneType enumSceneType) {
        this.scene_type = enumSceneType;
    }
}
