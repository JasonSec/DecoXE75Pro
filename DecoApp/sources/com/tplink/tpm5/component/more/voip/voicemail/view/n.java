package com.tplink.tpm5.component.more.voip.voicemail.view;

import android.media.MediaPlayer;

public final /* synthetic */ class n implements MediaPlayer.OnCompletionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VoiceMailActivity f69218a;

    public /* synthetic */ n(VoiceMailActivity voiceMailActivity) {
        this.f69218a = voiceMailActivity;
    }

    public final void onCompletion(MediaPlayer mediaPlayer) {
        this.f69218a.N2(mediaPlayer);
    }
}
