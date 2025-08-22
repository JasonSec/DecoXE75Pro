package com.tplink.lib.networktoolsbox.common.adapter.wifi_interfer;

import android.view.View;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestResult;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InterferHistoryListAdapter f53923a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ApTestResult f53924b;

    public /* synthetic */ a(InterferHistoryListAdapter interferHistoryListAdapter, ApTestResult apTestResult) {
        this.f53923a = interferHistoryListAdapter;
        this.f53924b = apTestResult;
    }

    public final void onClick(View view) {
        InterferHistoryListAdapter.k(this.f53923a, this.f53924b, view);
    }
}
