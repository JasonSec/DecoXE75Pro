package com.tplink.tpm5.component.more.vpn.viewmodel;

import android.content.Context;
import android.net.Uri;
import ol.a;

public final /* synthetic */ class n3 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VPNServerViewModel f70258a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f70259b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Uri f70260c;

    public /* synthetic */ n3(VPNServerViewModel vPNServerViewModel, Context context, Uri uri) {
        this.f70258a = vPNServerViewModel;
        this.f70259b = context;
        this.f70260c = uri;
    }

    public final void run() {
        VPNServerViewModel.Q1(this.f70258a, this.f70259b, this.f70260c);
    }
}
