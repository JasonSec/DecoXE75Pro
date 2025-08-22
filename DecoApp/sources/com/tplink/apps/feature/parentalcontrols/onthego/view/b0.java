package com.tplink.apps.feature.parentalcontrols.onthego.view;

import android.view.View;
import i8.u;

public final /* synthetic */ class b0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoProfileFragment f37721a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ u f37722b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f37723c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f37724d;

    public /* synthetic */ b0(OnTheGoProfileFragment onTheGoProfileFragment, u uVar, String str, String str2) {
        this.f37721a = onTheGoProfileFragment;
        this.f37722b = uVar;
        this.f37723c = str;
        this.f37724d = str2;
    }

    public final void onClick(View view) {
        this.f37721a.r2(this.f37722b, this.f37723c, this.f37724d, view);
    }
}
