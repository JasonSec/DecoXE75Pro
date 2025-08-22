package androidx.camera.camera2.internal.compat.workaround;

import android.hardware.camera2.CameraDevice;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.camera2.internal.compat.workaround.v;
import androidx.camera.core.impl.utils.futures.a;
import java.util.List;

public final /* synthetic */ class u implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v.b f3129a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraDevice f3130b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SessionConfigurationCompat f3131c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ List f3132d;

    public /* synthetic */ u(v.b bVar, CameraDevice cameraDevice, SessionConfigurationCompat sessionConfigurationCompat, List list) {
        this.f3129a = bVar;
        this.f3130b = cameraDevice;
        this.f3131c = sessionConfigurationCompat;
        this.f3132d = list;
    }

    public final e3.a apply(Object obj) {
        return this.f3129a.a(this.f3130b, this.f3131c, this.f3132d);
    }
}
