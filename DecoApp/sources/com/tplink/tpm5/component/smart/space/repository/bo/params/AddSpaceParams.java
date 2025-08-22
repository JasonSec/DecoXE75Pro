package com.tplink.tpm5.component.smart.space.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.smart.space.repository.bo.SpaceBean;

public class AddSpaceParams {
    @SerializedName("space_info")
    private SpaceBean spaceBean;

    public AddSpaceParams() {
    }

    public AddSpaceParams(SpaceBean spaceBean2) {
        this.spaceBean = spaceBean2;
    }

    public SpaceBean getSpaceBean() {
        return this.spaceBean;
    }

    public void setSpaceBean(SpaceBean spaceBean2) {
        this.spaceBean = spaceBean2;
    }
}
