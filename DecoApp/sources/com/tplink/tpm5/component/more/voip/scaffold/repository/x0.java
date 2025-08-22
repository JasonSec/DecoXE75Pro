package com.tplink.tpm5.component.more.voip.scaffold.repository;

import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoiceDownloadResult;
import ol.o;

public final /* synthetic */ class x0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k1 f68904a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f68905b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f68906c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f68907d;

    public /* synthetic */ x0(k1 k1Var, boolean z10, String str, String str2) {
        this.f68904a = k1Var;
        this.f68905b = z10;
        this.f68906c = str;
        this.f68907d = str2;
    }

    public final Object apply(Object obj) {
        return this.f68904a.N(this.f68905b, this.f68906c, this.f68907d, (VoiceDownloadResult) obj);
    }
}
