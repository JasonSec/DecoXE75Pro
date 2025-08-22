package com.tplink.tpm5.component.more.vlan.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.vlan.bean.DevicePortItem;

public final /* synthetic */ class a implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IPTVPortActivity f65860a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f65861b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DevicePortItem f65862c;

    public /* synthetic */ a(IPTVPortActivity iPTVPortActivity, int i10, DevicePortItem devicePortItem) {
        this.f65860a = iPTVPortActivity;
        this.f65861b = i10;
        this.f65862c = devicePortItem;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f65860a.u2(this.f65861b, this.f65862c, dialogInterface, i10);
    }
}
