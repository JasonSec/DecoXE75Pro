package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.view.View;
import androidx.appcompat.app.c;

public final /* synthetic */ class p4 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentControlHistoryActivity f36893a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f36894b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c f36895c;

    public /* synthetic */ p4(ParentControlHistoryActivity parentControlHistoryActivity, String str, c cVar) {
        this.f36893a = parentControlHistoryActivity;
        this.f36894b = str;
        this.f36895c = cVar;
    }

    public final void onClick(View view) {
        this.f36893a.I2(this.f36894b, this.f36895c, view);
    }
}
