package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.BedTimeBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.FilterLevelDetailBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.TimeLimitBean;

public class OwnerObtainResult {
    @SerializedName("bed_time")
    private BedTimeBean bedTimeBean;
    @SerializedName("filter_level")
    private EnumTMPParentalControlFilterLevel filterLevel;
    @SerializedName("filter_level_detail")
    private FilterLevelDetailBean filterLevelDetailBean;
    @SerializedName("insights")
    @Expose(serialize = false)
    private int insightTimes;
    @SerializedName("internet_blocked")
    private boolean isInternetBlock;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    @SerializedName("owner_id")
    private String ownerId;
    @SerializedName("time_limits")
    private TimeLimitBean timeLimitBean;
    private Integer weekend;
    private Integer workday;

    public BedTimeBean getBedTimeBean() {
        return this.bedTimeBean;
    }

    public EnumTMPParentalControlFilterLevel getFilterLevel() {
        return this.filterLevel;
    }

    public FilterLevelDetailBean getFilterLevelDetailBean() {
        return this.filterLevelDetailBean;
    }

    public int getInsightTimes() {
        return this.insightTimes;
    }

    public String getName() {
        return this.name;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public TimeLimitBean getTimeLimitBean() {
        return this.timeLimitBean;
    }

    public Integer getWeekend() {
        return this.weekend;
    }

    public Integer getWorkday() {
        return this.workday;
    }

    public boolean isInternetBlock() {
        return this.isInternetBlock;
    }

    public void setBedTimeBean(BedTimeBean bedTimeBean2) {
        this.bedTimeBean = bedTimeBean2;
    }

    public void setFilterLevel(EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel) {
        this.filterLevel = enumTMPParentalControlFilterLevel;
    }

    public void setFilterLevelDetailBean(FilterLevelDetailBean filterLevelDetailBean2) {
        this.filterLevelDetailBean = filterLevelDetailBean2;
    }

    public void setInsightTimes(int i10) {
        this.insightTimes = i10;
    }

    public void setInternetBlock(boolean z10) {
        this.isInternetBlock = z10;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setTimeLimitBean(TimeLimitBean timeLimitBean2) {
        this.timeLimitBean = timeLimitBean2;
    }

    public void setWeekend(Integer num) {
        this.weekend = num;
    }

    public void setWorkday(Integer num) {
        this.workday = num;
    }

    public OwnerBean toOwnerBean() {
        OwnerBean ownerBean = new OwnerBean();
        ownerBean.setOwnerId(this.ownerId);
        ownerBean.setName(this.name);
        ownerBean.setInternetBlock(this.isInternetBlock);
        ownerBean.setInsightTimes(this.insightTimes);
        ownerBean.setFilterLevel(this.filterLevel);
        ownerBean.setFilterLevelDetailBean(this.filterLevelDetailBean);
        ownerBean.setTimeLimitBean(this.timeLimitBean);
        ownerBean.setBedTimeBean(this.bedTimeBean);
        ownerBean.setWorkday(this.workday);
        ownerBean.setWeekend(this.weekend);
        return ownerBean;
    }
}
