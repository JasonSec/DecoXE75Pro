package com.tplink.tpm5.component.more.mounting.adapter;

import android.content.Context;
import com.tplink.tpm5.R;
import gm.a;

public final /* synthetic */ class c implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f63972a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f63973b;

    public /* synthetic */ c(Context context, int i10) {
        this.f63972a = context;
        this.f63973b = i10;
    }

    public final Object invoke() {
        return this.f63972a.getString(R.string.mounting_step, new Object[]{Integer.valueOf(this.f63973b + 1)});
    }
}
