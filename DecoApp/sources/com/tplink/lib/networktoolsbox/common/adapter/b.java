package com.tplink.lib.networktoolsbox.common.adapter;

import android.view.View;
import com.tplink.lib.networktoolsbox.common.adapter.GuidePlacesListAdapter;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f53834a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GuidePlacesListAdapter f53835b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ GuidePlacesListAdapter.a f53836c;

    public /* synthetic */ b(int i10, GuidePlacesListAdapter guidePlacesListAdapter, GuidePlacesListAdapter.a aVar) {
        this.f53834a = i10;
        this.f53835b = guidePlacesListAdapter;
        this.f53836c = aVar;
    }

    public final void onClick(View view) {
        GuidePlacesListAdapter.h(this.f53834a, this.f53835b, this.f53836c, view);
    }
}
