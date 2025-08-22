package com.tplink.tpm5.component.account.security.view;

import android.content.DialogInterface;
import com.tplink.cloud.bean.mfa.result.TerminalInfo;

public final /* synthetic */ class o1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrustedDevicesActivity f58904a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TerminalInfo f58905b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f58906c;

    public /* synthetic */ o1(TrustedDevicesActivity trustedDevicesActivity, TerminalInfo terminalInfo, int i10) {
        this.f58904a = trustedDevicesActivity;
        this.f58905b = terminalInfo;
        this.f58906c = i10;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f58904a.o2(this.f58905b, this.f58906c, dialogInterface, i10);
    }
}
