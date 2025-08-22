package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class LifecycleService extends Service implements x {

    /* renamed from: a  reason: collision with root package name */
    private final q0 f11889a = new q0(this);

    @NonNull
    public Lifecycle getLifecycle() {
        return this.f11889a.a();
    }

    @CallSuper
    @Nullable
    public IBinder onBind(@NonNull Intent intent) {
        this.f11889a.b();
        return null;
    }

    @CallSuper
    public void onCreate() {
        this.f11889a.c();
        super.onCreate();
    }

    @CallSuper
    public void onDestroy() {
        this.f11889a.d();
        super.onDestroy();
    }

    @CallSuper
    public void onStart(@Nullable Intent intent, int i10) {
        this.f11889a.e();
        super.onStart(intent, i10);
    }

    @CallSuper
    public int onStartCommand(@Nullable Intent intent, int i10, int i11) {
        return super.onStartCommand(intent, i10, i11);
    }
}
