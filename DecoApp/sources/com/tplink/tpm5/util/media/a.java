package com.tplink.tpm5.util.media;

import android.media.MediaPlayer;
import java.io.IOException;

public class a {

    /* renamed from: b  reason: collision with root package name */
    private static volatile a f79508b;

    /* renamed from: a  reason: collision with root package name */
    MediaPlayer f79509a = null;

    public static a c() {
        if (f79508b == null) {
            synchronized (a.class) {
                if (f79508b == null) {
                    f79508b = new a();
                }
            }
        }
        return f79508b;
    }

    public int a() {
        if (this.f79509a == null) {
            this.f79509a = new MediaPlayer();
        }
        return this.f79509a.getCurrentPosition();
    }

    public int b() {
        if (this.f79509a == null) {
            this.f79509a = new MediaPlayer();
        }
        return this.f79509a.getDuration();
    }

    public int d() {
        if (this.f79509a == null) {
            this.f79509a = new MediaPlayer();
        }
        return (this.f79509a.getDuration() - this.f79509a.getCurrentPosition()) / 1000;
    }

    public void e(String str) {
        if (this.f79509a == null) {
            this.f79509a = new MediaPlayer();
        }
        try {
            this.f79509a.reset();
            this.f79509a.setDataSource(str);
            this.f79509a.prepare();
            this.f79509a.start();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    public boolean f() {
        MediaPlayer mediaPlayer = this.f79509a;
        if (mediaPlayer == null) {
            return false;
        }
        return mediaPlayer.isPlaying();
    }

    public void g() {
        MediaPlayer mediaPlayer = this.f79509a;
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            this.f79509a.pause();
        }
    }

    public void h(String str, String str2) {
        if (this.f79509a == null) {
            this.f79509a = new MediaPlayer();
        }
        try {
            if (!str.equals(str2)) {
                this.f79509a.reset();
                this.f79509a.setDataSource(str);
                this.f79509a.prepare();
            }
            this.f79509a.start();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    public void i() {
        MediaPlayer mediaPlayer = this.f79509a;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.f79509a = null;
        }
    }

    public void j(int i10) {
        if (this.f79509a == null) {
            this.f79509a = new MediaPlayer();
        }
        this.f79509a.seekTo(i10);
    }

    public void k(MediaPlayer.OnCompletionListener onCompletionListener) {
        if (this.f79509a == null) {
            this.f79509a = new MediaPlayer();
        }
        this.f79509a.setOnCompletionListener(onCompletionListener);
    }

    public void l() {
        if (this.f79509a == null) {
            this.f79509a = new MediaPlayer();
        }
        if (this.f79509a.isPlaying()) {
            this.f79509a.stop();
        }
    }
}
