package com.tplink.tpm5.component.more.location.view;

import android.view.View;
import android.widget.AdapterView;

public final /* synthetic */ class i implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SavedLocationsFragment f63743a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f63744b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f63745c;

    public /* synthetic */ i(SavedLocationsFragment savedLocationsFragment, long j10, String str) {
        this.f63743a = savedLocationsFragment;
        this.f63744b = j10;
        this.f63745c = str;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f63743a.G3(this.f63744b, this.f63745c, adapterView, view, i10, j10);
    }
}
