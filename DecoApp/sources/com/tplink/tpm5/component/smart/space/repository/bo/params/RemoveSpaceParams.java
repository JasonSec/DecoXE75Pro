package com.tplink.tpm5.component.smart.space.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.smart.space.repository.bo.SpaceBean;
import java.util.ArrayList;
import java.util.List;

public class RemoveSpaceParams {
    @SerializedName("space_id_list")
    private List<SpaceBean> spaceBeanList;

    public RemoveSpaceParams() {
        this.spaceBeanList = new ArrayList();
    }

    public RemoveSpaceParams(List<String> list) {
        this.spaceBeanList = new ArrayList();
        this.spaceBeanList = new ArrayList();
        for (String spaceId : list) {
            SpaceBean spaceBean = new SpaceBean();
            spaceBean.setSpaceId(spaceId);
            this.spaceBeanList.add(spaceBean);
        }
    }

    public List<SpaceBean> getSpaceBeanList() {
        return this.spaceBeanList;
    }

    public void setSpaceBeanList(List<SpaceBean> list) {
        this.spaceBeanList = list;
    }
}
