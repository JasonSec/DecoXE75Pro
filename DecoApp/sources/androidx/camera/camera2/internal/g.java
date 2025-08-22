package androidx.camera.camera2.internal;

import android.media.CamcorderProfile;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.b0;
import androidx.camera.camera2.internal.compat.quirk.e;
import androidx.camera.camera2.internal.compat.workaround.c;
import androidx.camera.core.impl.m;
import androidx.camera.core.impl.n;
import androidx.camera.core.y1;

@RequiresApi(21)
public class g implements m {

    /* renamed from: e  reason: collision with root package name */
    private static final String f3183e = "Camera2CamcorderProfileProvider";

    /* renamed from: b  reason: collision with root package name */
    private final boolean f3184b;

    /* renamed from: c  reason: collision with root package name */
    private final int f3185c;

    /* renamed from: d  reason: collision with root package name */
    private final c f3186d;

    public g(@NonNull String str, @NonNull b0 b0Var) {
        boolean z10;
        int i10;
        try {
            i10 = Integer.parseInt(str);
            z10 = true;
        } catch (NumberFormatException unused) {
            y1.p(f3183e, "Camera id is not an integer: " + str + ", unable to create CamcorderProfileProvider");
            z10 = false;
            i10 = -1;
        }
        this.f3184b = z10;
        this.f3185c = i10;
        this.f3186d = new c((e) androidx.camera.camera2.internal.compat.quirk.g.a(str, b0Var).b(e.class));
    }

    @Nullable
    private n b(int i10) {
        CamcorderProfile camcorderProfile;
        try {
            camcorderProfile = CamcorderProfile.get(this.f3185c, i10);
        } catch (RuntimeException e10) {
            y1.q(f3183e, "Unable to get CamcorderProfile by quality: " + i10, e10);
            camcorderProfile = null;
        }
        if (camcorderProfile != null) {
            return n.b(camcorderProfile);
        }
        return null;
    }

    public boolean a(int i10) {
        if (!this.f3184b || !CamcorderProfile.hasProfile(this.f3185c, i10)) {
            return false;
        }
        if (!this.f3186d.a()) {
            return true;
        }
        return this.f3186d.b(b(i10));
    }

    @Nullable
    public n get(int i10) {
        if (!this.f3184b || !CamcorderProfile.hasProfile(this.f3185c, i10)) {
            return null;
        }
        n b10 = b(i10);
        if (!this.f3186d.b(b10)) {
            return null;
        }
        return b10;
    }
}
