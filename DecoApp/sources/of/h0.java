package of;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.cloud.c;
import com.tplink.cloud.define.CloudException;
import com.tplink.cloud.define.EnumAccountStatus;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.cloud.m;
import com.tplink.tpm5.base.g;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.a;
import io.reactivex.disposables.b;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;

public class h0 extends g {

    /* renamed from: b  reason: collision with root package name */
    private final TCAccountRepository f67456b = ((TCAccountRepository) c.c(AppCloudNetworkService.o()).a(TCAccountRepository.class));

    /* renamed from: c  reason: collision with root package name */
    private final f0<Integer> f67457c = new f0<>();

    /* renamed from: d  reason: collision with root package name */
    private final f0<Integer> f67458d = new f0<>();

    public h0(@NotNull @NonNull Application application, m0 m0Var) {
        super(application, m0Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(b bVar) throws Exception {
        this.f67457c.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B() throws Exception {
        this.f67457c.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            this.f67457c.n(Integer.valueOf(((CloudException) th2).getErrCode()));
        } else {
            this.f67457c.n(-1);
        }
    }

    private String n() {
        String f12 = this.f67456b.f1();
        return xd.b.i(f12) ? ExtensionsKt.m(getApplication()) : f12;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(b bVar) throws Exception {
        this.f67458d.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(Integer num) throws Exception {
        int i10;
        int intValue = num.intValue();
        if (intValue != 0) {
            i10 = -20623;
            if (!(intValue == 1 || intValue == 2 || intValue != 3)) {
                i10 = -20602;
            }
        } else {
            i10 = -20600;
        }
        this.f67458d.n(Integer.valueOf(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(Throwable th2) throws Exception {
        this.f67458d.n(-1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(b bVar) throws Exception {
        this.f67457c.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x() throws Exception {
        this.f67457c.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            this.f67457c.n(Integer.valueOf(((CloudException) th2).getErrCode()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ io.reactivex.g z(String str, String str2, boolean z10, Integer num) throws Exception {
        if (num.intValue() == EnumAccountStatus.ACCOUNT_STATUS_NORMAL.getValue() || num.intValue() == EnumAccountStatus.ACCOUNT_STATUS_LOCKED.getValue()) {
            return a.T(new CloudException(-20623, ""));
        }
        if (num.intValue() == EnumAccountStatus.ACCOUNT_STATUS_UNACTIVATED.getValue()) {
            return a.T(new CloudException(-20602, ""));
        }
        return this.f67456b.D1(str, str2, xd.b.f(str), m.a(Locale.getDefault()), n(), z10);
    }

    public void D(String str) {
        this.f67456b.s(str, m.a(Locale.getDefault())).R(new x(this)).N0(io.reactivex.schedulers.b.d()).L0(new y(this), new z(this));
    }

    public void E(String str) {
        this.f67456b.O1(str);
    }

    public void F(String str, String str2, boolean z10) {
        this.f67456b.K(str, n()).flatMapCompletable(new a0(this, str, str2, z10)).N0(io.reactivex.schedulers.b.d()).R(new b0(this)).L0(new c0(this), new d0(this));
    }

    public void l(String str, String str2) {
        this.f67456b.K(str, str2).subscribeOn(io.reactivex.schedulers.b.d()).doOnSubscribe(new e0(this)).subscribe(new f0(this), new g0(this));
    }

    public LiveData<Integer> m() {
        return this.f67458d;
    }

    public String o() {
        RegionCode fromSymbol = RegionCode.fromSymbol(this.f67456b.f1());
        if (fromSymbol == null) {
            fromSymbol = RegionCode.getRegion(getApplication());
        }
        return fromSymbol == null ? ExtensionsKt.m(getApplication()) : fromSymbol.getRegionCode();
    }

    public LiveData<Integer> p() {
        return this.f67457c;
    }

    public boolean q() {
        RegionCode fromSymbol = RegionCode.fromSymbol(this.f67456b.f1());
        if (fromSymbol == null) {
            fromSymbol = RegionCode.getRegion(getApplication());
        }
        return fromSymbol == null ? ExtensionsKt.J(getApplication(), RegionCode.BR) : RegionCode.BR.getRegionCode().equals(fromSymbol.getRegionCode());
    }

    public boolean r() {
        String n10 = n();
        RegionCode fromSymbol = RegionCode.fromSymbol(n10);
        return (fromSymbol != null && fromSymbol.isEu() && !RegionCode.GB.getRegionCode().equals(n10)) || RegionCode.KR.getRegionCode().equals(n10);
    }

    public boolean s() {
        RegionCode fromSymbol = RegionCode.fromSymbol(this.f67456b.f1());
        if (fromSymbol == null) {
            fromSymbol = RegionCode.getRegion(getApplication());
        }
        return fromSymbol == null ? ExtensionsKt.H(getApplication()) : RegionCode.SG.getRegionCode().equals(fromSymbol.getRegionCode());
    }
}
