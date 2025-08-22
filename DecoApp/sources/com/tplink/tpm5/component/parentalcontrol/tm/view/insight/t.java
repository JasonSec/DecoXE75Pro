package com.tplink.tpm5.component.parentalcontrol.tm.view.insight;

import android.view.View;
import androidx.appcompat.app.c;

public final /* synthetic */ class t implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentControlTMInsightsActivity f76087a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f76088b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c f76089c;

    public /* synthetic */ t(ParentControlTMInsightsActivity parentControlTMInsightsActivity, String str, c cVar) {
        this.f76087a = parentControlTMInsightsActivity;
        this.f76088b = str;
        this.f76089c = cVar;
    }

    public final void onClick(View view) {
        this.f76087a.R3(this.f76088b, this.f76089c, view);
    }
}
