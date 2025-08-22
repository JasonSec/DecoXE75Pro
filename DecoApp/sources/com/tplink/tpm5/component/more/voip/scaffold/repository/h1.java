package com.tplink.tpm5.component.more.voip.scaffold.repository;

import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.VoiceMailRemoveParams;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoiceMailRemoveResult;
import ol.o;

public final /* synthetic */ class h1 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k1 f68817a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f68818b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ VoiceMailRemoveParams f68819c;

    public /* synthetic */ h1(k1 k1Var, String str, VoiceMailRemoveParams voiceMailRemoveParams) {
        this.f68817a = k1Var;
        this.f68818b = str;
        this.f68819c = voiceMailRemoveParams;
    }

    public final Object apply(Object obj) {
        return this.f68817a.W(this.f68818b, this.f68819c, (VoiceMailRemoveResult) obj);
    }
}
