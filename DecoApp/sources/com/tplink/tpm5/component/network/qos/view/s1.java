package com.tplink.tpm5.component.network.qos.view;

public final /* synthetic */ class s1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ QosAviraActivity f74583a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f74584b;

    public /* synthetic */ s1(QosAviraActivity qosAviraActivity, boolean z10) {
        this.f74583a = qosAviraActivity;
        this.f74584b = z10;
    }

    public final void run() {
        this.f74583a.c3(this.f74584b);
    }
}
