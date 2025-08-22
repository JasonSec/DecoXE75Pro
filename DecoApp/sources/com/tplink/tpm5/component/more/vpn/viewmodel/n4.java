package com.tplink.tpm5.component.more.vpn.viewmodel;

import android.content.Context;
import android.net.Uri;
import ol.a;

public final /* synthetic */ class n4 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f70261a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Uri f70262b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ WireGuardVPNClientViewModel f70263c;

    public /* synthetic */ n4(Context context, Uri uri, WireGuardVPNClientViewModel wireGuardVPNClientViewModel) {
        this.f70261a = context;
        this.f70262b = uri;
        this.f70263c = wireGuardVPNClientViewModel;
    }

    public final void run() {
        WireGuardVPNClientViewModel.q1(this.f70261a, this.f70262b, this.f70263c);
    }
}
