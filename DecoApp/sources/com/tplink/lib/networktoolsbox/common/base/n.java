package com.tplink.lib.networktoolsbox.common.base;

import android.view.View;
import androidx.appcompat.app.c;
import com.tplink.lib.networktoolsbox.common.base.q;
import gm.a;

public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f54000a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f54001b;

    public /* synthetic */ n(c cVar, a aVar) {
        this.f54000a = cVar;
        this.f54001b = aVar;
    }

    public final void onClick(View view) {
        q.a.e(this.f54000a, this.f54001b, view);
    }
}
