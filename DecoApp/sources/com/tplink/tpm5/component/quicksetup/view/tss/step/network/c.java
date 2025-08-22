package com.tplink.tpm5.component.quicksetup.view.tss.step.network;

import android.view.View;
import com.tplink.design.list.TPTwoLineItemView;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshTssWifiSettingFragment f78503a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f78504b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPTwoLineItemView f78505c;

    public /* synthetic */ c(MeshTssWifiSettingFragment meshTssWifiSettingFragment, String str, TPTwoLineItemView tPTwoLineItemView) {
        this.f78503a = meshTssWifiSettingFragment;
        this.f78504b = str;
        this.f78505c = tPTwoLineItemView;
    }

    public final void onClick(View view) {
        this.f78503a.P3(this.f78504b, this.f78505c, view);
    }
}
