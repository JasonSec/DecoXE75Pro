package com.tplink.tpm5.component.more.wireless.view;

import android.view.View;
import androidx.core.util.n;
import com.tplink.tpm5.util.spannable.d;

/* renamed from: com.tplink.tpm5.component.more.wireless.view.if  reason: invalid class name */
public final /* synthetic */ class Cif implements d.s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WirelessSyncAfcCardFragment f71398a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n f71399b;

    public /* synthetic */ Cif(WirelessSyncAfcCardFragment wirelessSyncAfcCardFragment, n nVar) {
        this.f71398a = wirelessSyncAfcCardFragment;
        this.f71399b = nVar;
    }

    public final void onClick(View view) {
        this.f71398a.I1(this.f71399b, view);
    }
}
