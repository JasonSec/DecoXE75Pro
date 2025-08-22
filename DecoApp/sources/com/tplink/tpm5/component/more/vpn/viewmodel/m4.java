package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.google.android.gms.tasks.OnFailureListener;

public final /* synthetic */ class m4 implements OnFailureListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WireGuardVPNClientViewModel f70253a;

    public /* synthetic */ m4(WireGuardVPNClientViewModel wireGuardVPNClientViewModel) {
        this.f70253a = wireGuardVPNClientViewModel;
    }

    public final void onFailure(Exception exc) {
        WireGuardVPNClientViewModel.u1(this.f70253a, exc);
    }
}
