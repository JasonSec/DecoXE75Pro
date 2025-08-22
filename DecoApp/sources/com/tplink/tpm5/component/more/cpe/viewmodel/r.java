package com.tplink.tpm5.component.more.cpe.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.cpe.repository.bo.CellLockInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.CellLockLteBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.CellLockNrBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.results.CellLockResult;
import com.tplink.tpm5.component.more.cpe.repository.q;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public class r extends h {

    /* renamed from: o  reason: collision with root package name */
    public static final int f62264o = -1;

    /* renamed from: p  reason: collision with root package name */
    private static final String f62265p = "";

    /* renamed from: q  reason: collision with root package name */
    private static final String f62266q = "-";

    /* renamed from: e  reason: collision with root package name */
    private final f0<CellLockInfoBean> f62267e = new f0<>();

    /* renamed from: f  reason: collision with root package name */
    private final f0<Integer> f62268f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f62269g = new SingleLiveEvent<>();

    /* renamed from: h  reason: collision with root package name */
    protected q f62270h = ((q) t.a(this.f60585c, n()));

    /* renamed from: i  reason: collision with root package name */
    private CellLockLteBean f62271i = null;

    /* renamed from: j  reason: collision with root package name */
    private CellLockNrBean f62272j = null;

    /* renamed from: k  reason: collision with root package name */
    private String f62273k;

    /* renamed from: l  reason: collision with root package name */
    private String f62274l;

    /* renamed from: m  reason: collision with root package name */
    private String f62275m;

    /* renamed from: n  reason: collision with root package name */
    private String f62276n;

    public r(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(b bVar) throws Exception {
        this.f62268f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(CellLockResult cellLockResult) throws Exception {
        if (cellLockResult == null || cellLockResult.getResultErrorCode().intValue() != 1) {
            this.f62268f.n(0);
            return;
        }
        this.f62268f.n(-1);
        this.f62270h.H();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f62268f.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f62268f.n(1);
        }
    }

    private int D(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return -1;
        }
    }

    private boolean f(String str, String str2, Integer num, Map<String, Map<Integer, List<Integer>>> map) {
        if (str == null || "".equals(str) || f62266q.equals(str) || "".equals(str2) || num.intValue() == -1 || map == null || map.get(str2) == null) {
            return false;
        }
        int D = D(str);
        List list = (List) map.get(str2).get(num);
        return list != null && list.size() >= 2 && D >= ((Integer) list.get(0)).intValue() && D <= ((Integer) list.get(1)).intValue();
    }

    private boolean g(String str, List<Integer> list) {
        if (str == null || "".equals(str) || f62266q.equals(str)) {
            return false;
        }
        int D = D(str);
        return list != null && list.size() >= 2 && D >= list.get(0).intValue() && D <= list.get(1).intValue();
    }

    public void E(String str) {
        this.f62273k = str;
    }

    public void F(CellLockLteBean cellLockLteBean) {
        this.f62271i = cellLockLteBean;
    }

    public void G(CellLockNrBean cellLockNrBean) {
        this.f62272j = cellLockNrBean;
    }

    public void H(CellLockInfoBean cellLockInfoBean) {
        this.f62270h.Q0(cellLockInfoBean).doOnSubscribe(new n(this)).subscribe(new o(this), new p(this));
    }

    public void I(boolean z10) {
        this.f62269g.n(Boolean.valueOf(z10));
    }

    public void J(String str) {
        this.f62275m = str;
    }

    public void K(String str) {
        this.f62276n = str;
    }

    public void L(String str) {
        this.f62274l = str;
    }

    public void h() {
        this.f62273k = null;
        this.f62274l = null;
        this.f62275m = null;
        this.f62276n = null;
    }

    public String i() {
        return this.f62273k;
    }

    public CellLockLteBean j() {
        return this.f62271i;
    }

    public CellLockNrBean k() {
        return this.f62272j;
    }

    public LiveData<CellLockInfoBean> l() {
        return this.f62267e;
    }

    public void m() {
        z<CellLockInfoBean> D = this.f62270h.D();
        f0<CellLockInfoBean> f0Var = this.f62267e;
        Objects.requireNonNull(f0Var);
        D.doOnNext(new q(f0Var)).subscribe();
    }

    /* access modifiers changed from: protected */
    public Class<? extends q> n() {
        return q.class;
    }

    public LiveData<Boolean> o() {
        return this.f62269g;
    }

    public String p() {
        return this.f62275m;
    }

    public String q() {
        return this.f62276n;
    }

    public String r() {
        return this.f62274l;
    }

    public LiveData<Integer> s() {
        return this.f62268f;
    }

    public boolean t(CellLockLteBean cellLockLteBean) {
        return cellLockLteBean == null || (cellLockLteBean.getBandCoupleInfo() != null && !cellLockLteBean.getBandCoupleInfo().isEmpty());
    }

    public boolean u(CellLockNrBean cellLockNrBean) {
        if (cellLockNrBean == null) {
            return true;
        }
        if (cellLockNrBean.getNrarfcnRange() != null || cellLockNrBean.getBandCoupleInfo() == null || cellLockNrBean.getBandCoupleInfo().isEmpty()) {
            return cellLockNrBean.getNrarfcnRange() != null && !cellLockNrBean.getNrarfcnRange().isEmpty() && cellLockNrBean.getBandCoupleInfo() == null;
        }
        return true;
    }

    public boolean v() {
        return this.f60585c.P1();
    }

    public boolean w(String str) {
        Map<String, List<Integer>> bandCoupleInfo;
        if (this.f62271i == null || str == null || "".equals(str) || f62266q.equals(str) || (bandCoupleInfo = this.f62271i.getBandCoupleInfo()) == null) {
            return false;
        }
        ArrayList<List> arrayList = new ArrayList<>(bandCoupleInfo.values());
        int D = D(str);
        for (List list : arrayList) {
            if (list != null && list.size() >= 2 && D >= ((Integer) list.get(0)).intValue() && D <= ((Integer) list.get(1)).intValue()) {
                return true;
            }
        }
        return false;
    }

    public boolean x(String str, String str2, Integer num) {
        CellLockNrBean cellLockNrBean = this.f62272j;
        if (cellLockNrBean == null) {
            return false;
        }
        return cellLockNrBean.getNrarfcnRange() == null ? f(str, str2, num, this.f62272j.getBandCoupleInfo()) : g(str, this.f62272j.getNrarfcnRange());
    }

    public boolean y(String str) {
        if (this.f62271i == null || str == null || "".equals(str) || f62266q.equals(str)) {
            return false;
        }
        List<Integer> pciRange = this.f62271i.getPciRange();
        int D = D(str);
        return pciRange != null && pciRange.size() >= 2 && D >= pciRange.get(0).intValue() && D <= pciRange.get(1).intValue();
    }

    public boolean z(String str) {
        if (this.f62272j == null || str == null || "".equals(str) || f62266q.equals(str)) {
            return false;
        }
        List<Integer> pciRange = this.f62272j.getPciRange();
        int D = D(str);
        return pciRange != null && pciRange.size() >= 2 && D >= pciRange.get(0).intValue() && D <= pciRange.get(1).intValue();
    }
}
