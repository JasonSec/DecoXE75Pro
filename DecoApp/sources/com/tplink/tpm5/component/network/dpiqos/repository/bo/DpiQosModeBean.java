package com.tplink.tpm5.component.network.dpiqos.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.util.List;

public class DpiQosModeBean {
    @SerializedName("app_list")
    private List<Integer> appList;
    @SerializedName("category_list")
    private List<Integer> categoryList;
    private String icon;

    /* renamed from: id  reason: collision with root package name */
    private String f74040id;
    @SerializedName("is_all_apply")
    private Boolean isAllAppApply;
    @SerializedName("is_speed_up_mode")
    private Boolean isSpeedUpMode;
    private String mode;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    private Integer priority;
    private Boolean selected;
    @SerializedName("speed_up_apps")
    private SpeedUpAppBean speedUpApps;

    public DpiQosModeBean() {
    }

    public DpiQosModeBean(String str, Boolean bool, String str2, String str3, Boolean bool2, Integer num, String str4, Boolean bool3, List<Integer> list, List<Integer> list2, SpeedUpAppBean speedUpAppBean) {
        this.f74040id = str;
        this.selected = bool;
        this.name = str2;
        this.mode = str3;
        this.isSpeedUpMode = bool2;
        this.priority = num;
        this.icon = str4;
        this.isAllAppApply = bool3;
        this.categoryList = list;
        this.appList = list2;
        this.speedUpApps = speedUpAppBean;
    }

    public List<Integer> getAppList() {
        return this.appList;
    }

    public List<Integer> getCategoryList() {
        return this.categoryList;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getId() {
        return this.f74040id;
    }

    public String getMode() {
        return this.mode;
    }

    public String getName() {
        return this.name;
    }

    public Integer getPriority() {
        return this.priority;
    }

    public SpeedUpAppBean getSpeedUpApps() {
        return this.speedUpApps;
    }

    public Boolean getSpeedUpMode() {
        return this.isSpeedUpMode;
    }

    public Boolean isAllAppApply() {
        return this.isAllAppApply;
    }

    public Boolean isSelected() {
        return this.selected;
    }

    public void setAllAppApply(Boolean bool) {
        this.isAllAppApply = bool;
    }

    public void setAppList(List<Integer> list) {
        this.appList = list;
    }

    public void setCategoryList(List<Integer> list) {
        this.categoryList = list;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setId(String str) {
        this.f74040id = str;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPriority(Integer num) {
        this.priority = num;
    }

    public void setSelected(Boolean bool) {
        this.selected = bool;
    }

    public void setSpeedUpApps(SpeedUpAppBean speedUpAppBean) {
        this.speedUpApps = speedUpAppBean;
    }

    public void setSpeedUpMode(Boolean bool) {
        this.isSpeedUpMode = bool;
    }
}
