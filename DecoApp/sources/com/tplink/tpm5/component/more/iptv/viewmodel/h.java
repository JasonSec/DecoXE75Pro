package com.tplink.tpm5.component.more.iptv.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.iptv.repository.bo.EnumIPTVMode;
import com.tplink.tpm5.component.more.iptv.repository.bo.EnumIPTVType;
import com.tplink.tpm5.component.more.iptv.repository.bo.IPTVBean;
import com.tplink.tpm5.component.more.iptv.repository.c;
import com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class h extends com.tplink.tpm5.component.core.h {

    /* renamed from: e  reason: collision with root package name */
    private final c f63557e = ((c) t.a(this.f60585c, c.class));

    /* renamed from: f  reason: collision with root package name */
    private IPTVBean f63558f;

    /* renamed from: g  reason: collision with root package name */
    private final f0<Integer> f63559g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private boolean f63560h = false;

    public class a {

        /* renamed from: a  reason: collision with root package name */
        private final EnumIPTVType f63561a;

        /* renamed from: b  reason: collision with root package name */
        private final EnumIPTVMode f63562b;

        /* renamed from: c  reason: collision with root package name */
        private Integer f63563c;

        /* renamed from: d  reason: collision with root package name */
        private Integer f63564d;

        a(EnumIPTVType enumIPTVType, EnumIPTVMode enumIPTVMode) {
            this.f63561a = enumIPTVType;
            this.f63562b = enumIPTVMode;
        }

        public Integer a() {
            return this.f63563c;
        }

        public Integer b() {
            return this.f63564d;
        }

        public String c() {
            Application application;
            int i10;
            if (this.f63561a == EnumIPTVType.BRIDGE) {
                application = h.this.getApplication();
                i10 = R.string.advanced_bridge_ipv6;
            } else {
                EnumIPTVMode enumIPTVMode = this.f63562b;
                if (enumIPTVMode != null && enumIPTVMode != EnumIPTVMode.CUSTOM) {
                    return enumIPTVMode.getMode();
                }
                application = h.this.getApplication();
                i10 = R.string.location_custom;
            }
            return application.getString(i10);
        }

        public EnumIPTVMode d() {
            return this.f63562b;
        }

        public EnumIPTVType e() {
            return this.f63561a;
        }

        public void f(int i10) {
            this.f63563c = Integer.valueOf(i10);
        }

        public void g(int i10) {
            this.f63564d = Integer.valueOf(i10);
        }
    }

    public h(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ IPTVBean A(k kVar) {
        IPTVBean iPTVBean = kVar == null ? null : (IPTVBean) kVar.c();
        if (iPTVBean != null) {
            o(iPTVBean);
        }
        return iPTVBean;
    }

    /* access modifiers changed from: private */
    public void o(IPTVBean iPTVBean) {
        if (!this.f63560h) {
            this.f63558f = iPTVBean;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(b bVar) throws Exception {
        this.f63559g.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(EnumIPTVType enumIPTVType) throws Exception {
        this.f63559g.n(0);
        if (this.f60585c.I8() && enumIPTVType == EnumIPTVType.BRIDGE) {
            ((com.tplink.tpm5.component.more.vlan.repository.k) t.a(this.f60585c, com.tplink.tpm5.component.more.vlan.repository.k.class)).t();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f63559g.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f63559g.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(b bVar) throws Exception {
        this.f63560h = false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z() throws Exception {
        this.f63560h = true;
    }

    public void j(boolean z10, EnumIPTVType enumIPTVType, EnumIPTVMode enumIPTVMode, Integer num, Integer num2) {
        this.f63557e.g(z10, enumIPTVType, enumIPTVMode, num, num2).R(new e(this)).L0(new f(this, enumIPTVType), new g(this));
    }

    public void k() {
        this.f63557e.i().doOnSubscribe(new a(this)).doFinally(new b(this)).subscribe(new c(this));
    }

    public LiveData<Integer> l() {
        return this.f63559g;
    }

    public LiveData<IPTVBean> m() {
        return r0.b(this.f63557e.j(), new d(this));
    }

    public List<a> n() {
        ArrayList arrayList = new ArrayList();
        for (EnumIPTVMode enumIPTVMode : EnumIPTVMode.values()) {
            if (enumIPTVMode != EnumIPTVMode.CUSTOM) {
                arrayList.add(new a(EnumIPTVType.NORMAL, enumIPTVMode));
            }
        }
        if (this.f60585c.U4(2)) {
            arrayList.add(new a(EnumIPTVType.BRIDGE, (EnumIPTVMode) null));
            arrayList.add(new a(EnumIPTVType.NORMAL, EnumIPTVMode.CUSTOM));
        }
        return arrayList;
    }

    public boolean p() {
        return this.f60585c.G();
    }

    public boolean q() {
        return this.f60585c.S4();
    }

    public boolean r(EnumIPTVType enumIPTVType) {
        if (!this.f60585c.U4(2) || !this.f60585c.I8() || enumIPTVType != EnumIPTVType.BRIDGE) {
            return false;
        }
        VlanBean B = ((com.tplink.tpm5.component.more.vlan.repository.k) t.a(this.f60585c, com.tplink.tpm5.component.more.vlan.repository.k.class)).B();
        return B == null || B.getEnable().booleanValue();
    }

    public boolean s() {
        return this.f60585c.I8();
    }

    public boolean t() {
        return this.f60585c.P();
    }

    public boolean u(boolean z10, a aVar) {
        EnumIPTVType enumIPTVType;
        EnumIPTVMode enumIPTVMode;
        if (z10) {
            this.f63560h = true;
        }
        if (aVar != null) {
            enumIPTVType = aVar.e();
            enumIPTVMode = aVar.d();
        } else {
            enumIPTVType = null;
            enumIPTVMode = null;
        }
        if (this.f63560h) {
            IPTVBean iPTVBean = this.f63558f;
            if (iPTVBean != null) {
                if (iPTVBean.isEnable() != (aVar == null)) {
                    if ((this.f63558f.isEnable() && this.f63558f.getType() != null && this.f63558f.getType() != enumIPTVType) || EnumIPTVMode.fromIPTVBean(this.f63558f) != enumIPTVMode) {
                        return true;
                    }
                    EnumIPTVMode fromIPTVBean = EnumIPTVMode.fromIPTVBean(this.f63558f);
                    EnumIPTVMode enumIPTVMode2 = EnumIPTVMode.CUSTOM;
                    if (fromIPTVBean == enumIPTVMode2 && enumIPTVMode == enumIPTVMode2) {
                        if (!this.f63558f.getVlanId().equals(aVar.a())) {
                            return true;
                        }
                        return !this.f63558f.getVlanPriority().equals(aVar.b());
                    }
                }
            }
            return true;
        }
        return false;
    }
}
