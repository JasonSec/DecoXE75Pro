package com.tplink.tpm5.component.more.voip.voicemail.viewmodel;

import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoiceFileBean;
import ol.g;

public final /* synthetic */ class e implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SingleLiveEvent f69238a;

    public /* synthetic */ e(SingleLiveEvent singleLiveEvent) {
        this.f69238a = singleLiveEvent;
    }

    public final void accept(Object obj) {
        this.f69238a.n((VoiceFileBean) obj);
    }
}
