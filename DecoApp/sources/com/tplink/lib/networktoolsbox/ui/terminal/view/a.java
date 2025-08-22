package com.tplink.lib.networktoolsbox.ui.terminal.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f54803a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TerminalSearchActivity f54804b;

    public /* synthetic */ a(TPModalBottomSheet tPModalBottomSheet, TerminalSearchActivity terminalSearchActivity) {
        this.f54803a = tPModalBottomSheet;
        this.f54804b = terminalSearchActivity;
    }

    public final void onClick(View view) {
        TerminalSearchActivity.e4(this.f54803a, this.f54804b, view);
    }
}
