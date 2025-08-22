package com.tplink.tpm5.component.more.voip.voicemail.view;

import android.media.MediaPlayer;

public final /* synthetic */ class u implements MediaPlayer.OnCompletionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VoiceMailGreetingFragment f69227a;

    public /* synthetic */ u(VoiceMailGreetingFragment voiceMailGreetingFragment) {
        this.f69227a = voiceMailGreetingFragment;
    }

    public final void onCompletion(MediaPlayer mediaPlayer) {
        this.f69227a.G3(mediaPlayer);
    }
}
