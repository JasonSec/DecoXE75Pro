package com.tplink.tpm5.component.network.qos.view;

import android.view.ViewTreeObserver;
import android.widget.TextView;

public final /* synthetic */ class t1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ QosAviraActivity f74590a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TextView f74591b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f74592c;

    public /* synthetic */ t1(QosAviraActivity qosAviraActivity, TextView textView, int i10) {
        this.f74590a = qosAviraActivity;
        this.f74591b = textView;
        this.f74592c = i10;
    }

    public final void onGlobalLayout() {
        this.f74590a.u3(this.f74591b, this.f74592c);
    }
}
