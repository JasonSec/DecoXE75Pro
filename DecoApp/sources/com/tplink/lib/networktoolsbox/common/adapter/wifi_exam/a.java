package com.tplink.lib.networktoolsbox.common.adapter.wifi_exam;

import android.view.View;
import com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExamHistoryListAdapter f53911a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ExamineResult f53912b;

    public /* synthetic */ a(ExamHistoryListAdapter examHistoryListAdapter, ExamineResult examineResult) {
        this.f53911a = examHistoryListAdapter;
        this.f53912b = examineResult;
    }

    public final void onClick(View view) {
        ExamHistoryListAdapter.j(this.f53911a, this.f53912b, view);
    }
}
