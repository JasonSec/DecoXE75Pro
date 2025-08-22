package com.tplink.tpm5.component.more.sms.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.paging.c;
import androidx.paging.f;
import androidx.paging.h;
import androidx.paging.l;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsBean;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsBoxBean;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsListResult;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsDeleteParams;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsListParams;
import com.tplink.tpm5.component.more.sms.repository.bo.params.SmsMarkParams;
import com.tplink.tpm5.component.more.sms.repository.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class y extends h {

    /* renamed from: l  reason: collision with root package name */
    private static final int f65207l = 8;

    /* renamed from: e  reason: collision with root package name */
    private final w f65208e = ((w) t.a(this.f60585c, r()));

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f65209f = new SingleLiveEvent<>();

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f65210g = new SingleLiveEvent<>();

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f65211h = new SingleLiveEvent<>();
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public b f65212i;

    /* renamed from: j  reason: collision with root package name */
    private LiveData<androidx.paging.h<SmsBean>> f65213j;

    /* renamed from: k  reason: collision with root package name */
    private String f65214k;

    private class b extends l<SmsBean> {
        private b() {
        }

        public void n(@NonNull l.d dVar, @NonNull l.b<SmsBean> bVar) {
            y.this.C(bVar, (l.e<SmsBean>) null, 0);
        }

        public void o(@NonNull l.g gVar, @NonNull l.e<SmsBean> eVar) {
            y.this.C((l.b<SmsBean>) null, eVar, gVar.f12968a);
        }
    }

    private class c extends c.b<Integer, SmsBean> {
        private c() {
        }

        @NonNull
        public androidx.paging.c<Integer, SmsBean> a() {
            if (y.this.f65212i == null || y.this.f65212i.f()) {
                y yVar = y.this;
                b unused = yVar.f65212i = new b();
            }
            return y.this.f65212i;
        }
    }

    public y(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A() throws Exception {
        this.f65210g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(Throwable th2) throws Exception {
        this.f65210g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public void C(l.b<SmsBean> bVar, l.e<SmsBean> eVar, int i10) {
        SmsBoxBean F = this.f65208e.F(this.f65214k);
        if (bVar != null || this.f65208e.a0(this.f65214k)) {
            q(bVar, eVar, i10, F);
        } else if (!F.getSmsList().isEmpty() && eVar != null) {
            eVar.a(s(i10, F.getSmsList().size() - i10 > 8 ? i10 + 8 : F.getSmsList().size()));
        }
    }

    private void q(l.b<SmsBean> bVar, l.e<SmsBean> eVar, int i10, SmsBoxBean smsBoxBean) {
        int i11;
        List<SmsBean> list;
        SmsListParams smsListParams = new SmsListParams();
        if (bVar != null) {
            smsListParams.setStartId(Integer.valueOf(smsBoxBean.getStartId()));
        } else if (!smsBoxBean.getSmsList().isEmpty() && smsBoxBean.getSmsList().size() >= 8) {
            if (this.f65208e.b0(this.f65214k)) {
                list = smsBoxBean.getSmsList();
                i11 = Math.min((smsBoxBean.getPositionIndex() * 8) - 1, smsBoxBean.getSmsList().size() - 1);
            } else {
                list = smsBoxBean.getSmsList();
                i11 = smsBoxBean.getSmsList().size() - 1;
            }
            smsListParams.setFromId(Integer.valueOf(list.get(i11).getId()));
        }
        smsListParams.setBox(this.f65214k);
        this.f65208e.H(smsListParams).subscribe(new r(this, bVar, smsListParams, i10, eVar, smsBoxBean));
    }

    private List<SmsBean> s(int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        while (i10 < i11) {
            arrayList.add(this.f65208e.F(this.f65214k).getSmsList().get(i10));
            i10++;
        }
        Collections.sort(arrayList, new x());
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(l.b bVar, SmsListParams smsListParams, int i10, l.e eVar, SmsBoxBean smsBoxBean, SmsListResult smsListResult) throws Exception {
        if (bVar == null || smsListParams.getStartId() == null) {
            int size = this.f65208e.F(this.f65214k).getSmsList().size();
            if (size - i10 >= 8) {
                size = i10 + 8;
            }
            this.f65209f.n(Boolean.TRUE);
            eVar.a(s(i10, size));
            if (smsBoxBean.isMore()) {
                C((l.b<SmsBean>) null, eVar, i10 + 8);
                return;
            }
            return;
        }
        int min = Math.min(this.f65208e.F(this.f65214k).getSmsList().size(), 8);
        this.f65209f.n(Boolean.FALSE);
        bVar.a(s(i10, min), i10);
        p.t().E3(this.f65214k, smsListResult.getSum());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int w(SmsBean smsBean, SmsBean smsBean2) {
        return (int) (smsBean2.getTime() - smsBean.getTime());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x() throws Exception {
        this.f65211h.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(Throwable th2) throws Exception {
        this.f65211h.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(io.reactivex.disposables.b bVar) throws Exception {
        this.f65210g.n(null);
    }

    public void D(SmsMarkParams smsMarkParams) {
        this.f65208e.z0(smsMarkParams).M(new s(this)).O(new t(this)).J0();
    }

    public void E() {
        b bVar = this.f65212i;
        if (bVar != null) {
            bVar.d();
        }
    }

    public void F(SmsDeleteParams smsDeleteParams) {
        this.f65208e.B0(smsDeleteParams).R(new u(this)).M(new v(this)).O(new w(this)).J0();
    }

    public void G(String str) {
        this.f65214k = str;
    }

    public LiveData<Boolean> m() {
        return this.f65210g;
    }

    public LiveData<Boolean> n() {
        return this.f65209f;
    }

    public LiveData<Boolean> o() {
        return this.f65211h;
    }

    public LiveData<androidx.paging.h<SmsBean>> p() {
        if (this.f65213j == null) {
            this.f65213j = new f(new c(), new h.f.a().e(8).c(8).b(false).f(1).a()).a();
        }
        return this.f65213j;
    }

    /* access modifiers changed from: protected */
    public Class<? extends w> r() {
        return w.class;
    }

    public boolean t() {
        return this.f65208e.a0(this.f65214k);
    }

    public boolean u() {
        return this.f65208e.F(this.f65214k).getSmsList().isEmpty();
    }
}
