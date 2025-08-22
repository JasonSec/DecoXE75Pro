package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import com.google.android.datatransport.runtime.scheduling.persistence.n0;
import java.util.Map;

public final /* synthetic */ class w implements n0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Map f21431a;

    public /* synthetic */ w(Map map) {
        this.f21431a = map;
    }

    public final Object apply(Object obj) {
        return n0.C3(this.f21431a, (Cursor) obj);
    }
}
