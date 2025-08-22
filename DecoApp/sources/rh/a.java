package rh;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag;
import com.tplink.tpm5.component.more.mounting.bean.EnumMountingTag;

public class a extends h {

    /* renamed from: e  reason: collision with root package name */
    private final f0<EnumMountingTag> f67976e = new f0<>();

    /* renamed from: f  reason: collision with root package name */
    private final f0<EnumMountingDetailTag> f67977f = new f0<>();

    public a(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    public String c() {
        return this.f60585c.r();
    }

    public LiveData<EnumMountingDetailTag> d() {
        return this.f67977f;
    }

    public LiveData<EnumMountingTag> e() {
        return this.f67976e;
    }

    public boolean f() {
        return this.f60585c.F6();
    }

    public boolean g() {
        return this.f60585c.T6();
    }

    public void h(EnumMountingDetailTag enumMountingDetailTag) {
        this.f67977f.q(enumMountingDetailTag);
    }

    public void i(EnumMountingTag enumMountingTag) {
        this.f67976e.q(enumMountingTag);
    }
}
