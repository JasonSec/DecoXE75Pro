package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.google.android.gms.tasks.OnSuccessListener;
import gm.l;

public final /* synthetic */ class l4 implements OnSuccessListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f70245a;

    public /* synthetic */ l4(l lVar) {
        this.f70245a = lVar;
    }

    public final void onSuccess(Object obj) {
        WireGuardVPNClientViewModel.t1(this.f70245a, obj);
    }
}
