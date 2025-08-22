package com.tplink.tpm5.component.more.internetbackup.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class t implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HotspotModifyFragment f63324a;

    public /* synthetic */ t(HotspotModifyFragment hotspotModifyFragment) {
        this.f63324a = hotspotModifyFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f63324a.D3(textView, i10, keyEvent);
    }
}
