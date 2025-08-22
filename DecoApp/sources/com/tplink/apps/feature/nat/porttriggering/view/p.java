package com.tplink.apps.feature.nat.porttriggering.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class p implements TPModalBottomSheet.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PortTriggeringAddSheet f32971a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f32972b;

    public /* synthetic */ p(PortTriggeringAddSheet portTriggeringAddSheet, boolean z10) {
        this.f32971a = portTriggeringAddSheet;
        this.f32972b = z10;
    }

    public final void a(TPModalBottomSheet tPModalBottomSheet, View view) {
        PortTriggeringAddSheet.g4(this.f32971a, this.f32972b, tPModalBottomSheet, view);
    }
}
