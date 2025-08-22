package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo;

import com.google.gson.annotations.SerializedName;

public class HomeCareCategoryAppBean {
    @SerializedName("category_id")
    private int categoryId;
    @SerializedName("elapsed_time")
    private int elapsedTime;

    public HomeCareCategoryAppBean(int i10, int i11) {
        this.categoryId = i10;
        this.elapsedTime = i11;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public int getElapsedTime() {
        return this.elapsedTime;
    }

    public void setCategoryId(int i10) {
        this.categoryId = i10;
    }

    public void setElapsedTime(int i10) {
        this.elapsedTime = i10;
    }
}
