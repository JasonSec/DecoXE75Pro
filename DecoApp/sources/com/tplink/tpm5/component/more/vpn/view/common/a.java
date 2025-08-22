package com.tplink.tpm5.component.more.vpn.view.common;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class a implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IPSecPreSharedKeyFragment f69828a;

    public /* synthetic */ a(IPSecPreSharedKeyFragment iPSecPreSharedKeyFragment) {
        this.f69828a = iPSecPreSharedKeyFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return IPSecPreSharedKeyFragment.A3(this.f69828a, textView, i10, keyEvent);
    }
}
