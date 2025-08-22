package com.tplink.apps.feature.smart.onboarding.viewmodel.matter;

import android.text.TextUtils;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import td.a;
import va.d;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lva/d;", "kotlin.jvm.PlatformType", "result", "Lkotlin/d1;", "a", "(Lva/d;)V"}, k = 3, mv = {1, 7, 1})
final class IoTMatterBleConnectViewModel$findDeviceInfo$1 extends Lambda implements l<d, d1> {
    final /* synthetic */ IoTMatterBleConnectViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IoTMatterBleConnectViewModel$findDeviceInfo$1(IoTMatterBleConnectViewModel ioTMatterBleConnectViewModel) {
        super(1);
        this.this$0 = ioTMatterBleConnectViewModel;
    }

    public final void a(d dVar) {
        SingleLiveEvent p10;
        Object h10;
        if (dVar.f() > 0) {
            a.l(this.this$0.f42129f, "findDeviceInfo: match connectionId");
            p10 = this.this$0.f42130g;
            h10 = Integer.valueOf(dVar.f());
        } else if (!TextUtils.isEmpty(dVar.h())) {
            a.l(this.this$0.f42129f, "findDeviceInfo: match ip");
            p10 = this.this$0.f42131h;
            h10 = dVar.h();
            f0.m(h10);
        } else {
            a.g(this.this$0.f42129f, "findDeviceInfo: can not find device");
            this.this$0.f42132i.n("can not find device");
            return;
        }
        p10.n(h10);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((d) obj);
        return d1.f92397a;
    }
}
