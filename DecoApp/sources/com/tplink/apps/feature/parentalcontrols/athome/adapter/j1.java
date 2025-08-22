package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.view.View;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.ParentControlFamilyProfileAdapter;
import com.tplink.apps.feature.parentalcontrols.athome.bean.d;

public final /* synthetic */ class j1 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentControlFamilyProfileAdapter f35877a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f35878b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ParentControlFamilyProfileAdapter.c f35879c;

    public /* synthetic */ j1(ParentControlFamilyProfileAdapter parentControlFamilyProfileAdapter, d dVar, ParentControlFamilyProfileAdapter.c cVar) {
        this.f35877a = parentControlFamilyProfileAdapter;
        this.f35878b = dVar;
        this.f35879c = cVar;
    }

    public final void onClick(View view) {
        this.f35877a.l(this.f35878b, this.f35879c, view);
    }
}
