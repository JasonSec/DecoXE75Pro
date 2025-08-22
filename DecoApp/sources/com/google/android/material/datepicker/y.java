package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;

public final /* synthetic */ class y implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f23776a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPMaterialCalendarGridView f23777b;

    public /* synthetic */ y(z zVar, TPMaterialCalendarGridView tPMaterialCalendarGridView) {
        this.f23776a = zVar;
        this.f23777b = tPMaterialCalendarGridView;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f23776a.f(this.f23777b, adapterView, view, i10, j10);
    }
}
