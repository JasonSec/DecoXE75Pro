package com.tplink.tpm5.component.more.voip.voicemail.view;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class p0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VoiceSettingInputFragment f69222a;

    public /* synthetic */ p0(VoiceSettingInputFragment voiceSettingInputFragment) {
        this.f69222a = voiceSettingInputFragment;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f69222a.C3(textView, i10, keyEvent);
    }
}
