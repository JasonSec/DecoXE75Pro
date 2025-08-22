package com.tplink.lib.networktoolsbox.common.base;

import android.view.View;
import androidx.appcompat.app.c;
import com.tplink.lib.networktoolsbox.common.base.q;
import gm.a;

public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f54002a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f54003b;

    public /* synthetic */ o(c cVar, a aVar) {
        this.f54002a = cVar;
        this.f54003b = aVar;
    }

    public final void onClick(View view) {
        q.a.f(this.f54002a, this.f54003b, view);
    }
}
