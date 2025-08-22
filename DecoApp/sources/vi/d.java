package vi;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.DndBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.p;
import io.reactivex.disposables.b;
import org.jetbrains.annotations.NotNull;

public class d extends h {

    /* renamed from: e  reason: collision with root package name */
    private final p f87475e = ((p) t.a(this.f60585c, p.class));

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f87476f = new SingleLiveEvent2<>();

    public d(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(b bVar) throws Exception {
        this.f87476f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l() throws Exception {
        this.f87476f.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(Throwable th2) throws Exception {
        this.f87476f.n(1);
    }

    public LiveData<k<DndBean>> f() {
        return this.f87475e.G();
    }

    public LiveData<Integer> g() {
        return this.f87476f;
    }

    public void h() {
        this.f87475e.H().subscribe();
    }

    public boolean i(boolean z10, byte b10, byte b11, boolean z11, int i10, int i11, boolean z12, int i12, int i13) {
        k f10 = f().f();
        DndBean dndBean = f10 != null ? (DndBean) f10.c() : null;
        if (dndBean == null) {
            return z10;
        }
        if (dndBean.isEnable() != z10) {
            return true;
        }
        if (!dndBean.isEnable() && !z10) {
            return false;
        }
        if (dndBean.getWeekdays() == null || dndBean.getWeekdays().byteValue() != b10 || dndBean.getWeekends() == null || dndBean.getWeekends().byteValue() != b11 || dndBean.getWeekdayEnable() == null || dndBean.getWeekdayEnable().booleanValue() != z11 || ((dndBean.getWeekdayEnable().booleanValue() && z11 && (dndBean.getWeekdayTimeBegin() == null || dndBean.getWeekdayTimeBegin().intValue() != i10 || dndBean.getWeekdayTimeEnd() == null || dndBean.getWeekdayTimeEnd().intValue() != i11)) || dndBean.getWeekendEnable() == null || dndBean.getWeekendEnable().booleanValue() != z12)) {
            return true;
        }
        if (!dndBean.getWeekendEnable().booleanValue() || !z12) {
            return false;
        }
        return dndBean.getWeekendTimeBegin() == null || dndBean.getWeekendTimeBegin().intValue() != i12 || dndBean.getWeekendTimeEnd() == null || dndBean.getWeekendTimeEnd().intValue() != i13;
    }

    public boolean j() {
        return this.f60585c.p8();
    }

    public void n(DndBean dndBean) {
        this.f87475e.l0(dndBean).R(new a(this)).L0(new b(this), new c(this));
    }
}
