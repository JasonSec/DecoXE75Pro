package androidx.media;

import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f12202a = versionedParcel.M(audioAttributesImplBase.f12202a, 1);
        audioAttributesImplBase.f12203b = versionedParcel.M(audioAttributesImplBase.f12203b, 2);
        audioAttributesImplBase.f12204c = versionedParcel.M(audioAttributesImplBase.f12204c, 3);
        audioAttributesImplBase.f12205d = versionedParcel.M(audioAttributesImplBase.f12205d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, VersionedParcel versionedParcel) {
        versionedParcel.j0(false, false);
        versionedParcel.M0(audioAttributesImplBase.f12202a, 1);
        versionedParcel.M0(audioAttributesImplBase.f12203b, 2);
        versionedParcel.M0(audioAttributesImplBase.f12204c, 3);
        versionedParcel.M0(audioAttributesImplBase.f12205d, 4);
    }
}
