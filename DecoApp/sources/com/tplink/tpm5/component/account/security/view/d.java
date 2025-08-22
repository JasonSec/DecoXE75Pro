package com.tplink.tpm5.component.account.security.view;

import android.content.DialogInterface;
import com.tplink.cloud.bean.mfa.result.TerminalInfo;

public final /* synthetic */ class d implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LoginHistoryActivity f58852a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TerminalInfo f58853b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f58854c;

    public /* synthetic */ d(LoginHistoryActivity loginHistoryActivity, TerminalInfo terminalInfo, int i10) {
        this.f58852a = loginHistoryActivity;
        this.f58853b = terminalInfo;
        this.f58854c = i10;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f58852a.q2(this.f58853b, this.f58854c, dialogInterface, i10);
    }
}
