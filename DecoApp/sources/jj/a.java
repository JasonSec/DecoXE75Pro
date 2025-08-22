package jj;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.CallLogUnreadResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.ContactInfoResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.p;
import com.tplink.tpm5.component.more.voip.scaffold.repository.v0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;

public class a extends h {

    /* renamed from: e  reason: collision with root package name */
    private final p f87006e = ((p) t.a(this.f60585c, p.class));

    /* renamed from: f  reason: collision with root package name */
    private final v0 f87007f = ((v0) t.a(this.f60585c, v0.class));

    public a(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    public void c() {
        if (this.f60585c.q8()) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(this.f87006e.F(2));
            arrayList.add(this.f87007f.S());
            z.mergeDelayError(arrayList, 1).subscribe();
        }
    }

    public LiveData<k<CallLogUnreadResult>> d() {
        return this.f87006e.E();
    }

    public LiveData<k<ContactInfoResult>> e() {
        return this.f87007f.R();
    }

    public void f(String str) {
        this.f87006e.a0(Collections.singletonList(str)).J0();
    }
}
