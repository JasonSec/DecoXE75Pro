package ui;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallLogBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.CallLogRemoveResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.CallLogResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.ContactInfoResult;
import com.tplink.tpm5.component.more.voip.scaffold.repository.p;
import com.tplink.tpm5.component.more.voip.scaffold.repository.v0;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public class g extends h {

    /* renamed from: e  reason: collision with root package name */
    private final p f87460e = ((p) t.a(this.f60585c, p.class));

    /* renamed from: f  reason: collision with root package name */
    private final v0 f87461f = ((v0) t.a(this.f60585c, v0.class));

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f87462g = new SingleLiveEvent2<>();

    /* renamed from: h  reason: collision with root package name */
    private final List<String> f87463h = new ArrayList();

    public g(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public void n(CallLogRemoveResult callLogRemoveResult) {
        SingleLiveEvent2<Boolean> singleLiveEvent2;
        Boolean bool;
        List<CallLogRemoveResult.CallLogRemoveBean> callLogList = callLogRemoveResult.getCallLogList();
        if (callLogList != null) {
            Iterator<CallLogRemoveResult.CallLogRemoveBean> it2 = callLogList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (it2.next().getErrorCode() != 0) {
                        singleLiveEvent2 = this.f87462g;
                        bool = Boolean.FALSE;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        singleLiveEvent2 = this.f87462g;
        bool = Boolean.TRUE;
        singleLiveEvent2.n(bool);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p() throws Exception {
        this.f87462g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(Throwable th2) throws Exception {
        this.f87462g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Map r(k kVar) {
        return (kVar == null || kVar.c() == null) ? new HashMap() : ((ContactInfoResult) kVar.c()).getContactMap();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(b bVar) throws Exception {
        this.f87462g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(Throwable th2) throws Exception {
        this.f87462g.n(Boolean.FALSE);
    }

    public void i() {
        this.f87460e.x().L0(new e(this), new f(this));
    }

    public LiveData<k<CallLogResult>> j() {
        return this.f87460e.C();
    }

    public LiveData<Boolean> k() {
        return this.f87462g;
    }

    public void l(int i10) {
        this.f87460e.D(i10).subscribe();
    }

    public LiveData<Map<String, String>> m() {
        return r0.b(this.f87461f.R(), new d());
    }

    public boolean o() {
        return this.f60585c.p8();
    }

    public void u(List<CallLogBean> list) {
        ArrayList arrayList = new ArrayList();
        for (CallLogBean id2 : list) {
            arrayList.add(id2.getId());
        }
        if (!this.f87463h.containsAll(arrayList)) {
            this.f87460e.a0(arrayList).J0();
            this.f87463h.clear();
            this.f87463h.addAll(arrayList);
        }
    }

    public void v(String str) {
        this.f87460e.e0(Collections.singletonList(str)).doOnSubscribe(new a(this)).subscribe(new b(this), new c(this));
    }
}
