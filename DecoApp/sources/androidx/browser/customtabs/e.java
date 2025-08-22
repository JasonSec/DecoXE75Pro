package androidx.browser.customtabs;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.support.customtabs.b;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

public abstract class e implements ServiceConnection {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Context f2677a;

    class a extends c {
        a(b bVar, ComponentName componentName, Context context) {
            super(bVar, componentName, context);
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Context a() {
        return this.f2677a;
    }

    public abstract void b(@NonNull ComponentName componentName, @NonNull c cVar);

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void c(@NonNull Context context) {
        this.f2677a = context;
    }

    public final void onServiceConnected(@NonNull ComponentName componentName, @NonNull IBinder iBinder) {
        if (this.f2677a != null) {
            b(componentName, new a(b.C0003b.a(iBinder), componentName, this.f2677a));
            return;
        }
        throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
    }
}
