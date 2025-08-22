package pe;

import android.util.Pair;
import com.tplink.tdp.socket.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.List;
import pe.k;
import qe.m;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final l f67805a = new l();

    /* renamed from: b  reason: collision with root package name */
    private k.a f67806b;

    /* access modifiers changed from: private */
    public /* synthetic */ m g(k kVar) throws Exception {
        return new m(kVar.b(), this.f67805a);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 i(Pair pair) throws Exception {
        Object obj = pair.first;
        return obj == null ? z.empty() : z.just(((g) obj).a((byte[]) pair.second));
    }

    public z<List<i>> d(k kVar) {
        k.a aVar = this.f67806b;
        if (aVar != null) {
            aVar.a();
        }
        this.f67806b = kVar.a();
        return z.fromCallable(new c(this, kVar)).flatMap(new d(kVar));
    }

    public z<i> e() {
        return this.f67805a.u().flatMap(new e());
    }

    public k.a f() {
        return this.f67806b;
    }

    public void j() {
        this.f67805a.D();
    }
}
