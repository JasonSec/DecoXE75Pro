package com.tplink.lib.networktoolsbox.ui.macLookup;

import android.view.View;
import com.tplink.cloud.bean.tool.MacVendorBean;
import kotlin.jvm.internal.Ref;

public final /* synthetic */ class b implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MacLookupHistoryListAdapter f54375a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f54376b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f54377c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ MacVendorBean f54378d;

    public /* synthetic */ b(MacLookupHistoryListAdapter macLookupHistoryListAdapter, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, MacVendorBean macVendorBean) {
        this.f54375a = macLookupHistoryListAdapter;
        this.f54376b = floatRef;
        this.f54377c = floatRef2;
        this.f54378d = macVendorBean;
    }

    public final boolean onLongClick(View view) {
        return MacLookupHistoryListAdapter.i(this.f54375a, this.f54376b, this.f54377c, this.f54378d, view);
    }
}
