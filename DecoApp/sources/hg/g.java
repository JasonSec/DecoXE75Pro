package hg;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.bridgeport.repository.bo.BridgePortBean;
import com.tplink.tpm5.component.more.bridgeport.repository.c;
import com.tplink.tpm5.component.more.cpe.repository.q;
import com.tplink.tpm5.component.more.datasetting.repository.b;
import com.tplink.tpm5.component.more.vlan.repository.k;
import com.tplink.tpm5.component.more.wan.repository.s;
import com.tplink.tpm5.component.more.workingmode.repository.bo.result.WorkingModeResult;
import com.tplink.tpm5.component.more.workingmode.repository.j;
import io.reactivex.z;
import java.util.ArrayList;

public class g extends h {

    /* renamed from: e  reason: collision with root package name */
    private final j f66194e = ((j) t.a(this.f60585c, j.class));

    /* renamed from: f  reason: collision with root package name */
    private final s1 f66195f = ((s1) t.a(this.f60585c, s1.class));

    /* renamed from: g  reason: collision with root package name */
    private final s f66196g = ((s) t.a(this.f60585c, s.class));

    /* renamed from: h  reason: collision with root package name */
    private final q f66197h = ((q) t.a(this.f60585c, q.class));

    /* renamed from: i  reason: collision with root package name */
    private final b f66198i = ((b) t.a(this.f60585c, b.class));

    /* renamed from: j  reason: collision with root package name */
    private final c f66199j = ((c) t.a(this.f60585c, c.class));

    /* renamed from: k  reason: collision with root package name */
    private final f0<Boolean> f66200k = new f0<>();

    /* renamed from: l  reason: collision with root package name */
    private final f0<WorkingModeResult> f66201l = new f0<>();

    public g(@NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(io.reactivex.disposables.b bVar) throws Exception {
        this.f66201l.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(String str, EnumOperationMode enumOperationMode, WorkingModeResult workingModeResult) throws Exception {
        this.f66201l.n(workingModeResult);
        if (workingModeResult.getRebootTime() == 0) {
            t(str);
        }
        w(enumOperationMode, EnumOperationMode.fromString(str), true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(EnumOperationMode enumOperationMode, String str, Throwable th2) throws Exception {
        f0<WorkingModeResult> f0Var;
        WorkingModeResult workingModeResult;
        if (!(th2 instanceof TMPException) || ((TMPException) th2).getErrCode() != -3301) {
            f0Var = this.f66201l;
            workingModeResult = new WorkingModeResult(-1);
        } else {
            f0Var = this.f66201l;
            workingModeResult = new WorkingModeResult(0);
        }
        f0Var.n(workingModeResult);
        w(enumOperationMode, EnumOperationMode.fromString(str), false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(io.reactivex.disposables.b bVar) throws Exception {
        this.f66200k.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r() throws Exception {
        this.f66200k.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(Throwable th2) throws Exception {
        this.f66200k.n(Boolean.FALSE);
    }

    private void t(String str) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f66195f.Y0());
        if (EnumOperationMode.MODE_LTE == EnumOperationMode.fromString(str) || EnumOperationMode.MODE_MOBILE_5G == EnumOperationMode.fromString(str)) {
            arrayList.add(this.f66197h.F());
            obj = this.f66198i.f();
        } else {
            arrayList.add(this.f66196g.C());
            arrayList.add(this.f66196g.H());
            obj = ((k) t.a(this.f60585c, k.class)).A();
        }
        arrayList.add(obj);
        z.mergeDelayError(arrayList).subscribe();
    }

    private void w(EnumOperationMode enumOperationMode, EnumOperationMode enumOperationMode2, boolean z10) {
        p.t().h3(enumOperationMode, enumOperationMode2, z10);
    }

    public void i() {
        this.f66199j.h().subscribe();
    }

    public LiveData<com.tplink.apps.extensions.resource.k<BridgePortBean>> j() {
        return this.f66199j.g();
    }

    public LiveData<Boolean> k() {
        return this.f66200k;
    }

    public LiveData<WorkingModeResult> l() {
        return this.f66201l;
    }

    public boolean m() {
        return this.f60585c.K1();
    }

    public void u(int i10) {
        EnumOperationMode F0 = this.f60585c.F0();
        String name = EnumOperationMode.MODE_MOBILE_BRIDGE.getName();
        this.f66199j.k(i10).R(new d(this)).o(this.f66194e.P(EnumOperationMode.fromString(name))).subscribe(new e(this, name, F0), new f(this, F0, name));
    }

    public void v(int i10) {
        this.f66199j.k(i10).R(new a(this)).L0(new b(this), new c(this));
    }
}
