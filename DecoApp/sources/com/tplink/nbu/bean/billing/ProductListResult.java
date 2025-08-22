package com.tplink.nbu.bean.billing;

import java.util.ArrayList;
import java.util.List;

public class ProductListResult {
    private List<ProductBean> productList;

    public List<ProductBean> getProductList() {
        return this.productList;
    }

    public List<String> getProductSkuList() {
        ArrayList arrayList = new ArrayList();
        List<ProductBean> list = this.productList;
        if (list != null) {
            for (ProductBean sku : list) {
                arrayList.add(sku.getSku());
            }
        }
        return arrayList;
    }

    public void setProductList(List<ProductBean> list) {
        this.productList = list;
    }
}
