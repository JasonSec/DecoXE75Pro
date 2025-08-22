package com.tplink.lib.networktoolsbox.ui.pingTest;

import android.view.View;
import com.tplink.lib.networktoolsbox.ui.pingTest.model.PingTestHistoryItem;
import kotlin.jvm.internal.Ref;

public final /* synthetic */ class c implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PingTestHistoryListAdapter f54485a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f54486b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f54487c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ PingTestHistoryItem f54488d;

    public /* synthetic */ c(PingTestHistoryListAdapter pingTestHistoryListAdapter, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, PingTestHistoryItem pingTestHistoryItem) {
        this.f54485a = pingTestHistoryListAdapter;
        this.f54486b = floatRef;
        this.f54487c = floatRef2;
        this.f54488d = pingTestHistoryItem;
    }

    public final boolean onLongClick(View view) {
        return PingTestHistoryListAdapter.j(this.f54485a, this.f54486b, this.f54487c, this.f54488d, view);
    }
}
