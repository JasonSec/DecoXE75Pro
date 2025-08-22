package qe;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.tplink.tdp.socket.l;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.c;
import io.reactivex.z;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import pe.g;
import pe.i;
import pe.k;

public class m {

    /* renamed from: a  reason: collision with root package name */
    private final n f67911a;

    /* renamed from: b  reason: collision with root package name */
    private final l f67912b;

    /* renamed from: c  reason: collision with root package name */
    private final List<g<?>> f67913c;

    /* renamed from: d  reason: collision with root package name */
    private final c<i> f67914d = PublishSubject.l();

    /* renamed from: e  reason: collision with root package name */
    private final a f67915e = new a();

    /* renamed from: f  reason: collision with root package name */
    private int f67916f;

    public m(@NonNull n nVar, l lVar) {
        ArrayList arrayList = new ArrayList();
        this.f67913c = arrayList;
        this.f67911a = nVar;
        this.f67912b = lVar;
        arrayList.addAll(nVar.b());
    }

    private void A() {
        td.a.e("TDP", "scheduleReceiveTask");
        this.f67915e.b(this.f67912b.z(this.f67916f).doFinally(new i(this)).subscribe(new j(this), new k(this)));
    }

    /* access modifiers changed from: private */
    /* renamed from: B */
    public void w(k.a aVar) {
        ArrayList arrayList = new ArrayList();
        for (int valueOf : this.f67911a.c()) {
            arrayList.add(Integer.valueOf(valueOf));
        }
        this.f67915e.b(this.f67912b.v(this.f67911a.d(), aVar).flatMap(new l(this, arrayList)).subscribe(new b(this), new k(this), new c(this)));
    }

    private void l(g<?> gVar, byte[] bArr) {
        Object a10;
        if (gVar != null && (a10 = gVar.a(bArr)) != null && !this.f67914d.g() && !this.f67914d.i()) {
            td.a.r("TDP-decodePayload", a10.toString());
            this.f67914d.onNext(a10);
        }
    }

    /* access modifiers changed from: private */
    public void n(Throwable th2) {
        td.a.B("TDP", "handleTDPException" + th2.toString());
        this.f67912b.k(this.f67916f);
        if (!this.f67914d.g() && !this.f67914d.i()) {
            this.f67914d.onError(th2);
        }
        this.f67915e.e();
    }

    private void o() throws IOException {
        td.a.e("TDP", "mDatagramChannel.send");
        for (g<?> C : this.f67913c) {
            this.f67912b.C(this.f67916f, C);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(Long l10) throws Exception {
        td.a.B("TDP", "scheduleTDPCompleteTask");
        m();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(Pair pair) throws Exception {
        l((g) pair.first, (byte[]) pair.second);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(b bVar) throws Exception {
        A();
        o();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 t(List list, Integer num) throws Exception {
        this.f67916f = num.intValue();
        return z.fromIterable(list).flatMap(new a()).doOnSubscribe(new d(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(Long l10) throws Exception {
        o();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v() throws Exception {
        z((long) this.f67911a.a());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(b bVar) throws Exception {
        this.f67915e.e();
        this.f67912b.B();
    }

    /* access modifiers changed from: private */
    public List<i> y(List<i> list, i iVar) {
        Iterator<i> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            i next = it2.next();
            if (next.getContextId() != null && next.getContextId().equals(iVar.getContextId())) {
                list.remove(next);
                break;
            }
        }
        list.add(iVar);
        return list;
    }

    private void z(long j10) {
        this.f67915e.b(z.timer(j10, TimeUnit.MILLISECONDS, io.reactivex.schedulers.b.d()).subscribe(new e(this)));
    }

    public z<List<i>> C(k.a aVar) {
        return io.reactivex.a.V(new f(this, aVar)).R(new g(this)).o(this.f67914d.j()).scan(new ArrayList(), new h(this)).doFinally(new i(this));
    }

    public void m() {
        td.a.B("TDP", "handleTDPComplete");
        this.f67912b.k(this.f67916f);
        if (!this.f67914d.g() && !this.f67914d.i()) {
            this.f67914d.onComplete();
        }
        this.f67915e.e();
    }
}
