package androidx.camera.core.impl;

import android.media.CamcorderProfile;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;

@RequiresApi(21)
@AutoValue
public abstract class n {

    /* renamed from: a  reason: collision with root package name */
    public static int f4299a = -1;

    @NonNull
    public static n a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21) {
        return new c(i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21);
    }

    @NonNull
    public static n b(@NonNull CamcorderProfile camcorderProfile) {
        return new c(camcorderProfile.duration, camcorderProfile.quality, camcorderProfile.fileFormat, camcorderProfile.videoCodec, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, camcorderProfile.audioCodec, camcorderProfile.audioBitRate, camcorderProfile.audioSampleRate, camcorderProfile.audioChannels);
    }

    public abstract int c();

    public abstract int d();

    public abstract int e();

    @Nullable
    public String f() {
        switch (e()) {
            case 1:
                return "audio/3gpp";
            case 2:
                return "audio/amr-wb";
            case 3:
            case 4:
            case 5:
                return "audio/mp4a-latm";
            case 6:
                return "audio/vorbis";
            case 7:
                return "audio/opus";
            default:
                return null;
        }
    }

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public int k() {
        int e10 = e();
        if (e10 == 3) {
            return 2;
        }
        if (e10 == 4) {
            return 5;
        }
        if (e10 != 5) {
            return f4299a;
        }
        return 39;
    }

    public abstract int l();

    public abstract int m();

    @Nullable
    public String n() {
        int m10 = m();
        if (m10 == 1) {
            return "video/3gpp";
        }
        if (m10 == 2) {
            return "video/avc";
        }
        if (m10 == 3) {
            return "video/mp4v-es";
        }
        if (m10 == 4) {
            return "video/x-vnd.on2.vp8";
        }
        if (m10 != 5) {
            return null;
        }
        return "video/hevc";
    }

    public abstract int o();

    public abstract int p();

    public abstract int q();
}
