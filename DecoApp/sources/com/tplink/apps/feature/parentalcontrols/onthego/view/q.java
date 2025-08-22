package com.tplink.apps.feature.parentalcontrols.onthego.view;

import android.view.View;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class q implements TPModalBottomSheet.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoProfileFragment f38060a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f38061b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f38062c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ProfileSummaryBean f38063d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f38064e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f38065f;

    public /* synthetic */ q(OnTheGoProfileFragment onTheGoProfileFragment, String str, String str2, ProfileSummaryBean profileSummaryBean, String str3, String str4) {
        this.f38060a = onTheGoProfileFragment;
        this.f38061b = str;
        this.f38062c = str2;
        this.f38063d = profileSummaryBean;
        this.f38064e = str3;
        this.f38065f = str4;
    }

    public final void a(TPModalBottomSheet tPModalBottomSheet, View view) {
        this.f38060a.u2(this.f38061b, this.f38062c, this.f38063d, this.f38064e, this.f38065f, tPModalBottomSheet, view);
    }
}
