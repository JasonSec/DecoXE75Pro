package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import com.google.android.datatransport.runtime.scheduling.persistence.n0;

public final /* synthetic */ class d0 implements n0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f21349a;

    public /* synthetic */ d0(long j10) {
        this.f21349a = j10;
    }

    public final Object apply(Object obj) {
        return ((Cursor) obj).moveToNext();
    }
}
