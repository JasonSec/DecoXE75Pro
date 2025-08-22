package com.tplink.tpm5.component.more.voip.scaffold.repository;

import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoiceDownloadResult;
import ol.o;

public final /* synthetic */ class g1 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k1 f68809a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f68810b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f68811c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f68812d;

    public /* synthetic */ g1(k1 k1Var, boolean z10, String str, String str2) {
        this.f68809a = k1Var;
        this.f68810b = z10;
        this.f68811c = str;
        this.f68812d = str2;
    }

    public final Object apply(Object obj) {
        return this.f68809a.P(this.f68810b, this.f68811c, this.f68812d, (VoiceDownloadResult) obj);
    }
}
