package androidx.camera.camera2.internal;

import androidx.camera.camera2.internal.compat.c0;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.List;

public final /* synthetic */ class n3 implements CallbackToFutureAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q3 f3317a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f3318b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c0 f3319c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ SessionConfigurationCompat f3320d;

    public /* synthetic */ n3(q3 q3Var, List list, c0 c0Var, SessionConfigurationCompat sessionConfigurationCompat) {
        this.f3317a = q3Var;
        this.f3318b = list;
        this.f3319c = c0Var;
        this.f3320d = sessionConfigurationCompat;
    }

    public final Object a(CallbackToFutureAdapter.a aVar) {
        return this.f3317a.N(this.f3318b, this.f3319c, this.f3320d, aVar);
    }
}
