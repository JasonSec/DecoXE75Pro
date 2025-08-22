package com.tplink.libtpnetwork.persistence.datastore;

import android.content.Context;
import androidx.datastore.preferences.core.a;
import ol.o;

public final /* synthetic */ class k implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f56926a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f56927b;

    public /* synthetic */ k(m mVar, Context context) {
        this.f56926a = mVar;
        this.f56927b = context;
    }

    public final Object apply(Object obj) {
        return this.f56926a.E(this.f56927b, (a) obj);
    }
}
