package androidx.camera.extensions;

import android.content.Context;
import androidx.camera.core.q;
import androidx.camera.extensions.internal.p;
import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class e implements CallbackToFutureAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f4995a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f4996b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ q f4997c;

    public /* synthetic */ e(p pVar, Context context, q qVar) {
        this.f4995a = pVar;
        this.f4996b = context;
        this.f4997c = qVar;
    }

    public final Object a(CallbackToFutureAdapter.a aVar) {
        return ExtensionsManager.j(this.f4995a, this.f4996b, this.f4997c, aVar);
    }
}
