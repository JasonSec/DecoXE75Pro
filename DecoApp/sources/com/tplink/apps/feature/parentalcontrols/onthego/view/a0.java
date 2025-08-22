package com.tplink.apps.feature.parentalcontrols.onthego.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class a0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoProfileFragment f37630a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f37631b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f37632c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f37633d;

    public /* synthetic */ a0(OnTheGoProfileFragment onTheGoProfileFragment, String str, String str2, TPModalBottomSheet tPModalBottomSheet) {
        this.f37630a = onTheGoProfileFragment;
        this.f37631b = str;
        this.f37632c = str2;
        this.f37633d = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f37630a.q2(this.f37631b, this.f37632c, this.f37633d, view);
    }
}
