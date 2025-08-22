package com.tplink.apps.feature.parentalcontrols.scaffold.view;

import android.view.View;
import android.widget.AdapterView;
import java.util.List;

public final /* synthetic */ class d implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentalControlAviraScaffoldFragment f38220a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f38221b;

    public /* synthetic */ d(ParentalControlAviraScaffoldFragment parentalControlAviraScaffoldFragment, List list) {
        this.f38220a = parentalControlAviraScaffoldFragment;
        this.f38221b = list;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f38220a.X1(this.f38221b, adapterView, view, i10, j10);
    }
}
