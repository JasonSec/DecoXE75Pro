package androidx.media;

import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.Arrays;

class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a  reason: collision with root package name */
    int f12202a;

    /* renamed from: b  reason: collision with root package name */
    int f12203b;

    /* renamed from: c  reason: collision with root package name */
    int f12204c;

    /* renamed from: d  reason: collision with root package name */
    int f12205d;

    AudioAttributesImplBase() {
        this.f12202a = 0;
        this.f12203b = 0;
        this.f12204c = 0;
        this.f12205d = -1;
    }

    AudioAttributesImplBase(int i10, int i11, int i12, int i13) {
        this.f12203b = i10;
        this.f12204c = i11;
        this.f12202a = i12;
        this.f12205d = i13;
    }

    public static AudioAttributesImpl f(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return new AudioAttributesImplBase(bundle.getInt("androidx.media.audio_attrs.CONTENT_TYPE", 0), bundle.getInt("androidx.media.audio_attrs.FLAGS", 0), bundle.getInt("androidx.media.audio_attrs.USAGE", 0), bundle.getInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", -1));
    }

    public int a() {
        return this.f12205d;
    }

    public int b() {
        return this.f12202a;
    }

    public int c() {
        return AudioAttributesCompat.h(true, this.f12204c, this.f12202a);
    }

    public int d() {
        int i10 = this.f12205d;
        return i10 != -1 ? i10 : AudioAttributesCompat.h(false, this.f12204c, this.f12202a);
    }

    public Object e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f12203b == audioAttributesImplBase.getContentType() && this.f12204c == audioAttributesImplBase.getFlags() && this.f12202a == audioAttributesImplBase.b() && this.f12205d == audioAttributesImplBase.f12205d;
    }

    public int getContentType() {
        return this.f12203b;
    }

    public int getFlags() {
        int i10 = this.f12204c;
        int d10 = d();
        if (d10 == 6) {
            i10 |= 4;
        } else if (d10 == 7) {
            i10 |= 1;
        }
        return i10 & 273;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f12203b), Integer.valueOf(this.f12204c), Integer.valueOf(this.f12202a), Integer.valueOf(this.f12205d)});
    }

    @NonNull
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("androidx.media.audio_attrs.USAGE", this.f12202a);
        bundle.putInt("androidx.media.audio_attrs.CONTENT_TYPE", this.f12203b);
        bundle.putInt("androidx.media.audio_attrs.FLAGS", this.f12204c);
        int i10 = this.f12205d;
        if (i10 != -1) {
            bundle.putInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", i10);
        }
        return bundle;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
        if (this.f12205d != -1) {
            sb2.append(" stream=");
            sb2.append(this.f12205d);
            sb2.append(" derived");
        }
        sb2.append(" usage=");
        sb2.append(AudioAttributesCompat.l(this.f12202a));
        sb2.append(" content=");
        sb2.append(this.f12203b);
        sb2.append(" flags=0x");
        sb2.append(Integer.toHexString(this.f12204c).toUpperCase());
        return sb2.toString();
    }
}
