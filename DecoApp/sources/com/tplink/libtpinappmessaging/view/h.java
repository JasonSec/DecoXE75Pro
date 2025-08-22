package com.tplink.libtpinappmessaging.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class h implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RatingDialogFragment f55886a;

    public /* synthetic */ h(RatingDialogFragment ratingDialogFragment) {
        this.f55886a = ratingDialogFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return RatingDialogFragment.K0(this.f55886a, textView, i10, keyEvent);
    }
}
