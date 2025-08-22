package com.tplink.tpm5.component.more.workingmode.view;

import android.view.KeyEvent;
import android.widget.TextView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class w implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OfflineDetectionActivity f72024a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f72025b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f72026c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet.Builder f72027d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f72028e;

    public /* synthetic */ w(OfflineDetectionActivity offlineDetectionActivity, String str, int i10, TPModalBottomSheet.Builder builder, String str2) {
        this.f72024a = offlineDetectionActivity;
        this.f72025b = str;
        this.f72026c = i10;
        this.f72027d = builder;
        this.f72028e = str2;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f72024a.Q2(this.f72025b, this.f72026c, this.f72027d, this.f72028e, textView, i10, keyEvent);
    }
}
