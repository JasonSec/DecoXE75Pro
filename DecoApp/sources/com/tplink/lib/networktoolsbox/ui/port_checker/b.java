package com.tplink.lib.networktoolsbox.ui.port_checker;

import android.view.View;
import kotlin.jvm.internal.Ref;

public final /* synthetic */ class b implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PortCheckerHistoryListAdapter f54570a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f54571b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f54572c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f54573d;

    public /* synthetic */ b(PortCheckerHistoryListAdapter portCheckerHistoryListAdapter, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, int i10) {
        this.f54570a = portCheckerHistoryListAdapter;
        this.f54571b = floatRef;
        this.f54572c = floatRef2;
        this.f54573d = i10;
    }

    public final boolean onLongClick(View view) {
        return PortCheckerHistoryListAdapter.j(this.f54570a, this.f54571b, this.f54572c, this.f54573d, view);
    }
}
