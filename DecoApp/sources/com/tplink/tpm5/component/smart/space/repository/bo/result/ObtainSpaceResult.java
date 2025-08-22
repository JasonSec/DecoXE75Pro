package com.tplink.tpm5.component.smart.space.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.smart.space.repository.bo.SpaceBean;
import java.util.ArrayList;
import java.util.List;

public class ObtainSpaceResult {
    @SerializedName("space_count_max")
    private int maxSpaceCount;
    @SerializedName("space_list")
    private List<SpaceBean> spaceBeanList;

    public ObtainSpaceResult() {
        this.spaceBeanList = new ArrayList();
    }

    public ObtainSpaceResult(int i10, List<SpaceBean> list) {
        new ArrayList();
        this.maxSpaceCount = i10;
        this.spaceBeanList = list;
    }

    public int getMaxSpaceCount() {
        return this.maxSpaceCount;
    }

    public List<SpaceBean> getSpaceBeanList() {
        return this.spaceBeanList;
    }

    public void setMaxSpaceCount(int i10) {
        this.maxSpaceCount = i10;
    }

    public void setSpaceBeanList(List<SpaceBean> list) {
        this.spaceBeanList = list;
    }
}
