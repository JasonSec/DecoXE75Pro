package com.tplink.tpm5.component.account.biometric.viewmodel;

import com.tplink.tpm5.component.account.biometric.bean.BiometricInfoBean;
import javax.crypto.Cipher;
import ol.g;

public final /* synthetic */ class d implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f58315a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Cipher f58316b;

    public /* synthetic */ d(g gVar, Cipher cipher) {
        this.f58315a = gVar;
        this.f58316b = cipher;
    }

    public final void accept(Object obj) {
        this.f58315a.C(this.f58316b, (BiometricInfoBean) obj);
    }
}
