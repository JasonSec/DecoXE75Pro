package com.tplink.lib.networktoolsbox.ui.terminal.view;

import android.view.View;
import com.tplink.lib.networktoolsbox.common.model.terminal.TerminalItem;

public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TerminalItem f54814a;

    public /* synthetic */ h(TerminalItem terminalItem) {
        this.f54814a = terminalItem;
    }

    public final void onClick(View view) {
        TerminalSearchActivity.i4(this.f54814a, view);
    }
}
