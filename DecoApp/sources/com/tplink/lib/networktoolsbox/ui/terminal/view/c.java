package com.tplink.lib.networktoolsbox.ui.terminal.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.lib.networktoolsbox.common.model.terminal.TerminalItem;

public final /* synthetic */ class c implements TPModalBottomSheet.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TerminalSearchActivity f54806a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TerminalItem f54807b;

    public /* synthetic */ c(TerminalSearchActivity terminalSearchActivity, TerminalItem terminalItem) {
        this.f54806a = terminalSearchActivity;
        this.f54807b = terminalItem;
    }

    public final void a(TPModalBottomSheet tPModalBottomSheet, View view) {
        TerminalSearchActivity.g4(this.f54806a, this.f54807b, tPModalBottomSheet, view);
    }
}
