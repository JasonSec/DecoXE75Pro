package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.view.View;
import androidx.appcompat.app.c;

public final /* synthetic */ class q4 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentControlHistoryActivity f36903a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f36904b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c f36905c;

    public /* synthetic */ q4(ParentControlHistoryActivity parentControlHistoryActivity, String str, c cVar) {
        this.f36903a = parentControlHistoryActivity;
        this.f36904b = str;
        this.f36905c = cVar;
    }

    public final void onClick(View view) {
        this.f36903a.J2(this.f36904b, this.f36905c, view);
    }
}
