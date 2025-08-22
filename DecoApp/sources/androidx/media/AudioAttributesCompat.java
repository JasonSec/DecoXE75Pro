package androidx.media;

import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.e;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class AudioAttributesCompat implements e {
    private static final SparseIntArray A;
    static boolean B = false;
    private static final int[] C = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16};
    public static final int D = 1;
    static final int E = 2;
    static final int F = 4;
    static final int G = 8;
    public static final int H = 16;
    static final int I = 32;
    static final int J = 64;
    static final int K = 128;
    static final int L = 256;
    static final int M = 512;
    static final int N = 1023;
    static final int O = 273;
    static final int P = -1;
    static final String Q = "androidx.media.audio_attrs.FRAMEWORKS";
    static final String R = "androidx.media.audio_attrs.USAGE";
    static final String S = "androidx.media.audio_attrs.CONTENT_TYPE";
    static final String T = "androidx.media.audio_attrs.FLAGS";
    static final String U = "androidx.media.audio_attrs.LEGACY_STREAM_TYPE";

    /* renamed from: b  reason: collision with root package name */
    private static final String f12164b = "AudioAttributesCompat";

    /* renamed from: c  reason: collision with root package name */
    public static final int f12165c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f12166d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f12167e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f12168f = 3;

    /* renamed from: g  reason: collision with root package name */
    public static final int f12169g = 4;

    /* renamed from: h  reason: collision with root package name */
    public static final int f12170h = 0;

    /* renamed from: i  reason: collision with root package name */
    public static final int f12171i = 1;

    /* renamed from: j  reason: collision with root package name */
    public static final int f12172j = 2;

    /* renamed from: k  reason: collision with root package name */
    public static final int f12173k = 3;

    /* renamed from: l  reason: collision with root package name */
    public static final int f12174l = 4;

    /* renamed from: m  reason: collision with root package name */
    public static final int f12175m = 5;

    /* renamed from: n  reason: collision with root package name */
    public static final int f12176n = 6;

    /* renamed from: o  reason: collision with root package name */
    public static final int f12177o = 7;

    /* renamed from: p  reason: collision with root package name */
    public static final int f12178p = 8;

    /* renamed from: q  reason: collision with root package name */
    public static final int f12179q = 9;

    /* renamed from: r  reason: collision with root package name */
    public static final int f12180r = 10;

    /* renamed from: s  reason: collision with root package name */
    public static final int f12181s = 11;

    /* renamed from: t  reason: collision with root package name */
    public static final int f12182t = 12;

    /* renamed from: u  reason: collision with root package name */
    public static final int f12183u = 13;

    /* renamed from: v  reason: collision with root package name */
    public static final int f12184v = 14;

    /* renamed from: w  reason: collision with root package name */
    private static final int f12185w = 15;

    /* renamed from: x  reason: collision with root package name */
    public static final int f12186x = 16;

    /* renamed from: y  reason: collision with root package name */
    private static final int f12187y = 1;

    /* renamed from: z  reason: collision with root package name */
    private static final int f12188z = 2;

    /* renamed from: a  reason: collision with root package name */
    AudioAttributesImpl f12189a;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface AttributeContentType {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface AttributeUsage {
    }

    static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public static final int f12190a = 6;

        /* renamed from: b  reason: collision with root package name */
        public static final int f12191b = 7;

        /* renamed from: c  reason: collision with root package name */
        public static final int f12192c = 9;

        /* renamed from: d  reason: collision with root package name */
        public static final int f12193d = 10;

        private a() {
        }
    }

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private int f12194a = 0;

        /* renamed from: b  reason: collision with root package name */
        private int f12195b = 0;

        /* renamed from: c  reason: collision with root package name */
        private int f12196c = 0;

        /* renamed from: d  reason: collision with root package name */
        private int f12197d = -1;

        public b() {
        }

        public b(AudioAttributesCompat audioAttributesCompat) {
            this.f12194a = audioAttributesCompat.b();
            this.f12195b = audioAttributesCompat.getContentType();
            this.f12196c = audioAttributesCompat.getFlags();
            this.f12197d = audioAttributesCompat.a();
        }

        public AudioAttributesCompat a() {
            AudioAttributesImpl audioAttributesImpl;
            if (!AudioAttributesCompat.B) {
                AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f12195b).setFlags(this.f12196c).setUsage(this.f12194a);
                int i10 = this.f12197d;
                if (i10 != -1) {
                    usage.setLegacyStreamType(i10);
                }
                audioAttributesImpl = new AudioAttributesImplApi21(usage.build(), this.f12197d);
            } else {
                audioAttributesImpl = new AudioAttributesImplBase(this.f12195b, this.f12196c, this.f12194a, this.f12197d);
            }
            return new AudioAttributesCompat(audioAttributesImpl);
        }

        public b b(int i10) {
            if (i10 == 0 || i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
                this.f12195b = i10;
            } else {
                this.f12194a = 0;
            }
            return this;
        }

        public b c(int i10) {
            this.f12196c = (i10 & 1023) | this.f12196c;
            return this;
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:6:0x0031, code lost:
            r3.f12195b = 4;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:7:0x0034, code lost:
            r3.f12195b = r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x0036, code lost:
            r3.f12194a = androidx.media.AudioAttributesCompat.k(r4);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x003c, code lost:
            return r3;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public androidx.media.AudioAttributesCompat.b d(int r4) {
            /*
                r3 = this;
                r0 = 1
                r1 = 4
                switch(r4) {
                    case 0: goto L_0x0034;
                    case 1: goto L_0x0031;
                    case 2: goto L_0x0031;
                    case 3: goto L_0x002f;
                    case 4: goto L_0x0031;
                    case 5: goto L_0x0031;
                    case 6: goto L_0x0027;
                    case 7: goto L_0x0021;
                    case 8: goto L_0x0031;
                    case 9: goto L_0x0031;
                    case 10: goto L_0x0034;
                    default: goto L_0x0005;
                }
            L_0x0005:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "Invalid stream type "
                r0.append(r1)
                r0.append(r4)
                java.lang.String r1 = " for AudioAttributesCompat"
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "AudioAttributesCompat"
                android.util.Log.e(r1, r0)
                goto L_0x0036
            L_0x0021:
                int r2 = r3.f12196c
                r0 = r0 | r2
                r3.f12196c = r0
                goto L_0x0031
            L_0x0027:
                r3.f12195b = r0
                int r0 = r3.f12196c
                r0 = r0 | r1
                r3.f12196c = r0
                goto L_0x0036
            L_0x002f:
                r0 = 2
                goto L_0x0034
            L_0x0031:
                r3.f12195b = r1
                goto L_0x0036
            L_0x0034:
                r3.f12195b = r0
            L_0x0036:
                int r4 = androidx.media.AudioAttributesCompat.k(r4)
                r3.f12194a = r4
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media.AudioAttributesCompat.b.d(int):androidx.media.AudioAttributesCompat$b");
        }

        public b e(int i10) {
            if (i10 != 10) {
                this.f12197d = i10;
                return d(i10);
            }
            throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
        }

        public b f(int i10) {
            switch (i10) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    break;
                case 16:
                    if (AudioAttributesCompat.B || Build.VERSION.SDK_INT <= 25) {
                        i10 = 12;
                        break;
                    }
                default:
                    i10 = 0;
                    break;
            }
            this.f12194a = i10;
            return this;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
    }

    AudioAttributesCompat() {
    }

    AudioAttributesCompat(AudioAttributesImpl audioAttributesImpl) {
        this.f12189a = audioAttributesImpl;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static AudioAttributesCompat f(Bundle bundle) {
        AudioAttributesImpl f10 = AudioAttributesImplApi21.f(bundle);
        if (f10 == null) {
            return null;
        }
        return new AudioAttributesCompat(f10);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static void g(boolean z10) {
        B = z10;
    }

    static int h(boolean z10, int i10, int i11) {
        if ((i10 & 1) == 1) {
            return z10 ? 1 : 7;
        }
        if ((i10 & 4) == 4) {
            return z10 ? 0 : 6;
        }
        switch (i11) {
            case 0:
                return z10 ? Integer.MIN_VALUE : 3;
            case 1:
            case 12:
            case 14:
            case 16:
                return 3;
            case 2:
                return 0;
            case 3:
                return z10 ? 0 : 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            case 11:
                return 10;
            case 13:
                return 1;
            default:
                if (!z10) {
                    return 3;
                }
                throw new IllegalArgumentException("Unknown usage value " + i11 + " in audio attributes");
        }
    }

    static int i(boolean z10, AudioAttributesCompat audioAttributesCompat) {
        return h(z10, audioAttributesCompat.getFlags(), audioAttributesCompat.b());
    }

    static int k(int i10) {
        switch (i10) {
            case 0:
                return 2;
            case 1:
            case 7:
                return 13;
            case 2:
                return 6;
            case 3:
                return 1;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 2;
            case 8:
                return 3;
            case 10:
                return 11;
            default:
                return 0;
        }
    }

    static String l(int i10) {
        switch (i10) {
            case 0:
                return "USAGE_UNKNOWN";
            case 1:
                return "USAGE_MEDIA";
            case 2:
                return "USAGE_VOICE_COMMUNICATION";
            case 3:
                return "USAGE_VOICE_COMMUNICATION_SIGNALLING";
            case 4:
                return "USAGE_ALARM";
            case 5:
                return "USAGE_NOTIFICATION";
            case 6:
                return "USAGE_NOTIFICATION_RINGTONE";
            case 7:
                return "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
            case 8:
                return "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
            case 9:
                return "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
            case 10:
                return "USAGE_NOTIFICATION_EVENT";
            case 11:
                return "USAGE_ASSISTANCE_ACCESSIBILITY";
            case 12:
                return "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
            case 13:
                return "USAGE_ASSISTANCE_SONIFICATION";
            case 14:
                return "USAGE_GAME";
            case 16:
                return "USAGE_ASSISTANT";
            default:
                return "unknown usage " + i10;
        }
    }

    @Nullable
    public static AudioAttributesCompat m(@NonNull Object obj) {
        if (B) {
            return null;
        }
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21((AudioAttributes) obj);
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.f12189a = audioAttributesImplApi21;
        return audioAttributesCompat;
    }

    /* access modifiers changed from: package-private */
    public int a() {
        return this.f12189a.a();
    }

    public int b() {
        return this.f12189a.b();
    }

    public int c() {
        return this.f12189a.c();
    }

    public int d() {
        return this.f12189a.d();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesImpl audioAttributesImpl = this.f12189a;
        AudioAttributesImpl audioAttributesImpl2 = ((AudioAttributesCompat) obj).f12189a;
        return audioAttributesImpl == null ? audioAttributesImpl2 == null : audioAttributesImpl.equals(audioAttributesImpl2);
    }

    public int getContentType() {
        return this.f12189a.getContentType();
    }

    public int getFlags() {
        return this.f12189a.getFlags();
    }

    public int hashCode() {
        return this.f12189a.hashCode();
    }

    @Nullable
    public Object j() {
        return this.f12189a.e();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Bundle toBundle() {
        return this.f12189a.toBundle();
    }

    public String toString() {
        return this.f12189a.toString();
    }
}
