package com.tplink.tpm5.component.more.wireless.view;

import android.view.View;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;

public final /* synthetic */ class jd implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WirelessSettingSupport6GFragment f71414a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WirelessHostBean f71415b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Boolean f71416c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Boolean f71417d;

    public /* synthetic */ jd(WirelessSettingSupport6GFragment wirelessSettingSupport6GFragment, WirelessHostBean wirelessHostBean, Boolean bool, Boolean bool2) {
        this.f71414a = wirelessSettingSupport6GFragment;
        this.f71415b = wirelessHostBean;
        this.f71416c = bool;
        this.f71417d = bool2;
    }

    public final void onClick(View view) {
        this.f71414a.j3(this.f71415b, this.f71416c, this.f71417d, view);
    }
}
