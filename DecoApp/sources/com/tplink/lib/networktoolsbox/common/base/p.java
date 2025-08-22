package com.tplink.lib.networktoolsbox.common.base;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.c;
import com.tplink.lib.networktoolsbox.common.base.q;
import gm.a;

public final /* synthetic */ class p implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f54004a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f54005b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a f54006c;

    public /* synthetic */ p(c cVar, Context context, a aVar) {
        this.f54004a = cVar;
        this.f54005b = context;
        this.f54006c = aVar;
    }

    public final void onClick(View view) {
        q.a.g(this.f54004a, this.f54005b, this.f54006c, view);
    }
}
