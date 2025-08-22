package com.tplink.tpm5.component.account.login.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class p1 implements TPModalBottomSheet.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CreateIdActivity f58674a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f58675b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f58676c;

    public /* synthetic */ p1(CreateIdActivity createIdActivity, boolean z10, String str) {
        this.f58674a = createIdActivity;
        this.f58675b = z10;
        this.f58676c = str;
    }

    public final void a(TPModalBottomSheet tPModalBottomSheet, View view) {
        this.f58674a.X2(this.f58675b, this.f58676c, tPModalBottomSheet, view);
    }
}
