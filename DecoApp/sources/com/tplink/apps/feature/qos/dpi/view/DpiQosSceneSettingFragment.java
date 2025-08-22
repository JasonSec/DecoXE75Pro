package com.tplink.apps.feature.qos.dpi.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import androidx.navigation.fragment.f;
import androidx.recyclerview.widget.n;
import com.tplink.apps.data.qos.dpi.model.d;
import com.tplink.apps.data.qos.dpi.model.e;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.qos.dpi.adapter.DpiQosSceneModifyAdapter;
import com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.util.accessibility.g;
import gm.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k8.s;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b6\u00107J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0002J$\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014J\u0012\u0010\u0019\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014J\b\u0010\u001b\u001a\u00020\u001aH\u0014R\u001b\u0010!\u001a\u00020\u001c8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0002¢\u0006\f\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010*R\u001b\u0010.\u001a\u00020'8BX\u0002¢\u0006\f\n\u0004\b,\u0010\u001e\u001a\u0004\b-\u0010*R$\u00103\u001a\u0012\u0012\u0004\u0012\u00020\r0/j\b\u0012\u0004\u0012\u00020\r`08\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102R$\u00105\u001a\u0012\u0012\u0004\u0012\u00020\r0/j\b\u0012\u0004\u0012\u00020\r`08\u0002X\u0004¢\u0006\u0006\n\u0004\b4\u00102¨\u00068"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosSceneSettingFragment;", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment;", "Lk8/s;", "Lkotlin/d1;", "U1", "V1", "c2", "Z1", "a2", "", "content", "Y1", "", "Lcom/tplink/apps/feature/qos/dpi/bean/SceneModeAdapterInfo;", "S1", "Lcom/tplink/apps/data/qos/dpi/model/d;", "T1", "N1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "M1", "l1", "", "Q0", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "o", "Lkotlin/p;", "O1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "mAppViewModel", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "p", "P1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "mCreateViewModel", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosSceneModifyAdapter;", "q", "Q1", "()Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosSceneModifyAdapter;", "mSelectedSceneAdapter", "r", "R1", "mUnselectedSceneAdapter", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "s", "Ljava/util/ArrayList;", "mSelectedSceneList", "t", "mUnselectedSceneList", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosSceneSettingFragment extends DpiQosBaseFragment<s> {

    /* renamed from: u  reason: collision with root package name */
    private static c f38526u;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f38527o = FragmentViewModelLazyKt.h(this, n0.d(DpiQosAppViewModel.class), new DpiQosSceneSettingFragment$special$$inlined$activityViewModels$default$1(this), new DpiQosSceneSettingFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new DpiQosSceneSettingFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f38528p = r.a(new DpiQosSceneSettingFragment$mCreateViewModel$2(this));
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final p f38529q = r.a(DpiQosSceneSettingFragment$mSelectedSceneAdapter$2.f38535a);
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final p f38530r = r.a(DpiQosSceneSettingFragment$mUnselectedSceneAdapter$2.f38536a);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public final ArrayList<SceneModeAdapterInfo> f38531s = new ArrayList<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public final ArrayList<SceneModeAdapterInfo> f38532t = new ArrayList<>();

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\b"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosSceneSettingFragment$a", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosSceneModifyAdapter$a;", "Lcom/tplink/apps/feature/qos/dpi/bean/SceneModeAdapterInfo;", "scene", "", "a", "Lkotlin/d1;", "b", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements DpiQosSceneModifyAdapter.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosSceneSettingFragment f38533a;

        a(DpiQosSceneSettingFragment dpiQosSceneSettingFragment) {
            this.f38533a = dpiQosSceneSettingFragment;
        }

        public boolean a(@NotNull SceneModeAdapterInfo sceneModeAdapterInfo) {
            f0.p(sceneModeAdapterInfo, "scene");
            this.f38533a.f38531s.remove(sceneModeAdapterInfo);
            this.f38533a.f38532t.add(sceneModeAdapterInfo);
            this.f38533a.R1().i(sceneModeAdapterInfo);
            this.f38533a.c2();
            this.f38533a.P1().Q(sceneModeAdapterInfo);
            return true;
        }

        public void b() {
            this.f38533a.N1();
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\b"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosSceneSettingFragment$b", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosSceneModifyAdapter$a;", "Lcom/tplink/apps/feature/qos/dpi/bean/SceneModeAdapterInfo;", "scene", "", "a", "Lkotlin/d1;", "b", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements DpiQosSceneModifyAdapter.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosSceneSettingFragment f38534a;

        b(DpiQosSceneSettingFragment dpiQosSceneSettingFragment) {
            this.f38534a = dpiQosSceneSettingFragment;
        }

        public boolean a(@NotNull SceneModeAdapterInfo sceneModeAdapterInfo) {
            f0.p(sceneModeAdapterInfo, "scene");
            if (this.f38534a.f38531s.size() >= this.f38534a.t1().S()) {
                this.f38534a.a2();
                return false;
            }
            this.f38534a.f38532t.remove(sceneModeAdapterInfo);
            this.f38534a.f38531s.add(sceneModeAdapterInfo);
            this.f38534a.Q1().i(sceneModeAdapterInfo);
            this.f38534a.c2();
            this.f38534a.P1().P(sceneModeAdapterInfo);
            return true;
        }

        public void b() {
            this.f38534a.N1();
        }
    }

    /* access modifiers changed from: private */
    public final void N1() {
        P1().x0(Q0());
    }

    private final DpiQosAppViewModel O1() {
        return (DpiQosAppViewModel) this.f38527o.getValue();
    }

    /* access modifiers changed from: private */
    public final DpiQosCreateViewModel P1() {
        return (DpiQosCreateViewModel) this.f38528p.getValue();
    }

    /* access modifiers changed from: private */
    public final DpiQosSceneModifyAdapter Q1() {
        return (DpiQosSceneModifyAdapter) this.f38529q.getValue();
    }

    /* access modifiers changed from: private */
    public final DpiQosSceneModifyAdapter R1() {
        return (DpiQosSceneModifyAdapter) this.f38530r.getValue();
    }

    private final List<SceneModeAdapterInfo> S1() {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        List<com.tplink.apps.data.qos.dpi.model.c> l52 = CollectionsKt___CollectionsKt.l5(new ArrayList(t1().e0()));
        arrayList.addAll(P1().g0());
        for (com.tplink.apps.data.qos.dpi.model.c cVar : l52) {
            List<String> v10 = cVar.v();
            List<String> u10 = cVar.u();
            String x10 = cVar.x();
            String str3 = x10 == null ? "" : x10;
            String y10 = cVar.y();
            String w10 = cVar.w();
            if (f0.g(cVar.y(), "custom")) {
                str2 = cVar.getName();
                if (str2 == null) {
                    str = "";
                    Boolean A = cVar.A();
                    Boolean bool = Boolean.TRUE;
                    boolean g10 = f0.g(A, bool);
                    boolean g11 = f0.g(cVar.D(), bool);
                    boolean g12 = f0.g(cVar.C(), bool);
                    int E = O1().E(cVar);
                    SceneModeAdapterInfo sceneModeAdapterInfo = r3;
                    SceneModeAdapterInfo sceneModeAdapterInfo2 = new SceneModeAdapterInfo(str3, y10, w10, str, g10, g11, g12, E, v10, u10, O1().H(v10, u10), (String) null, 2048, (u) null);
                    arrayList.add(sceneModeAdapterInfo);
                }
            } else {
                str2 = getString(com.tplink.apps.feature.qos.dpi.bean.a.c(cVar.y()));
                f0.o(str2, "getString(sceneInfo.mode.getDefaultSceneName())");
            }
            str = str2;
            Boolean A2 = cVar.A();
            Boolean bool2 = Boolean.TRUE;
            boolean g102 = f0.g(A2, bool2);
            boolean g112 = f0.g(cVar.D(), bool2);
            boolean g122 = f0.g(cVar.C(), bool2);
            int E2 = O1().E(cVar);
            SceneModeAdapterInfo sceneModeAdapterInfo3 = sceneModeAdapterInfo2;
            SceneModeAdapterInfo sceneModeAdapterInfo22 = new SceneModeAdapterInfo(str3, y10, w10, str, g102, g112, g122, E2, v10, u10, O1().H(v10, u10), (String) null, 2048, (u) null);
            arrayList.add(sceneModeAdapterInfo3);
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public final d T1() {
        d dVar = new d(true, (Integer) null, (Integer) null, (List) null, 14, (u) null);
        ArrayList arrayList = new ArrayList();
        Iterator<SceneModeAdapterInfo> it2 = Q1().e().iterator();
        int i10 = 0;
        while (true) {
            boolean z10 = true;
            if (!it2.hasNext()) {
                break;
            }
            i10++;
            SceneModeAdapterInfo next = it2.next();
            String id2 = next.getId();
            if (id2.length() != 0) {
                z10 = false;
            }
            arrayList.add(new com.tplink.apps.data.qos.dpi.model.c(z10 ? null : id2, Boolean.TRUE, next.getSceneName(), next.getSceneMode(), (Boolean) null, Integer.valueOf(i10), next.getSceneIconTag(), Boolean.valueOf(next.isAllAppApply()), next.getCategoryList(), next.getAppList(), (e) null, 1040, (u) null));
        }
        for (SceneModeAdapterInfo next2 : R1().e()) {
            String id3 = next2.getId();
            arrayList.add(new com.tplink.apps.data.qos.dpi.model.c(id3.length() == 0 ? null : id3, Boolean.FALSE, next2.getSceneName(), next2.getSceneMode(), (Boolean) null, (Integer) null, next2.getSceneIconTag(), Boolean.valueOf(next2.isAllAppApply()), next2.getCategoryList(), next2.getAppList(), (e) null, 1040, (u) null));
        }
        dVar.b(arrayList);
        return dVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:71:0x0182  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void U1() {
        /*
            r8 = this;
            java.util.List r0 = r8.S1()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r2 = r0.iterator()
        L_0x000f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0026
            java.lang.Object r3 = r2.next()
            r4 = r3
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r4 = (com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo) r4
            boolean r4 = r4.isSelected()
            if (r4 == 0) goto L_0x000f
            r1.add(r3)
            goto L_0x000f
        L_0x0026:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L_0x002f:
            boolean r3 = r1.hasNext()
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L_0x0061
            java.lang.Object r3 = r1.next()
            r6 = r3
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r6 = (com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo) r6
            com.tplink.apps.feature.qos.dpi.adapter.DpiQosSceneModifyAdapter r7 = r8.Q1()
            java.util.List r7 = r7.e()
            boolean r7 = r7.contains(r6)
            if (r7 != 0) goto L_0x005a
            com.tplink.apps.feature.qos.dpi.adapter.DpiQosSceneModifyAdapter r7 = r8.R1()
            java.util.List r7 = r7.e()
            boolean r6 = r7.contains(r6)
            if (r6 == 0) goto L_0x005b
        L_0x005a:
            r4 = r5
        L_0x005b:
            if (r4 != 0) goto L_0x002f
            r2.add(r3)
            goto L_0x002f
        L_0x0061:
            java.util.List r1 = kotlin.collections.CollectionsKt___CollectionsKt.T5(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x006e:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0085
            java.lang.Object r3 = r0.next()
            r6 = r3
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r6 = (com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo) r6
            boolean r6 = r6.isSelected()
            if (r6 != 0) goto L_0x006e
            r2.add(r3)
            goto L_0x006e
        L_0x0085:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x008e:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x00c1
            java.lang.Object r3 = r2.next()
            r6 = r3
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r6 = (com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo) r6
            com.tplink.apps.feature.qos.dpi.adapter.DpiQosSceneModifyAdapter r7 = r8.Q1()
            java.util.List r7 = r7.e()
            boolean r7 = r7.contains(r6)
            if (r7 != 0) goto L_0x00ba
            com.tplink.apps.feature.qos.dpi.adapter.DpiQosSceneModifyAdapter r7 = r8.R1()
            java.util.List r7 = r7.e()
            boolean r6 = r7.contains(r6)
            if (r6 == 0) goto L_0x00b8
            goto L_0x00ba
        L_0x00b8:
            r6 = r4
            goto L_0x00bb
        L_0x00ba:
            r6 = r5
        L_0x00bb:
            if (r6 != 0) goto L_0x008e
            r0.add(r3)
            goto L_0x008e
        L_0x00c1:
            java.util.List r0 = kotlin.collections.CollectionsKt___CollectionsKt.T5(r0)
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel r2 = r8.P1()
            java.util.ArrayList r2 = r2.g0()
            java.lang.Object r2 = kotlin.collections.CollectionsKt___CollectionsKt.q3(r2)
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r2 = (com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo) r2
            com.tplink.apps.feature.qos.dpi.adapter.DpiQosSceneModifyAdapter r3 = r8.Q1()
            java.util.List r3 = r3.e()
            int r3 = r3.size()
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel r6 = r8.t1()
            int r6 = r6.S()
            if (r3 >= r6) goto L_0x018b
            if (r2 == 0) goto L_0x00f0
            java.lang.String r3 = r2.getSceneMode()
            goto L_0x00f1
        L_0x00f0:
            r3 = 0
        L_0x00f1:
            java.lang.String r6 = "custom"
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r6)
            if (r3 == 0) goto L_0x018b
            java.lang.String r3 = r2.getId()
            int r3 = r3.length()
            if (r3 != 0) goto L_0x0105
            r3 = r5
            goto L_0x0106
        L_0x0105:
            r3 = r4
        L_0x0106:
            if (r3 == 0) goto L_0x018b
            boolean r3 = r1.contains(r2)
            if (r3 != 0) goto L_0x018b
            com.tplink.apps.feature.qos.dpi.adapter.DpiQosSceneModifyAdapter r3 = r8.Q1()
            java.util.List r3 = r3.e()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r6 = r3 instanceof java.util.Collection
            if (r6 == 0) goto L_0x0127
            r6 = r3
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L_0x0127
        L_0x0125:
            r3 = r5
            goto L_0x0146
        L_0x0127:
            java.util.Iterator r3 = r3.iterator()
        L_0x012b:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L_0x0125
            java.lang.Object r6 = r3.next()
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r6 = (com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo) r6
            java.lang.String r6 = r6.getCustomSceneTag()
            java.lang.String r7 = r2.getCustomSceneTag()
            boolean r6 = kotlin.jvm.internal.f0.g(r6, r7)
            if (r6 == 0) goto L_0x012b
            r3 = r4
        L_0x0146:
            if (r3 == 0) goto L_0x018b
            com.tplink.apps.feature.qos.dpi.adapter.DpiQosSceneModifyAdapter r3 = r8.R1()
            java.util.List r3 = r3.e()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r6 = r3 instanceof java.util.Collection
            if (r6 == 0) goto L_0x0161
            r6 = r3
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L_0x0161
        L_0x015f:
            r3 = r5
            goto L_0x0180
        L_0x0161:
            java.util.Iterator r3 = r3.iterator()
        L_0x0165:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L_0x015f
            java.lang.Object r6 = r3.next()
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r6 = (com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo) r6
            java.lang.String r6 = r6.getCustomSceneTag()
            java.lang.String r7 = r2.getCustomSceneTag()
            boolean r6 = kotlin.jvm.internal.f0.g(r6, r7)
            if (r6 == 0) goto L_0x0165
            r3 = r4
        L_0x0180:
            if (r3 == 0) goto L_0x018b
            r2.setSelected(r5)
            r1.add(r4, r2)
            r0.remove(r2)
        L_0x018b:
            java.util.ArrayList<com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo> r2 = r8.f38531s
            r2.clear()
            java.util.ArrayList<com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo> r2 = r8.f38531s
            java.util.Collection r1 = (java.util.Collection) r1
            r2.addAll(r1)
            java.util.ArrayList<com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo> r1 = r8.f38531s
            com.tplink.apps.feature.qos.dpi.adapter.DpiQosSceneModifyAdapter r2 = r8.Q1()
            java.util.List r2 = r2.e()
            java.util.Collection r2 = (java.util.Collection) r2
            r1.addAll(r2)
            java.util.ArrayList<com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo> r1 = r8.f38532t
            r1.clear()
            java.util.ArrayList<com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo> r1 = r8.f38532t
            java.util.Collection r0 = (java.util.Collection) r0
            r1.addAll(r0)
            java.util.ArrayList<com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo> r0 = r8.f38532t
            com.tplink.apps.feature.qos.dpi.adapter.DpiQosSceneModifyAdapter r1 = r8.R1()
            java.util.List r1 = r1.e()
            java.util.Collection r1 = (java.util.Collection) r1
            r0.addAll(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.view.DpiQosSceneSettingFragment.U1():void");
    }

    private final void V1() {
        ((s) N0()).f48591b.setText(getString(c.g.qos_scene_setting_content, Integer.valueOf(t1().S())));
        new n(new com.tplink.apps.feature.qos.dpi.adapter.s(Q1(), new y1(this))).k(((s) N0()).f48597h);
        ((s) N0()).f48597h.setAdapter(Q1());
        ((s) N0()).f48599j.setAdapter(R1());
        Q1().l(this.f38531s);
        R1().l(this.f38532t);
        c2();
        Q1().k(new a(this));
        R1().k(new b(this));
        ((s) N0()).f48593d.setOnClickListener(new z1(this));
    }

    /* access modifiers changed from: private */
    public static final void W1(DpiQosSceneSettingFragment dpiQosSceneSettingFragment, View view) {
        if (f38526u == null) {
            f38526u = new sb.c();
        }
        if (!f38526u.b(sb.d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosSceneSettingFragment", "initView$lambda$10", new Object[]{view}))) {
            f0.p(dpiQosSceneSettingFragment, "this$0");
            if (dpiQosSceneSettingFragment.P1().v0()) {
                dpiQosSceneSettingFragment.Z1();
                return;
            }
            dpiQosSceneSettingFragment.O1().X(new ArrayList());
            DpiQosAppViewModel O1 = dpiQosSceneSettingFragment.O1();
            List<String> O = dpiQosSceneSettingFragment.O1().O();
            f0.n(O, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
            O1.W((ArrayList) O);
            f.a(dpiQosSceneSettingFragment).V(c.C0337c.action_fragmentSelectCategory_to_fragmentSelectCategory);
        }
    }

    /* access modifiers changed from: private */
    public static final void X1(DpiQosSceneSettingFragment dpiQosSceneSettingFragment, View view) {
        if (f38526u == null) {
            f38526u = new sb.c();
        }
        if (!f38526u.b(sb.d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosSceneSettingFragment", "initView$lambda$9", new Object[]{view}))) {
            f0.p(dpiQosSceneSettingFragment, "this$0");
            dpiQosSceneSettingFragment.N1();
        }
    }

    private final void Y1(String str) {
        View inflate = getLayoutInflater().inflate(c.d.dialog_alert_custom_title, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(c.C0337c.title);
        if (textView != null) {
            textView.setText(str);
        }
        new x2.b(requireContext()).f(inflate).B(c.k.common_got_it, (DialogInterface.OnClickListener) null).O();
    }

    private final void Z1() {
        String string = getString(c.g.qos_scene_custom_count_max_tip, Integer.valueOf(P1().R()));
        f0.o(string, "getString(\n             …eMaxCount()\n            )");
        Y1(string);
    }

    /* access modifiers changed from: private */
    public final void a2() {
        String string = getString(c.g.qos_scene_selected_count_reached, Integer.valueOf(t1().S()));
        f0.o(string, "getString(R.string.qos_s…sSceneSelectedMaxCount())");
        Y1(string);
    }

    /* access modifiers changed from: private */
    public static final void b2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void c2() {
        TextView title = ((s) N0()).f48596g.getTitle();
        int i10 = c.g.qos_scenes_count;
        title.setText(getString(i10, this.f38531s.size() + "/4"));
        ((s) N0()).f48600k.getTitle().setText(getString(c.g.qos_add_more_subtitle, String.valueOf(this.f38532t.size())));
        N1();
    }

    /* access modifiers changed from: private */
    public static final void y1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: M1 */
    public s q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        s d10 = s.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00c0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Q0() {
        /*
            r10 = this;
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel r0 = r10.P1()
            java.util.ArrayList r0 = r0.g0()
            boolean r0 = r0.isEmpty()
            r1 = 1
            r0 = r0 ^ r1
            if (r0 == 0) goto L_0x0011
            return r1
        L_0x0011:
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel r0 = r10.t1()
            java.util.List r0 = r0.e0()
            int r0 = r0.size()
            java.util.ArrayList<com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo> r2 = r10.f38532t
            int r2 = r2.size()
            java.util.ArrayList<com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo> r3 = r10.f38531s
            int r3 = r3.size()
            int r2 = r2 + r3
            if (r0 == r2) goto L_0x002d
            return r1
        L_0x002d:
            com.tplink.apps.feature.qos.dpi.adapter.DpiQosSceneModifyAdapter r0 = r10.Q1()
            java.util.List r0 = r0.e()
            java.util.Iterator r0 = r0.iterator()
            r2 = 0
        L_0x003a:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x00ae
            int r3 = r2 + 1
            java.lang.Object r4 = r0.next()
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r4 = (com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo) r4
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel r5 = r10.t1()
            java.lang.String r6 = r4.getId()
            com.tplink.apps.data.qos.dpi.model.c r5 = r5.k(r6)
            if (r5 == 0) goto L_0x00ad
            java.lang.Boolean r5 = r5.A()
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r6)
            if (r5 != 0) goto L_0x00ad
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel r5 = r10.t1()
            java.util.List r5 = r5.e0()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r5.iterator()
        L_0x0075:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x0092
            java.lang.Object r7 = r5.next()
            r8 = r7
            com.tplink.apps.data.qos.dpi.model.c r8 = (com.tplink.apps.data.qos.dpi.model.c) r8
            java.lang.Boolean r8 = r8.A()
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            boolean r8 = kotlin.jvm.internal.f0.g(r8, r9)
            if (r8 == 0) goto L_0x0075
            r6.add(r7)
            goto L_0x0075
        L_0x0092:
            java.util.List r5 = kotlin.collections.CollectionsKt___CollectionsKt.l5(r6)
            java.lang.Object r2 = r5.get(r2)
            com.tplink.apps.data.qos.dpi.model.c r2 = (com.tplink.apps.data.qos.dpi.model.c) r2
            java.lang.String r2 = r2.x()
            java.lang.String r4 = r4.getId()
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r4)
            if (r2 != 0) goto L_0x00ab
            goto L_0x00ad
        L_0x00ab:
            r2 = r3
            goto L_0x003a
        L_0x00ad:
            return r1
        L_0x00ae:
            com.tplink.apps.feature.qos.dpi.adapter.DpiQosSceneModifyAdapter r0 = r10.R1()
            java.util.List r0 = r0.e()
            java.util.Iterator r0 = r0.iterator()
        L_0x00ba:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x00e1
            java.lang.Object r2 = r0.next()
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r2 = (com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo) r2
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel r3 = r10.t1()
            java.lang.String r2 = r2.getId()
            com.tplink.apps.data.qos.dpi.model.c r2 = r3.k(r2)
            if (r2 == 0) goto L_0x00e0
            java.lang.Boolean r2 = r2.A()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r3)
            if (r2 == 0) goto L_0x00ba
        L_0x00e0:
            return r1
        L_0x00e1:
            boolean r0 = super.Q0()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.view.DpiQosSceneSettingFragment.Q0():boolean");
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        P1().z0(Integer.valueOf(c.f.mp_svg_nav_cross));
        P1().y0(getString(c.k.common_save));
        P1().A0((String) null);
        SingleLiveEvent<Boolean> b02 = P1().b0();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        b02.j(viewLifecycleOwner, new a2(new DpiQosSceneSettingFragment$subscribeViewModel$1(this)));
        t1().l().j(getViewLifecycleOwner(), new b2(new DpiQosSceneSettingFragment$subscribeViewModel$2(this)));
        U1();
        V1();
        TPListSectionView tPListSectionView = ((s) N0()).f48596g;
        f0.o(tPListSectionView, "viewBinding.selectedSceneCountSubtitle");
        g.g(tPListSectionView).t();
        TPListSectionView tPListSectionView2 = ((s) N0()).f48600k;
        f0.o(tPListSectionView2, "viewBinding.unselectedSceneSubtitle");
        g.g(tPListSectionView2).t();
        TPConstraintCardView tPConstraintCardView = ((s) N0()).f48593d;
        f0.o(tPConstraintCardView, "viewBinding.createSceneCard");
        g.g(tPConstraintCardView).g().r(new DpiQosSceneSettingFragment$subscribeViewModel$3(this));
    }
}
