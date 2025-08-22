package com.tplink.tpm5.component.more.avs.adapter;

import android.view.View;
import com.tplink.tpm5.component.more.avs.adapter.AvsDeviceListAdapter;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AvsDeviceListAdapter f61216a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AvsDeviceListAdapter.b f61217b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f61218c;

    public /* synthetic */ a(AvsDeviceListAdapter avsDeviceListAdapter, AvsDeviceListAdapter.b bVar, String str) {
        this.f61216a = avsDeviceListAdapter;
        this.f61217b = bVar;
        this.f61218c = str;
    }

    public final void onClick(View view) {
        this.f61216a.m(this.f61217b, this.f61218c, view);
    }
}
