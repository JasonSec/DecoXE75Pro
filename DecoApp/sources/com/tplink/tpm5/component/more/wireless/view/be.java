package com.tplink.tpm5.component.more.wireless.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;

public final /* synthetic */ class be implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WirelessSettingSupport6GFragment f71272a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WirelessHostBean f71273b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Boolean f71274c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Boolean f71275d;

    public /* synthetic */ be(WirelessSettingSupport6GFragment wirelessSettingSupport6GFragment, WirelessHostBean wirelessHostBean, Boolean bool, Boolean bool2) {
        this.f71272a = wirelessSettingSupport6GFragment;
        this.f71273b = wirelessHostBean;
        this.f71274c = bool;
        this.f71275d = bool2;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f71272a.g3(this.f71273b, this.f71274c, this.f71275d, dialogInterface, i10);
    }
}
