package com.tplink.tpm5.component.more.avs.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductMetaInfoBean;
import java.util.List;

public class ProductMetadataResult {
    @SerializedName("products")
    private List<ProductMetaInfoBean> productMetaInfoList;

    public List<ProductMetaInfoBean> getProductMetaInfoList() {
        return this.productMetaInfoList;
    }

    public void setProductMetaInfoList(List<ProductMetaInfoBean> list) {
        this.productMetaInfoList = list;
    }
}
