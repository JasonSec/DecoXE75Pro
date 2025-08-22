package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.List;

@RequiresApi(33)
public class m extends l {
    m(int i10, @NonNull Surface surface) {
        this((Object) new OutputConfiguration(i10, surface));
    }

    m(@NonNull Surface surface) {
        super((Object) new OutputConfiguration(surface));
    }

    m(@NonNull Object obj) {
        super(obj);
    }

    @RequiresApi(33)
    static m s(@NonNull OutputConfiguration outputConfiguration) {
        return new m((Object) outputConfiguration);
    }

    public /* bridge */ /* synthetic */ int a() {
        return super.a();
    }

    @Nullable
    public /* bridge */ /* synthetic */ String b() {
        return super.b();
    }

    @Nullable
    public /* bridge */ /* synthetic */ Surface c() {
        return super.c();
    }

    public void d(long j10) {
        if (j10 != -1) {
            ((OutputConfiguration) l()).setStreamUseCase(j10);
        }
    }

    public /* bridge */ /* synthetic */ void e(@NonNull Surface surface) {
        super.e(surface);
    }

    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public /* bridge */ /* synthetic */ void f(@NonNull Surface surface) {
        super.f(surface);
    }

    public /* bridge */ /* synthetic */ void g(@Nullable String str) {
        super.g(str);
    }

    public /* bridge */ /* synthetic */ int h() {
        return super.h();
    }

    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @NonNull
    public /* bridge */ /* synthetic */ List i() {
        return super.i();
    }

    public /* bridge */ /* synthetic */ void j() {
        super.j();
    }

    public long k() {
        return ((OutputConfiguration) l()).getStreamUseCase();
    }

    @NonNull
    public /* bridge */ /* synthetic */ Object l() {
        return super.l();
    }
}
