package com.tplink.tpm5.component.network.message.viewmodel;

import android.content.Context;
import com.tplink.nbu.bean.kidshield.KidShieldResult;
import com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType;
import ol.g;

public final /* synthetic */ class i implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f74234a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f74235b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ EnumTMPMessageType f74236c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Context f74237d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Integer f74238e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f74239f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f74240g;

    public /* synthetic */ i(k kVar, boolean z10, EnumTMPMessageType enumTMPMessageType, Context context, Integer num, String str, String str2) {
        this.f74234a = kVar;
        this.f74235b = z10;
        this.f74236c = enumTMPMessageType;
        this.f74237d = context;
        this.f74238e = num;
        this.f74239f = str;
        this.f74240g = str2;
    }

    public final void accept(Object obj) {
        this.f74234a.l0(this.f74235b, this.f74236c, this.f74237d, this.f74238e, this.f74239f, this.f74240g, (KidShieldResult) obj);
    }
}
