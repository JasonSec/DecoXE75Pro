package com.tplink.tpm5.component.parentalcontrol.tm.view.insight;

import android.view.View;
import androidx.appcompat.app.c;

public final /* synthetic */ class z0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentControlTMInsightsHistoryActivity f76104a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f76105b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c f76106c;

    public /* synthetic */ z0(ParentControlTMInsightsHistoryActivity parentControlTMInsightsHistoryActivity, String str, c cVar) {
        this.f76104a = parentControlTMInsightsHistoryActivity;
        this.f76105b = str;
        this.f76106c = cVar;
    }

    public final void onClick(View view) {
        this.f76104a.p3(this.f76105b, this.f76106c, view);
    }
}
