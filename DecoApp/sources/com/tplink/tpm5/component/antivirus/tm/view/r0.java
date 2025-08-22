package com.tplink.tpm5.component.antivirus.tm.view;

import android.text.Editable;
import com.tplink.tpm5.component.antivirus.tm.view.SecurityWhitelistEditFragment;

public final /* synthetic */ class r0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SecurityWhitelistEditFragment.a f60022a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Editable f60023b;

    public /* synthetic */ r0(SecurityWhitelistEditFragment.a aVar, Editable editable) {
        this.f60022a = aVar;
        this.f60023b = editable;
    }

    public final void run() {
        this.f60022a.b(this.f60023b);
    }
}
