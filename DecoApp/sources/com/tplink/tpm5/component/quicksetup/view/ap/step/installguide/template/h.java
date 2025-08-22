package com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template;

import android.view.View;
import org.libpag.PAGView;

public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f76902a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MeshGuideTipViewModel f76903b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PAGView f76904c;

    public /* synthetic */ h(i iVar, MeshGuideTipViewModel meshGuideTipViewModel, PAGView pAGView) {
        this.f76902a = iVar;
        this.f76903b = meshGuideTipViewModel;
        this.f76904c = pAGView;
    }

    public final void onClick(View view) {
        this.f76902a.n(this.f76903b, this.f76904c, view);
    }
}
