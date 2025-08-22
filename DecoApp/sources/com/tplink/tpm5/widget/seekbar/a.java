package com.tplink.tpm5.widget.seekbar;

import android.view.View;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPRatingBar f79938a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f79939b;

    public /* synthetic */ a(TPRatingBar tPRatingBar, int i10) {
        this.f79938a = tPRatingBar;
        this.f79939b = i10;
    }

    public final void onClick(View view) {
        this.f79938a.b(this.f79939b, view);
    }
}
