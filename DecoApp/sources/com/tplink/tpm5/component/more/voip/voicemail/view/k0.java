package com.tplink.tpm5.component.more.voip.voicemail.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class k0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VoiceRemoteAccessFragment f69213a;

    public /* synthetic */ k0(VoiceRemoteAccessFragment voiceRemoteAccessFragment) {
        this.f69213a = voiceRemoteAccessFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f69213a.K3(textView, i10, keyEvent);
    }
}
