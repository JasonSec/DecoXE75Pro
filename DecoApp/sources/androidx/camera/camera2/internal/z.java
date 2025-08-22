package androidx.camera.camera2.internal;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.p0;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.g0;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.w;
import androidx.camera.core.y1;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@RequiresApi(21)
public final class z implements w {

    /* renamed from: g  reason: collision with root package name */
    private static final String f3547g = "Camera2CameraFactory";

    /* renamed from: h  reason: collision with root package name */
    private static final int f3548h = 1;

    /* renamed from: a  reason: collision with root package name */
    private final h0 f3549a;

    /* renamed from: b  reason: collision with root package name */
    private final g0 f3550b;

    /* renamed from: c  reason: collision with root package name */
    private final p0 f3551c;

    /* renamed from: d  reason: collision with root package name */
    private final List<String> f3552d;

    /* renamed from: e  reason: collision with root package name */
    private final h2 f3553e;

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, t0> f3554f = new HashMap();

    public z(@NonNull Context context, @NonNull h0 h0Var, @Nullable CameraSelector cameraSelector) throws InitializationException {
        this.f3549a = h0Var;
        this.f3550b = new g0(1);
        this.f3551c = p0.b(context, h0Var.c());
        this.f3553e = h2.b(context);
        this.f3552d = d(u1.b(this, cameraSelector));
    }

    private List<String> d(@NonNull List<String> list) throws InitializationException {
        ArrayList arrayList = new ArrayList();
        for (String next : list) {
            if (next.equals("0") || next.equals(TerminalMeta.ANDROID) || g(next)) {
                arrayList.add(next);
            } else {
                y1.a(f3547g, "Camera " + next + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
            }
        }
        return arrayList;
    }

    private boolean g(@NonNull String str) throws InitializationException {
        if ("robolectric".equals(Build.FINGERPRINT)) {
            return true;
        }
        try {
            int[] iArr = (int[]) this.f3551c.d(str).a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i10 : iArr) {
                    if (i10 == 0) {
                        return true;
                    }
                }
            }
            return false;
        } catch (CameraAccessExceptionCompat e10) {
            throw new InitializationException((Throwable) w1.a(e10));
        }
    }

    @NonNull
    public CameraInternal b(@NonNull String str) throws CameraUnavailableException {
        if (this.f3552d.contains(str)) {
            return new Camera2CameraImpl(this.f3551c, str, e(str), this.f3550b, this.f3549a.b(), this.f3549a.c(), this.f3553e);
        }
        throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
    }

    @NonNull
    public Set<String> c() {
        return new LinkedHashSet(this.f3552d);
    }

    /* access modifiers changed from: package-private */
    public t0 e(@NonNull String str) throws CameraUnavailableException {
        try {
            t0 t0Var = this.f3554f.get(str);
            if (t0Var != null) {
                return t0Var;
            }
            t0 t0Var2 = new t0(str, this.f3551c);
            this.f3554f.put(str, t0Var2);
            return t0Var2;
        } catch (CameraAccessExceptionCompat e10) {
            throw w1.a(e10);
        }
    }

    @NonNull
    /* renamed from: f */
    public p0 a() {
        return this.f3551c;
    }
}
