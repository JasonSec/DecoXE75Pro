package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;

public final /* synthetic */ class r implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f23762a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f23763b;

    public /* synthetic */ r(s sVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f23762a = sVar;
        this.f23763b = materialCalendarGridView;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f23762a.f(this.f23763b, adapterView, view, i10, j10);
    }
}
