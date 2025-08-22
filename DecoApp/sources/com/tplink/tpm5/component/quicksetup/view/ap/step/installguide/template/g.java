package com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template;

import android.view.View;
import org.libpag.PAGView;

public final /* synthetic */ class g implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f76899a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MeshGuideTipViewModel f76900b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PAGView f76901c;

    public /* synthetic */ g(i iVar, MeshGuideTipViewModel meshGuideTipViewModel, PAGView pAGView) {
        this.f76899a = iVar;
        this.f76900b = meshGuideTipViewModel;
        this.f76901c = pAGView;
    }

    public final void onClick(View view) {
        this.f76899a.m(this.f76900b, this.f76901c, view);
    }
}
