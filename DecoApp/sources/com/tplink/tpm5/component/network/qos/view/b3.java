package com.tplink.tpm5.component.network.qos.view;

import android.view.View;
import com.tplink.tpm5.util.spannable.d;
import java.text.DecimalFormat;

public final /* synthetic */ class b3 implements d.s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ QosBandwidthFragment f74469a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DecimalFormat f74470b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f74471c;

    public /* synthetic */ b3(QosBandwidthFragment qosBandwidthFragment, DecimalFormat decimalFormat, long j10) {
        this.f74469a = qosBandwidthFragment;
        this.f74470b = decimalFormat;
        this.f74471c = j10;
    }

    public final void onClick(View view) {
        this.f74469a.s4(this.f74470b, this.f74471c, view);
    }
}
