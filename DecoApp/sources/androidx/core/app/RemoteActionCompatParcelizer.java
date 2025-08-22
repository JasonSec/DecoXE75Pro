package androidx.core.app;

import android.app.PendingIntent;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({RestrictTo.Scope.LIBRARY})
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel versionedParcel) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f8385a = (IconCompat) versionedParcel.h0(remoteActionCompat.f8385a, 1);
        remoteActionCompat.f8386b = versionedParcel.w(remoteActionCompat.f8386b, 2);
        remoteActionCompat.f8387c = versionedParcel.w(remoteActionCompat.f8387c, 3);
        remoteActionCompat.f8388d = (PendingIntent) versionedParcel.W(remoteActionCompat.f8388d, 4);
        remoteActionCompat.f8389e = versionedParcel.m(remoteActionCompat.f8389e, 5);
        remoteActionCompat.f8390f = versionedParcel.m(remoteActionCompat.f8390f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) {
        versionedParcel.j0(false, false);
        versionedParcel.m1(remoteActionCompat.f8385a, 1);
        versionedParcel.z0(remoteActionCompat.f8386b, 2);
        versionedParcel.z0(remoteActionCompat.f8387c, 3);
        versionedParcel.X0(remoteActionCompat.f8388d, 4);
        versionedParcel.n0(remoteActionCompat.f8389e, 5);
        versionedParcel.n0(remoteActionCompat.f8390f, 6);
    }
}
