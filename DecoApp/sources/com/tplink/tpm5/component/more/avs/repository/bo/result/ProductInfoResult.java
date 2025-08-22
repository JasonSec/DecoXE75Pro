package com.tplink.tpm5.component.more.avs.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductInfoBean;
import java.util.List;

public class ProductInfoResult {
    @SerializedName("products")
    private List<ProductInfoBean> productList;

    public List<ProductInfoBean> getProductList() {
        return this.productList;
    }

    public void setProductList(List<ProductInfoBean> list) {
        this.productList = list;
    }
}
