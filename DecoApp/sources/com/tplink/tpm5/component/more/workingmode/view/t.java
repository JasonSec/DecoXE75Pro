package com.tplink.tpm5.component.more.workingmode.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class t implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OfflineDetectionActivity f72018a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet.Builder f72019b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f72020c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f72021d;

    public /* synthetic */ t(OfflineDetectionActivity offlineDetectionActivity, TPModalBottomSheet.Builder builder, int i10, String str) {
        this.f72018a = offlineDetectionActivity;
        this.f72019b = builder;
        this.f72020c = i10;
        this.f72021d = str;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f72018a.P2(this.f72019b, this.f72020c, this.f72021d, view, z10);
    }
}
