package com.tplink.lib.networktoolsbox.ui.ipLookUp;

import android.view.View;
import com.tplink.lib.networktoolsbox.ui.ipLookUp.model.PublicIpLookupResult;
import kotlin.jvm.internal.Ref;

public final /* synthetic */ class b implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PublicIpLookupListAdapter f54347a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f54348b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f54349c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ PublicIpLookupResult f54350d;

    public /* synthetic */ b(PublicIpLookupListAdapter publicIpLookupListAdapter, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, PublicIpLookupResult publicIpLookupResult) {
        this.f54347a = publicIpLookupListAdapter;
        this.f54348b = floatRef;
        this.f54349c = floatRef2;
        this.f54350d = publicIpLookupResult;
    }

    public final boolean onLongClick(View view) {
        return PublicIpLookupListAdapter.i(this.f54347a, this.f54348b, this.f54349c, this.f54350d, view);
    }
}
