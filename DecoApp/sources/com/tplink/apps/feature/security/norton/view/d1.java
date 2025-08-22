package com.tplink.apps.feature.security.norton.view;

import android.content.Context;
import android.content.DialogInterface;

public final /* synthetic */ class d1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PortCheckerScanFragment f39842a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f39843b;

    public /* synthetic */ d1(PortCheckerScanFragment portCheckerScanFragment, Context context) {
        this.f39842a = portCheckerScanFragment;
        this.f39843b = context;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        PortCheckerScanFragment.K1(this.f39842a, this.f39843b, dialogInterface, i10);
    }
}
