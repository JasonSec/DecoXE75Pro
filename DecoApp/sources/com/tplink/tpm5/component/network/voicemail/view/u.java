package com.tplink.tpm5.component.network.voicemail.view;

import android.media.MediaPlayer;

public final /* synthetic */ class u implements MediaPlayer.OnCompletionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VoicemailCardFragment f75177a;

    public /* synthetic */ u(VoicemailCardFragment voicemailCardFragment) {
        this.f75177a = voicemailCardFragment;
    }

    public final void onCompletion(MediaPlayer mediaPlayer) {
        this.f75177a.z2(mediaPlayer);
    }
}
