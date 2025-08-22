package com.tplink.tpm5.component.account.iac;

import android.app.Activity;
import android.app.Application;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.cloud.c;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.CanaryUserInfo;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.CanaryUserStatus;
import com.tplink.libtpinappmessaging.core.h;
import com.tplink.libtpinappmessaging.model.d;
import com.tplink.libtpinappmessaging.model.f;
import com.tplink.libtpnetwork.cloud.basic.bean.UnsubscribeMsgBean;
import com.tplink.libtpnetwork.cloud.basic.repository.TCMessagePushRepository;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.parentalcontrol.avira.onthego.repository.NbuKidShieldCloudRepository;
import dd.m;
import dd.n;
import io.reactivex.q;
import io.reactivex.z;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import mb.d;

public class g {

    /* renamed from: a  reason: collision with root package name */
    private static final int f58514a = 100;

    /* renamed from: b  reason: collision with root package name */
    private static final int f58515b = 200;

    /* renamed from: c  reason: collision with root package name */
    private static final int f58516c = 80;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f58517d = false;

    /* renamed from: e  reason: collision with root package name */
    private static String f58518e;

    class a implements m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f58519a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f58520b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ b f58521c;

        a(boolean z10, String str, b bVar) {
            this.f58519a = z10;
            this.f58520b = str;
            this.f58521c = bVar;
        }

        public void a(String str, String str2) {
            p.t().t0(this.f58519a, str, str2, this.f58520b);
            b bVar = this.f58521c;
            if (bVar != null) {
                bVar.a(false);
            }
        }

        public void b(String str, String str2, int i10, String str3, @Nullable Set<String> set, @Nullable String str4) {
            p.t().k1(this.f58519a, str, str2, this.f58520b, i10 == 0 ? null : Integer.valueOf(i10), str3, set, str4);
            b bVar = this.f58521c;
            if (bVar != null) {
                bVar.a(true);
            }
        }
    }

    @FunctionalInterface
    public interface b {
        void a(boolean z10);
    }

    private g() {
    }

    public static void A(boolean z10, String str, @Nullable b bVar) {
        h.b0().h(new a(z10, str, bVar));
    }

    public static void B(float f10) {
        int i10 = (int) (f10 * 100.0f);
        if (i10 < 80) {
            i10 = 80;
        }
        if (i10 > 200) {
            i10 = 200;
        }
        h.b0().v(i10);
    }

    public static void C(Activity activity, n nVar) {
        if (f58517d) {
            h.b0().A(nVar);
            h.b0().m(activity);
        } else if (nVar != null) {
            nVar.onFinish();
        }
    }

    public static void D(String str) {
        if (f58517d) {
            h.b0().k(str);
        }
    }

    public static void E() {
        if (f58517d && f58518e != null) {
            h.b0().I(f58518e);
            f58518e = null;
        }
    }

    public static void F(String str) {
        if (f58517d && str != null) {
            h.b0().I(str);
        }
    }

    public static void G(String str) {
        if (f58517d) {
            h.b0().J(str);
        }
    }

    public static void H(String str) {
        if (f58517d) {
            h.b0().s(str);
        }
    }

    public static void I(d dVar) {
        if (f58517d) {
            h.b0().F(dVar);
        }
    }

    public static void f() {
        h.b0().z(new e());
    }

    public static void g() {
        if (f58517d) {
            h.b0().clear();
        }
    }

    public static void h(com.tplink.apps.data.parentalcontrols.onthego.model.a aVar) {
        ((NbuKidShieldCloudRepository) c.a(AppCloudNetworkService.o(), NbuKidShieldCloudRepository.class)).e3(Boolean.TRUE);
    }

    public static z<CanaryUserStatus> i(String str) {
        return h.b0().K(str);
    }

    public static void j() {
        if (f58517d) {
            h.b0().b();
        }
    }

    public static void k(Application application) {
        h.b0().q(new d.b().d(application).b(AppEnvironment.DIST).k(AppCloudNetworkService.o()).f(true).c("deco").g(new b()).a());
        f();
        f58517d = true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Boolean l(UnsubscribeMsgBean unsubscribeMsgBean) throws Exception {
        return Boolean.valueOf(unsubscribeMsgBean.getMsgTypes() == null || unsubscribeMsgBean.getMsgTypes().isEmpty());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean m(f fVar) {
        mb.d o10 = AppCloudNetworkService.o();
        if (fVar == null) {
            return false;
        }
        q<R> x02 = ((TCMessagePushRepository) c.a(o10, TCMessagePushRepository.class)).y3().x0(new f());
        Boolean bool = Boolean.FALSE;
        return ((Boolean) x02.X0(bool).j(bool)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void o(NbuKidShieldCloudRepository nbuKidShieldCloudRepository, String str, CanaryUserStatus canaryUserStatus) throws Exception {
        List<CanaryUserInfo> result;
        if (canaryUserStatus == null || (result = canaryUserStatus.getResult()) == null || result.isEmpty()) {
            nbuKidShieldCloudRepository.e3(Boolean.FALSE);
            return;
        }
        for (CanaryUserInfo next : result) {
            if (str.equals(next.getServiceId())) {
                nbuKidShieldCloudRepository.e3(Boolean.valueOf(next.isCanaryUser()));
                return;
            }
        }
    }

    public static boolean q() {
        return h.b0().c();
    }

    public static void r() {
        if (f58517d) {
            h.b0().B();
        }
    }

    private static void s(NbuKidShieldCloudRepository nbuKidShieldCloudRepository, String str) {
        h.b0().x(Collections.singletonList(str)).doOnNext(new c(nbuKidShieldCloudRepository, str)).doOnError(new d(nbuKidShieldCloudRepository)).subscribe();
    }

    public static void t(String str) {
        if (f58517d) {
            h.b0().a(str);
        }
    }

    public static void u(boolean z10) {
        h.b0().o(z10);
    }

    public static void v(int i10) {
        h.b0().l(i10);
    }

    public static void w(ViewGroup viewGroup, dd.c cVar) {
        h.b0().i(viewGroup, cVar);
    }

    public static void x(dd.b bVar, long j10, int i10) {
        h.b0().u(bVar, j10, i10);
    }

    public static void y(String str) {
        h.b0().t(str);
    }

    public static void z(String str) {
        f58518e = str;
    }
}
