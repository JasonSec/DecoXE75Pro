package com.tplink.design.menu;

import android.view.View;
import android.widget.AdapterView;
import kotlin.jvm.internal.Ref;

public final /* synthetic */ class b implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPListPopupWindow f46445a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f46446b;

    public /* synthetic */ b(TPListPopupWindow tPListPopupWindow, Ref.ObjectRef objectRef) {
        this.f46445a = tPListPopupWindow;
        this.f46446b = objectRef;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        TPListPopupWindow.g(this.f46445a, this.f46446b, adapterView, view, i10, j10);
    }
}
