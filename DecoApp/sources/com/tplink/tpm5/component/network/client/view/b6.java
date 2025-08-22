package com.tplink.tpm5.component.network.client.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class b6 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientNameSettingActivity f72686a;

    public /* synthetic */ b6(ClientNameSettingActivity clientNameSettingActivity) {
        this.f72686a = clientNameSettingActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f72686a.t2(textView, i10, keyEvent);
    }
}
