package com.tplink.tpm5.component.more.voip.scaffold.repository;

import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceMailSettingBean;
import ol.o;

public final /* synthetic */ class d1 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k1 f68794a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VoiceMailSettingBean f68795b;

    public /* synthetic */ d1(k1 k1Var, VoiceMailSettingBean voiceMailSettingBean) {
        this.f68794a = k1Var;
        this.f68795b = voiceMailSettingBean;
    }

    public final Object apply(Object obj) {
        return this.f68794a.X(this.f68795b, (Boolean) obj);
    }
}
