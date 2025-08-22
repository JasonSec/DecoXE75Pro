package com.tplink.lib.networktoolsbox.ui.terminal.view;

import com.google.android.material.appbar.AppBarLayout;

public final /* synthetic */ class m implements AppBarLayout.OnOffsetChangedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TerminalSearchActivity f54820a;

    public /* synthetic */ m(TerminalSearchActivity terminalSearchActivity) {
        this.f54820a = terminalSearchActivity;
    }

    public final void onOffsetChanged(AppBarLayout appBarLayout, int i10) {
        TerminalSearchActivity.Q3(this.f54820a, appBarLayout, i10);
    }
}
