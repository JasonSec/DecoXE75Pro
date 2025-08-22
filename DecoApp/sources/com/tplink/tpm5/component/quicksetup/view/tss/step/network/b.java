package com.tplink.tpm5.component.quicksetup.view.tss.step.network;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshTssWifiSettingFragment f78499a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f78500b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f78501c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f78502d;

    public /* synthetic */ b(MeshTssWifiSettingFragment meshTssWifiSettingFragment, String str, String str2, TPModalBottomSheet tPModalBottomSheet) {
        this.f78499a = meshTssWifiSettingFragment;
        this.f78500b = str;
        this.f78501c = str2;
        this.f78502d = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f78499a.I3(this.f78500b, this.f78501c, this.f78502d, view);
    }
}
