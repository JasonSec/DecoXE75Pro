package com.tplink.lib.networktoolsbox.common.adapter.wifi_interfer;

import android.view.View;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestResult;
import kotlin.jvm.internal.Ref;

public final /* synthetic */ class b implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InterferHistoryListAdapter f53925a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f53926b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f53927c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ApTestResult f53928d;

    public /* synthetic */ b(InterferHistoryListAdapter interferHistoryListAdapter, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, ApTestResult apTestResult) {
        this.f53925a = interferHistoryListAdapter;
        this.f53926b = floatRef;
        this.f53927c = floatRef2;
        this.f53928d = apTestResult;
    }

    public final boolean onLongClick(View view) {
        return InterferHistoryListAdapter.l(this.f53925a, this.f53926b, this.f53927c, this.f53928d, view);
    }
}
