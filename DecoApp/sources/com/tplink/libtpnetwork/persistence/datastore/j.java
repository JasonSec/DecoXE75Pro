package com.tplink.libtpnetwork.persistence.datastore;

import android.content.Context;
import androidx.datastore.preferences.core.a;
import com.tplink.libtpnetwork.persistence.datastore.m;
import gm.q;
import kotlin.coroutines.c;

public final /* synthetic */ class j implements q {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f56923a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ m.a f56924b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f56925c;

    public /* synthetic */ j(m mVar, m.a aVar, Context context) {
        this.f56923a = mVar;
        this.f56924b = aVar;
        this.f56925c = context;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return this.f56923a.D(this.f56924b, this.f56925c, (o) obj, (a) obj2, (c) obj3);
    }
}
