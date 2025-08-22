package com.tplink.apps.feature.iptv.multiwan.view;

import android.content.DialogInterface;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;

public final /* synthetic */ class p0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IPTVMultiWanProfileFragment f31789a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InternetMultiWanProfile f31790b;

    public /* synthetic */ p0(IPTVMultiWanProfileFragment iPTVMultiWanProfileFragment, InternetMultiWanProfile internetMultiWanProfile) {
        this.f31789a = iPTVMultiWanProfileFragment;
        this.f31790b = internetMultiWanProfile;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        IPTVMultiWanProfileFragment.i2(this.f31789a, this.f31790b, dialogInterface, i10);
    }
}
