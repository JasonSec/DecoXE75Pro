package com.tplink.tpm5.component.more.wireless.viewmodel;

import com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import ol.o;

public final /* synthetic */ class m2 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a3 f71827a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WirelessSettingAdvancedBean f71828b;

    public /* synthetic */ m2(a3 a3Var, WirelessSettingAdvancedBean wirelessSettingAdvancedBean) {
        this.f71827a = a3Var;
        this.f71828b = wirelessSettingAdvancedBean;
    }

    public final Object apply(Object obj) {
        return this.f71827a.x1(this.f71828b, (WirelessHostBean) obj);
    }
}
