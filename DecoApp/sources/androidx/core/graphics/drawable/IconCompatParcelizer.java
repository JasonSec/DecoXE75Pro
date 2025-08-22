package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({RestrictTo.Scope.LIBRARY})
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f8873a = versionedParcel.M(iconCompat.f8873a, 1);
        iconCompat.f8875c = versionedParcel.t(iconCompat.f8875c, 2);
        iconCompat.f8876d = versionedParcel.W(iconCompat.f8876d, 3);
        iconCompat.f8877e = versionedParcel.M(iconCompat.f8877e, 4);
        iconCompat.f8878f = versionedParcel.M(iconCompat.f8878f, 5);
        iconCompat.f8879g = (ColorStateList) versionedParcel.W(iconCompat.f8879g, 6);
        iconCompat.f8881i = versionedParcel.d0(iconCompat.f8881i, 7);
        iconCompat.f8882j = versionedParcel.d0(iconCompat.f8882j, 8);
        iconCompat.f();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.j0(true, true);
        iconCompat.g(versionedParcel.i());
        int i10 = iconCompat.f8873a;
        if (-1 != i10) {
            versionedParcel.M0(i10, 1);
        }
        byte[] bArr = iconCompat.f8875c;
        if (bArr != null) {
            versionedParcel.u0(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f8876d;
        if (parcelable != null) {
            versionedParcel.X0(parcelable, 3);
        }
        int i11 = iconCompat.f8877e;
        if (i11 != 0) {
            versionedParcel.M0(i11, 4);
        }
        int i12 = iconCompat.f8878f;
        if (i12 != 0) {
            versionedParcel.M0(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f8879g;
        if (colorStateList != null) {
            versionedParcel.X0(colorStateList, 6);
        }
        String str = iconCompat.f8881i;
        if (str != null) {
            versionedParcel.f1(str, 7);
        }
        String str2 = iconCompat.f8882j;
        if (str2 != null) {
            versionedParcel.f1(str2, 8);
        }
    }
}
