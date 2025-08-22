package com.tplink.apps.feature.nat.porttriggering.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class z implements TPModalBottomSheet.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f32981a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PortTriggeringEditActivity f32982b;

    public /* synthetic */ z(boolean z10, PortTriggeringEditActivity portTriggeringEditActivity) {
        this.f32981a = z10;
        this.f32982b = portTriggeringEditActivity;
    }

    public final void a(TPModalBottomSheet tPModalBottomSheet, View view) {
        PortTriggeringEditActivity.k3(this.f32981a, this.f32982b, tPModalBottomSheet, view);
    }
}
