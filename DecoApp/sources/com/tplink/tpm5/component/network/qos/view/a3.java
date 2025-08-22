package com.tplink.tpm5.component.network.qos.view;

import android.view.View;
import com.tplink.tpm5.util.spannable.d;
import java.text.DecimalFormat;

public final /* synthetic */ class a3 implements d.s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ QosBandwidthFragment f74460a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DecimalFormat f74461b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f74462c;

    public /* synthetic */ a3(QosBandwidthFragment qosBandwidthFragment, DecimalFormat decimalFormat, long j10) {
        this.f74460a = qosBandwidthFragment;
        this.f74461b = decimalFormat;
        this.f74462c = j10;
    }

    public final void onClick(View view) {
        this.f74460a.r4(this.f74461b, this.f74462c, view);
    }
}
