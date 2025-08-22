package com.tplink.tpm5.component.parentalcontrol.tm.view.insight;

import android.view.View;
import androidx.appcompat.app.c;

public final /* synthetic */ class a1 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentControlTMInsightsHistoryActivity f76038a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f76039b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c f76040c;

    public /* synthetic */ a1(ParentControlTMInsightsHistoryActivity parentControlTMInsightsHistoryActivity, String str, c cVar) {
        this.f76038a = parentControlTMInsightsHistoryActivity;
        this.f76039b = str;
        this.f76040c = cVar;
    }

    public final void onClick(View view) {
        this.f76038a.q3(this.f76039b, this.f76040c, view);
    }
}
