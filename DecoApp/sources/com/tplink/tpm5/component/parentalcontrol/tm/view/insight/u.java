package com.tplink.tpm5.component.parentalcontrol.tm.view.insight;

import android.view.View;
import androidx.appcompat.app.c;

public final /* synthetic */ class u implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentControlTMInsightsActivity f76091a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f76092b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c f76093c;

    public /* synthetic */ u(ParentControlTMInsightsActivity parentControlTMInsightsActivity, String str, c cVar) {
        this.f76091a = parentControlTMInsightsActivity;
        this.f76092b = str;
        this.f76093c = cVar;
    }

    public final void onClick(View view) {
        this.f76091a.S3(this.f76092b, this.f76093c, view);
    }
}
