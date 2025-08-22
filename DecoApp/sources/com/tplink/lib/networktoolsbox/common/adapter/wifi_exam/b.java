package com.tplink.lib.networktoolsbox.common.adapter.wifi_exam;

import android.view.View;
import com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult;
import kotlin.jvm.internal.Ref;

public final /* synthetic */ class b implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExamHistoryListAdapter f53913a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f53914b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f53915c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ExamineResult f53916d;

    public /* synthetic */ b(ExamHistoryListAdapter examHistoryListAdapter, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, ExamineResult examineResult) {
        this.f53913a = examHistoryListAdapter;
        this.f53914b = floatRef;
        this.f53915c = floatRef2;
        this.f53916d = examineResult;
    }

    public final boolean onLongClick(View view) {
        return ExamHistoryListAdapter.k(this.f53913a, this.f53914b, this.f53915c, this.f53916d, view);
    }
}
