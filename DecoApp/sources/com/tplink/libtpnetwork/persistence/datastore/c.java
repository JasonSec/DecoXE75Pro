package com.tplink.libtpnetwork.persistence.datastore;

import android.content.Context;
import ol.o;

public final /* synthetic */ class c implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppDataStoreDAO f56913a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f56914b;

    public /* synthetic */ c(AppDataStoreDAO appDataStoreDAO, Context context) {
        this.f56913a = appDataStoreDAO;
        this.f56914b = context;
    }

    public final Object apply(Object obj) {
        return this.f56913a.D0(this.f56914b, (String) obj);
    }
}
