package com.tplink.lib.networktoolsbox.ui.terminal.view;

import android.view.View;
import com.tplink.lib.networktoolsbox.common.model.terminal.TerminalItem;

public final /* synthetic */ class g implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TerminalItem f54813a;

    public /* synthetic */ g(TerminalItem terminalItem) {
        this.f54813a = terminalItem;
    }

    public final void onClick(View view) {
        TerminalSearchActivity.h4(this.f54813a, view);
    }
}
