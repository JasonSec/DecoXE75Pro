package com.tplink.apps.feature.smart.smartaction.shortcut.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutHistoryBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutHistoryListBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutListBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSceneBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSetBean;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.smart.management.scaffold.viewmodel.b0;
import com.tplink.apps.feature.smart.smartaction.shortcut.view.SmartShortcutSettingFragment;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import p6.b;

@HiltViewModel
public class SmartShortcutViewModel extends BaseSavedStateViewModel {

    /* renamed from: p  reason: collision with root package name */
    private static final int f42793p = 25;

    /* renamed from: c  reason: collision with root package name */
    private int f42794c = -1;

    /* renamed from: d  reason: collision with root package name */
    private final d0<List<ShortcutSceneBean>> f42795d;

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent2<ShortcutSetBean> f42796e;

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f42797f;

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent2<ShortcutHistoryListBean> f42798g;

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f42799h;

    /* renamed from: i  reason: collision with root package name */
    public final SingleLiveEvent2<Boolean> f42800i;

    /* renamed from: j  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f42801j;

    /* renamed from: k  reason: collision with root package name */
    private b f42802k;

    /* renamed from: l  reason: collision with root package name */
    private k5.b f42803l;

    /* renamed from: m  reason: collision with root package name */
    private ShortcutSceneBean f42804m;

    /* renamed from: n  reason: collision with root package name */
    private final ShortcutSceneBean f42805n;

    /* renamed from: o  reason: collision with root package name */
    private final List<ShortcutActionBean> f42806o;

    @Inject
    public SmartShortcutViewModel(m0 m0Var, b bVar, k5.b bVar2) {
        super(m0Var);
        d0<List<ShortcutSceneBean>> d0Var = new d0<>();
        this.f42795d = d0Var;
        this.f42796e = new SingleLiveEvent2<>();
        this.f42797f = new SingleLiveEvent2<>();
        this.f42798g = new SingleLiveEvent2<>();
        this.f42799h = new SingleLiveEvent2<>();
        this.f42800i = new SingleLiveEvent2<>();
        this.f42801j = new SingleLiveEvent2<>();
        this.f42804m = new ShortcutSceneBean();
        this.f42805n = new ShortcutSceneBean();
        this.f42806o = new ArrayList();
        this.f42802k = bVar;
        this.f42803l = bVar2;
        d0Var.r(bVar.a(), new j(this, bVar));
    }

    private boolean I(List<ShortcutActionBean> list, List<ShortcutActionBean> list2) {
        ArrayList arrayList = new ArrayList();
        for (ShortcutActionBean action_id : list) {
            arrayList.add(action_id.getAction_id());
        }
        for (ShortcutActionBean action_id2 : list2) {
            if (!arrayList.contains(action_id2.getAction_id())) {
                return false;
            }
        }
        return true;
    }

