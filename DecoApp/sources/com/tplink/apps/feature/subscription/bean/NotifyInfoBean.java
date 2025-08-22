package com.tplink.apps.feature.subscription.bean;

import androidx.annotation.Keep;

@Keep
public class NotifyInfoBean {
    private Boolean getABTestInfo;
    private Boolean showShoppingCart;
    private Integer status;

    public Boolean getGetABTestInfo() {
        return this.getABTestInfo;
    }

    public Boolean getShowShoppingCart() {
        return this.showShoppingCart;
    }

    public Integer getStatus() {
        return this.status;
    }

    public void setGetABTestInfo(Boolean bool) {
        this.getABTestInfo = bool;
    }

    public void setShowShoppingCart(Boolean bool) {
        this.showShoppingCart = bool;
    }

    public void setStatus(Integer num) {
        this.status = num;
    }
}
