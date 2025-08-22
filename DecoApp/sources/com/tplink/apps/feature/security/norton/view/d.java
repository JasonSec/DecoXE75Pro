package com.tplink.apps.feature.security.norton.view;

import android.view.View;
import com.tplink.apps.data.security.norton.model.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class d implements TPModalBottomSheet.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f39840a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MacAddressLookupActivity f39841b;

    public /* synthetic */ d(c cVar, MacAddressLookupActivity macAddressLookupActivity) {
        this.f39840a = cVar;
        this.f39841b = macAddressLookupActivity;
    }

    public final void a(TPModalBottomSheet tPModalBottomSheet, View view) {
        MacAddressLookupActivity.a3(this.f39840a, this.f39841b, tPModalBottomSheet, view);
    }
}