    private boolean J(ShortcutActionBean shortcutActionBean) {
        for (ShortcutActionBean action_id : this.f42806o) {
            if (action_id.getAction_id().equals(shortcutActionBean.getAction_id())) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        this.f42798g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(ShortcutListBean shortcutListBean) throws Exception {
        if (shortcutListBean.getSceneCountMax() > 0) {
            this.f42794c = shortcutListBean.getSceneCountMax();
        }
        this.f42795d.n(shortcutListBean.getSceneList());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(Throwable th2) throws Exception {
        this.f42795d.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(b bVar, Boolean bool) {
        this.f42795d.n(bVar.h());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R() throws Exception {
        this.f42799h.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(Throwable th2) throws Exception {
        this.f42799h.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T() throws Exception {
        this.f42797f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(Throwable th2) throws Exception {
        this.f42797f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(Throwable th2) throws Exception {
        this.f42796e.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W(Throwable th2) throws Exception {
        this.f42801j.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X(ShortcutSceneBean shortcutSceneBean) throws Exception {
        this.f42801j.n(Boolean.TRUE);
        B();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y() throws Exception {
        this.f42805n.setScene_name(this.f42804m.getScene_name());
        this.f42805n.setAvatar(this.f42804m.getAvatar());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z() throws Exception {
        this.f42801j.n(Boolean.TRUE);
        B();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0(Throwable th2) throws Exception {
        this.f42801j.n(Boolean.FALSE);
    }

    private void k0() {
        ArrayList<ShortcutActionBean> arrayList = new ArrayList<>();
        ArrayList<ShortcutActionBean> arrayList2 = new ArrayList<>();
        for (ShortcutActionBean next : this.f42804m.getAction_list()) {
            next.setScene_id(this.f42804m.getScene_id());
            if (next.getAction_id() != null && !J(next)) {
                arrayList.add(next);
            } else if (next.getAction_id() == null) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (!this.f42805n.getScene_name().equals(this.f42804m.getScene_name()) || !this.f42805n.getAvatar().equals(this.f42804m.getAvatar())) {
            arrayList3.add(this.f42802k.b(this.f42804m).M(new c(this)).d1());
        }
        if (!this.f42806o.isEmpty()) {
            if (I(this.f42806o, this.f42805n.getAction_list()) && arrayList2.size() >= 1) {
                arrayList3.add(this.f42802k.l((ShortcutActionBean) arrayList2.get(0)));
                arrayList2.remove(0);
            }
            arrayList3.add(this.f42802k.i(this.f42804m.getScene_id(), this.f42806o).d1());
        }
        if (!arrayList.isEmpty()) {
            for (ShortcutActionBean f10 : arrayList) {
                arrayList3.add(this.f42802k.f(f10).d1());
            }
        }
        if (!arrayList2.isEmpty()) {
            for (ShortcutActionBean l10 : arrayList2) {
                arrayList3.add(this.f42802k.l(l10));
            }
        }
        z.concat(arrayList3).doOnComplete(new d(this)).doOnError(new e(this)).subscribe();
    }

    public LiveData<ShortcutHistoryListBean> A() {
        return this.f42798g;
    }

    public void B() {
        this.f42802k.c().doOnNext(new m(this)).doOnError(new n(this)).subscribe();
    }

    public LiveData<List<ShortcutSceneBean>> C() {
        return this.f42795d;
    }

    public ShortcutSceneBean D() {
        return this.f42805n;
    }

    public LiveData<Boolean> E() {
        return this.f42799h;
    }

    public LiveData<Boolean> F() {
        return this.f42797f;
    }

    public LiveData<ShortcutSetBean> G() {
        return this.f42796e;
    }

    public ShortcutSceneBean H() {
        return this.f42804m;
    }

    public boolean K() {
        if (this.f42805n.getScene_name().equals(this.f42804m.getScene_name()) && this.f42805n.getAvatar().equals(this.f42804m.getAvatar()) && this.f42806o.isEmpty()) {
            return this.f42804m.getAction_list() != null && !this.f42804m.getAction_list().isEmpty();
        }
        return true;
    }

    public boolean L() {
        return this.f42803l.J();
    }

    public boolean M() {
        return x().size() >= w();
    }

    public void b0(boolean z10, List<ShortcutHistoryBean> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f42802k.d(z10, list).L0(new a(this), new g(this));
    }

    public void c0(List<String> list) {
        this.f42802k.k(list).L0(new h(this), new i(this));
    }

    public void d0() {
        this.f42800i.n(Boolean.TRUE);
    }

    public void e0(String str) {
        z<ShortcutSetBean> e10 = this.f42802k.e(str);
        SingleLiveEvent2<ShortcutSetBean> singleLiveEvent2 = this.f42796e;
        Objects.requireNonNull(singleLiveEvent2);
        e10.doOnNext(new b0(singleLiveEvent2)).doOnError(new f(this)).subscribe();
    }

    public void f0(ShortcutSceneBean shortcutSceneBean) {
        if (shortcutSceneBean != null) {
            if (shortcutSceneBean.getScene_name() == null) {
                shortcutSceneBean.setScene_name("");
            }
            if (shortcutSceneBean.getAvatar() == null) {
                shortcutSceneBean.setAvatar(EnumSceneAvatar.DEFAULT);
            }
        }
        this.f42805n.merge(shortcutSceneBean);
        this.f42804m.merge(shortcutSceneBean);
        this.f42804m.setAction_list(new ArrayList());
    }

    public void g0(List<ShortcutActionBean> list) {
        this.f42806o.clear();
        this.f42806o.addAll(list);
    }

    public void h0(List<ShortcutActionBean> list) {
        this.f42804m.setAction_list(list);
    }

    public void i0(ShortcutSceneBean shortcutSceneBean) {
        this.f42804m.setScene_name(shortcutSceneBean.getScene_name());
        this.f42804m.setAvatar(shortcutSceneBean.getAvatar());
    }

    public void j0(String str) {
        if (SmartShortcutSettingFragment.G5.equals(str)) {
            this.f42802k.j(this.f42804m).doOnNext(new k(this)).doOnError(new l(this)).subscribe();
        } else {
            k0();
        }
    }

    public LiveData<Boolean> u() {
        return this.f42801j;
    }

    public LiveData<Boolean> v() {
        return this.f42800i;
    }

    public int w() {
        int i10 = this.f42794c;
        if (i10 > 0) {
            return i10;
        }
        return 25;
    }

    public List<ShortcutSceneBean> x() {
        return this.f42802k.h();
    }

    public void y() {
        z<ShortcutHistoryListBean> m10 = this.f42802k.m();
        SingleLiveEvent2<ShortcutHistoryListBean> singleLiveEvent2 = this.f42798g;
        Objects.requireNonNull(singleLiveEvent2);
        m10.doOnNext(new o(singleLiveEvent2)).doOnError(new b(this)).subscribe();
    }

    public List<ShortcutHistoryBean> z() {
        return this.f42802k.g();
    }
}
