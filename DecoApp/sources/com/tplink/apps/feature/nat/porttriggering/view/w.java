package com.tplink.apps.feature.nat.porttriggering.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class w implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PortTriggeringEditActivity f32978a;

    public /* synthetic */ w(PortTriggeringEditActivity portTriggeringEditActivity) {
        this.f32978a = portTriggeringEditActivity;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return PortTriggeringEditActivity.d3(this.f32978a, textView, i10, keyEvent);
    }
}
