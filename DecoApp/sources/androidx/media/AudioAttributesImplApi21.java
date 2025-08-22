package androidx.media;

import android.annotation.TargetApi;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@TargetApi(21)
class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: c  reason: collision with root package name */
    private static final String f12198c = "AudioAttributesCompat21";

    /* renamed from: d  reason: collision with root package name */
    static Method f12199d;

    /* renamed from: a  reason: collision with root package name */
    AudioAttributes f12200a;

    /* renamed from: b  reason: collision with root package name */
    int f12201b;

    AudioAttributesImplApi21() {
        this.f12201b = -1;
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes) {
        this(audioAttributes, -1);
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes, int i10) {
        this.f12200a = audioAttributes;
        this.f12201b = i10;
    }

    public static AudioAttributesImpl f(Bundle bundle) {
        AudioAttributes audioAttributes;
        if (bundle == null || (audioAttributes = (AudioAttributes) bundle.getParcelable("androidx.media.audio_attrs.FRAMEWORKS")) == null) {
            return null;
        }
        return new AudioAttributesImplApi21(audioAttributes, bundle.getInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", -1));
    }

    static Method g() {
        Class<AudioAttributes> cls = AudioAttributes.class;
        try {
            if (f12199d == null) {
                f12199d = cls.getMethod("toLegacyStreamType", new Class[]{cls});
            }
            return f12199d;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public int a() {
        return this.f12201b;
    }

    public int b() {
        return this.f12200a.getUsage();
    }

    public int c() {
        return Build.VERSION.SDK_INT >= 26 ? this.f12200a.getVolumeControlStream() : AudioAttributesCompat.h(true, getFlags(), b());
    }

    public int d() {
        int i10 = this.f12201b;
        if (i10 != -1) {
            return i10;
        }
        Method g10 = g();
        if (g10 == null) {
            Log.w(f12198c, "No AudioAttributes#toLegacyStreamType() on API: " + Build.VERSION.SDK_INT);
            return -1;
        }
        try {
            return ((Integer) g10.invoke((Object) null, new Object[]{this.f12200a})).intValue();
        } catch (IllegalAccessException | InvocationTargetException e10) {
            Log.w(f12198c, "getLegacyStreamType() failed on API: " + Build.VERSION.SDK_INT, e10);
            return -1;
        }
    }

    public Object e() {
        return this.f12200a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplApi21)) {
            return false;
        }
        return this.f12200a.equals(((AudioAttributesImplApi21) obj).f12200a);
    }

    public int getContentType() {
        return this.f12200a.getContentType();
    }

    public int getFlags() {
        return this.f12200a.getFlags();
    }

    public int hashCode() {
        return this.f12200a.hashCode();
    }

    @NonNull
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("androidx.media.audio_attrs.FRAMEWORKS", this.f12200a);
        int i10 = this.f12201b;
        if (i10 != -1) {
            bundle.putInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", i10);
        }
        return bundle;
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f12200a;
    }
}
