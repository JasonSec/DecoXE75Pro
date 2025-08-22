package com.google.android.material.search;

import android.view.View;
import com.google.android.material.appbar.AppBarLayout;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f24542a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SearchBar f24543b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f24544c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f24545d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f24546e;

    public /* synthetic */ c(i iVar, SearchBar searchBar, View view, AppBarLayout appBarLayout, boolean z10) {
        this.f24542a = iVar;
        this.f24543b = searchBar;
        this.f24544c = view;
        this.f24545d = appBarLayout;
        this.f24546e = z10;
    }

    public final void run() {
        this.f24542a.C(this.f24543b, this.f24544c, this.f24545d, this.f24546e);
    }
}
