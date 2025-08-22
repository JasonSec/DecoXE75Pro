package com.tplink.apps.feature.qos.dpi.view;

import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.navigation.fragment.f;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.qos.dpi.model.SceneAppMetadata;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.adapter.DpiQosAppSelectedEmptyAdapter;
import com.tplink.apps.feature.qos.dpi.adapter.DpiQosCustomSceneBaseInfoAdapter;
import com.tplink.apps.feature.qos.dpi.adapter.DpiQosCustomSceneDeleteAdapter;
import com.tplink.apps.feature.qos.dpi.adapter.DpiQosFrequentlyAppAdapter;
import com.tplink.apps.feature.qos.dpi.adapter.u;
import com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.view.DpiQosInitContainerFragment;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.topbar.TPMaterialToolBar;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import k8.e;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\bB\u0010CJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\r\u001a\u00020\u000bH\u0002J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J\b\u0010\u0010\u001a\u00020\u000bH\u0002J\b\u0010\u0011\u001a\u00020\u000bH\u0002J\u0012\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J$\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014J\u0012\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014J\u0018\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u001dH\u0016J\u0010\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0016J\b\u0010#\u001a\u00020!H\u0014J\u0010\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$H\u0016R\u001b\u0010,\u001a\u00020'8BX\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0002¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001e\u00109\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u0001068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006D"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosCustomSceneInfoFragment;", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment;", "Lk8/e;", "", "M1", "", "L1", "K1", "", "Lcom/tplink/apps/data/qos/dpi/model/SceneAppMetadata;", "P1", "Lkotlin/d1;", "R1", "V1", "removedApp", "Q1", "X1", "J1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "I1", "l1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "Q0", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "o", "Lkotlin/p;", "N1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "mAppViewModel", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosModifyViewModel;", "p", "O1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosModifyViewModel;", "mModifyViewModel", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosCustomSceneBaseInfoAdapter;", "q", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosCustomSceneBaseInfoAdapter;", "mBaseInfoAdapter", "", "r", "Ljava/util/List;", "mSelectedAppList", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosFrequentlyAppAdapter;", "s", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosFrequentlyAppAdapter;", "mSelectedAppAdapter", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosAppSelectedEmptyAdapter;", "t", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosAppSelectedEmptyAdapter;", "mAppEmptyAdapter", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosCustomSceneInfoFragment extends DpiQosBaseFragment<e> {

    /* renamed from: u  reason: collision with root package name */
    private static c f38455u;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f38456o = FragmentViewModelLazyKt.h(this, n0.d(DpiQosAppViewModel.class), new DpiQosCustomSceneInfoFragment$special$$inlined$activityViewModels$default$1(this), new DpiQosCustomSceneInfoFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new DpiQosCustomSceneInfoFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f38457p = FragmentViewModelLazyKt.h(this, n0.d(DpiQosModifyViewModel.class), new DpiQosCustomSceneInfoFragment$special$$inlined$activityViewModels$default$4(this), new DpiQosCustomSceneInfoFragment$special$$inlined$activityViewModels$default$5((gm.a) null, this), new DpiQosCustomSceneInfoFragment$special$$inlined$activityViewModels$default$6(this));
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private DpiQosCustomSceneBaseInfoAdapter f38458q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private List<SceneAppMetadata> f38459r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private DpiQosFrequentlyAppAdapter f38460s;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private DpiQosAppSelectedEmptyAdapter f38461t;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosCustomSceneInfoFragment$a", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosCustomSceneBaseInfoAdapter$a;", "Lkotlin/d1;", "c", "b", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements DpiQosCustomSceneBaseInfoAdapter.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosCustomSceneInfoFragment f38462a;

        a(DpiQosCustomSceneInfoFragment dpiQosCustomSceneInfoFragment) {
            this.f38462a = dpiQosCustomSceneInfoFragment;
        }

        public void a() {
            this.f38462a.V1();
        }

        public void b() {
            Bundle bundle = new Bundle();
            SceneModeAdapterInfo v10 = this.f38462a.O1().v();
            bundle.putString(DpiQosSceneIconInfoFragment.f38503r, v10 != null ? v10.getSceneIconTag() : null);
            f.a(this.f38462a).W(c.C0337c.action_fragmentCustomSceneInfo_to_fragmentSceneIcon, bundle);
        }

        public void c() {
            Bundle bundle = new Bundle();
            SceneModeAdapterInfo v10 = this.f38462a.O1().v();
            bundle.putString(DpiQosSceneNameInfoFragment.f38513r, v10 != null ? v10.getSceneName() : null);
            f.a(this.f38462a).W(c.C0337c.action_fragmentCustomSceneInfo_to_fragmentSceneName, bundle);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosCustomSceneInfoFragment$b", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lkotlin/d1;", "onGlobalLayout", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosCustomSceneInfoFragment f38463a;

        b(DpiQosCustomSceneInfoFragment dpiQosCustomSceneInfoFragment) {
            this.f38463a = dpiQosCustomSceneInfoFragment;
        }

        public void onGlobalLayout() {
            RecyclerView.Adapter adapter = DpiQosCustomSceneInfoFragment.G1(this.f38463a).f48428b.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            DpiQosCustomSceneInfoFragment.G1(this.f38463a).f48428b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    public static final /* synthetic */ e G1(DpiQosCustomSceneInfoFragment dpiQosCustomSceneInfoFragment) {
        return (e) dpiQosCustomSceneInfoFragment.N0();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0049, code lost:
        if (((r1 == null || (r1 = r1.u()) == null || !(r1.isEmpty() ^ true)) ? false : true) != false) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0019, code lost:
        r1 = r1.v();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void J1() {
        /*
            r4 = this;
            android.view.MenuItem r0 = r4.s1()
            if (r0 != 0) goto L_0x0007
            goto L_0x004f
        L_0x0007:
            boolean r1 = r4.Q0()
            r2 = 0
            if (r1 == 0) goto L_0x004c
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r1 = r4.O1()
            com.tplink.apps.data.qos.dpi.model.c r1 = r1.w()
            r3 = 1
            if (r1 == 0) goto L_0x002a
            java.util.List r1 = r1.v()
            if (r1 == 0) goto L_0x002a
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ r3
            if (r1 != r3) goto L_0x002a
            r1 = r3
            goto L_0x002b
        L_0x002a:
            r1 = r2
        L_0x002b:
            if (r1 != 0) goto L_0x004b
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r1 = r4.O1()
            com.tplink.apps.data.qos.dpi.model.c r1 = r1.w()
            if (r1 == 0) goto L_0x0048
            java.util.List r1 = r1.u()
            if (r1 == 0) goto L_0x0048
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ r3
            if (r1 != r3) goto L_0x0048
            r1 = r3
            goto L_0x0049
        L_0x0048:
            r1 = r2
        L_0x0049:
            if (r1 == 0) goto L_0x004c
        L_0x004b:
            r2 = r3
        L_0x004c:
            r0.setEnabled(r2)
        L_0x004f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.view.DpiQosCustomSceneInfoFragment.J1():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = r0.w();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String K1() {
        /*
            r1 = this;
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r1.O1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            if (r0 == 0) goto L_0x0010
            java.lang.String r0 = r0.w()
            if (r0 != 0) goto L_0x0012
        L_0x0010:
            java.lang.String r0 = ""
        L_0x0012:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.view.DpiQosCustomSceneInfoFragment.K1():java.lang.String");
    }

    private final int L1() {
        com.tplink.apps.data.qos.dpi.model.c w10 = O1().w();
        String str = null;
        if ((w10 != null ? w10.w() : null) != null || O1().v() == null) {
            com.tplink.apps.data.qos.dpi.model.c w11 = O1().w();
            if (w11 != null) {
                str = w11.w();
            }
            return com.tplink.apps.feature.qos.dpi.bean.a.f(str);
        }
        SceneModeAdapterInfo v10 = O1().v();
        f0.m(v10);
        return v10.getSceneIconRes();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001a, code lost:
        r0 = r0.getSceneName();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String M1() {
        /*
            r1 = this;
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r1.O1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            if (r0 == 0) goto L_0x0010
            java.lang.String r0 = r0.getName()
            if (r0 != 0) goto L_0x0022
        L_0x0010:
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r1.O1()
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r0 = r0.v()
            if (r0 == 0) goto L_0x0020
            java.lang.String r0 = r0.getSceneName()
            if (r0 != 0) goto L_0x0022
        L_0x0020:
            java.lang.String r0 = ""
        L_0x0022:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.view.DpiQosCustomSceneInfoFragment.M1():java.lang.String");
    }

    private final DpiQosAppViewModel N1() {
        return (DpiQosAppViewModel) this.f38456o.getValue();
    }

    /* access modifiers changed from: private */
    public final DpiQosModifyViewModel O1() {
        return (DpiQosModifyViewModel) this.f38457p.getValue();
    }

    private final List<SceneAppMetadata> P1() {
        List<String> list;
        List<String> u10;
        DpiQosAppViewModel N1 = N1();
        com.tplink.apps.data.qos.dpi.model.c w10 = O1().w();
        List<String> list2 = null;
        if (w10 == null || (list = w10.v()) == null) {
            SceneModeAdapterInfo v10 = O1().v();
            list = v10 != null ? v10.getCategoryList() : null;
        }
        com.tplink.apps.data.qos.dpi.model.c w11 = O1().w();
        if (w11 == null || (u10 = w11.u()) == null) {
            SceneModeAdapterInfo v11 = O1().v();
            if (v11 != null) {
                list2 = v11.getAppList();
            }
        } else {
            list2 = u10;
        }
        return N1.H(list, list2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000c, code lost:
        r0 = r0.u();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void Q1(com.tplink.apps.data.qos.dpi.model.SceneAppMetadata r7) {
        /*
            r6 = this;
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r6.O1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x001e
            java.util.List r0 = r0.u()
            if (r0 == 0) goto L_0x001e
            java.lang.String r3 = r7.getAppId()
            boolean r0 = r0.contains(r3)
            if (r0 != r1) goto L_0x001e
            r0 = r1
            goto L_0x001f
        L_0x001e:
            r0 = r2
        L_0x001f:
            java.lang.String r3 = "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>"
            r4 = 0
            if (r0 == 0) goto L_0x0040
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r6.O1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            if (r0 == 0) goto L_0x0032
            java.util.List r4 = r0.u()
        L_0x0032:
            kotlin.jvm.internal.f0.n(r4, r3)
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            java.lang.String r7 = r7.getAppId()
            r4.remove(r7)
            goto L_0x00b8
        L_0x0040:
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r6.O1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            if (r0 == 0) goto L_0x005b
            java.util.List r0 = r0.v()
            if (r0 == 0) goto L_0x005b
            java.lang.String r5 = r7.getCategoryId()
            boolean r0 = r0.contains(r5)
            if (r0 != r1) goto L_0x005b
            goto L_0x005c
        L_0x005b:
            r1 = r2
        L_0x005c:
            if (r1 == 0) goto L_0x00b8
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r6.O1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            if (r0 == 0) goto L_0x006d
            java.util.List r0 = r0.v()
            goto L_0x006e
        L_0x006d:
            r0 = r4
        L_0x006e:
            kotlin.jvm.internal.f0.n(r0, r3)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.String r1 = r7.getCategoryId()
            r0.remove(r1)
            java.util.ArrayList r0 = new java.util.ArrayList
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel r1 = r6.N1()
            java.lang.String r2 = r7.getCategoryId()
            com.tplink.apps.feature.qos.dpi.bean.CategoryAndAppBean r1 = r1.K(r2)
            if (r1 == 0) goto L_0x008f
            java.util.List r1 = r1.getAppIdList()
            goto L_0x0090
        L_0x008f:
            r1 = r4
        L_0x0090:
            if (r1 != 0) goto L_0x0096
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x0096:
            java.util.Collection r1 = (java.util.Collection) r1
            r0.<init>(r1)
            java.lang.String r7 = r7.getAppId()
            r0.remove(r7)
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r7 = r6.O1()
            com.tplink.apps.data.qos.dpi.model.c r7 = r7.w()
            if (r7 == 0) goto L_0x00b0
            java.util.List r4 = r7.u()
        L_0x00b0:
            kotlin.jvm.internal.f0.n(r4, r3)
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            r4.addAll(r0)
        L_0x00b8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.view.DpiQosCustomSceneInfoFragment.Q1(com.tplink.apps.data.qos.dpi.model.SceneAppMetadata):void");
    }

    private final void R1() {
        this.f38459r = CollectionsKt___CollectionsKt.T5(P1());
        ConcatAdapter.Config a10 = new ConcatAdapter.Config.a().b(true).a();
        f0.o(a10, "Builder().setIsolateViewTypes(true).build()");
        ConcatAdapter concatAdapter = new ConcatAdapter(a10, (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        String M1 = M1();
        int L1 = L1();
        List<SceneAppMetadata> list = this.f38459r;
        f0.m(list);
        DpiQosCustomSceneBaseInfoAdapter dpiQosCustomSceneBaseInfoAdapter = new DpiQosCustomSceneBaseInfoAdapter(M1, L1, list.size(), K1());
        this.f38458q = dpiQosCustomSceneBaseInfoAdapter;
        f0.m(dpiQosCustomSceneBaseInfoAdapter);
        dpiQosCustomSceneBaseInfoAdapter.m(new a(this));
        DpiQosAppSelectedEmptyAdapter dpiQosAppSelectedEmptyAdapter = new DpiQosAppSelectedEmptyAdapter();
        this.f38461t = dpiQosAppSelectedEmptyAdapter;
        f0.m(dpiQosAppSelectedEmptyAdapter);
        dpiQosAppSelectedEmptyAdapter.f(new z(this));
        List<SceneAppMetadata> list2 = this.f38459r;
        f0.m(list2);
        DpiQosFrequentlyAppAdapter dpiQosFrequentlyAppAdapter = new DpiQosFrequentlyAppAdapter(list2, false);
        this.f38460s = dpiQosFrequentlyAppAdapter;
        dpiQosFrequentlyAppAdapter.setHasStableIds(true);
        DpiQosFrequentlyAppAdapter dpiQosFrequentlyAppAdapter2 = this.f38460s;
        f0.m(dpiQosFrequentlyAppAdapter2);
        dpiQosFrequentlyAppAdapter2.i(new a0(this));
        DpiQosCustomSceneDeleteAdapter dpiQosCustomSceneDeleteAdapter = new DpiQosCustomSceneDeleteAdapter();
        dpiQosCustomSceneDeleteAdapter.e(new b0(this));
        DpiQosCustomSceneBaseInfoAdapter dpiQosCustomSceneBaseInfoAdapter2 = this.f38458q;
        f0.m(dpiQosCustomSceneBaseInfoAdapter2);
        concatAdapter.f(dpiQosCustomSceneBaseInfoAdapter2);
        DpiQosAppSelectedEmptyAdapter dpiQosAppSelectedEmptyAdapter2 = this.f38461t;
        f0.m(dpiQosAppSelectedEmptyAdapter2);
        concatAdapter.f(dpiQosAppSelectedEmptyAdapter2);
        DpiQosFrequentlyAppAdapter dpiQosFrequentlyAppAdapter3 = this.f38460s;
        f0.m(dpiQosFrequentlyAppAdapter3);
        concatAdapter.f(dpiQosFrequentlyAppAdapter3);
        concatAdapter.f(dpiQosCustomSceneDeleteAdapter);
        RecyclerView recyclerView = ((e) N0()).f48428b;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(requireContext(), 3);
        u.a(gridLayoutManager, new DpiQosCustomSceneInfoFragment$initView$5$1(concatAdapter));
        recyclerView.setLayoutManager(gridLayoutManager);
        ((e) N0()).f48428b.setAdapter(concatAdapter);
        ((e) N0()).f48428b.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((e) N0()).f48428b.addItemDecoration(new o());
        J1();
    }

    /* access modifiers changed from: private */
    public static final void S1(DpiQosCustomSceneInfoFragment dpiQosCustomSceneInfoFragment, View view) {
        if (f38455u == null) {
            f38455u = new sb.c();
        }
        if (!f38455u.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosCustomSceneInfoFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(dpiQosCustomSceneInfoFragment, "this$0");
            dpiQosCustomSceneInfoFragment.V1();
        }
    }

    /* access modifiers changed from: private */
    public static final void T1(DpiQosCustomSceneInfoFragment dpiQosCustomSceneInfoFragment, View view) {
        if (f38455u == null) {
            f38455u = new sb.c();
        }
        if (!f38455u.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosCustomSceneInfoFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(dpiQosCustomSceneInfoFragment, "this$0");
            DpiQosAppSelectedEmptyAdapter dpiQosAppSelectedEmptyAdapter = dpiQosCustomSceneInfoFragment.f38461t;
            if (dpiQosAppSelectedEmptyAdapter != null) {
                List<SceneAppMetadata> list = dpiQosCustomSceneInfoFragment.f38459r;
                f0.m(list);
                dpiQosAppSelectedEmptyAdapter.g(list.isEmpty());
            }
            DpiQosCustomSceneBaseInfoAdapter dpiQosCustomSceneBaseInfoAdapter = dpiQosCustomSceneInfoFragment.f38458q;
            if (dpiQosCustomSceneBaseInfoAdapter != null) {
                List<SceneAppMetadata> list2 = dpiQosCustomSceneInfoFragment.f38459r;
                f0.m(list2);
                dpiQosCustomSceneBaseInfoAdapter.n(list2.size());
            }
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.data.qos.dpi.model.SceneAppMetadata");
            dpiQosCustomSceneInfoFragment.Q1((SceneAppMetadata) tag);
            dpiQosCustomSceneInfoFragment.J1();
        }
    }

    /* access modifiers changed from: private */
    public static final void U1(DpiQosCustomSceneInfoFragment dpiQosCustomSceneInfoFragment, View view) {
        if (f38455u == null) {
            f38455u = new sb.c();
        }
        if (!f38455u.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosCustomSceneInfoFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(dpiQosCustomSceneInfoFragment, "this$0");
            dpiQosCustomSceneInfoFragment.X1();
        }
    }

    /* access modifiers changed from: private */
    public final void V1() {
        N1().Q().clear();
        ArrayList<String> Q = N1().Q();
        com.tplink.apps.data.qos.dpi.model.c w10 = O1().w();
        List<String> v10 = w10 != null ? w10.v() : null;
        if (v10 == null) {
            v10 = CollectionsKt__CollectionsKt.F();
        }
        Q.addAll(v10);
        N1().P().clear();
        ArrayList<String> P = N1().P();
        com.tplink.apps.data.qos.dpi.model.c w11 = O1().w();
        List<String> u10 = w11 != null ? w11.u() : null;
        if (u10 == null) {
            u10 = CollectionsKt__CollectionsKt.F();
        }
        P.addAll(CollectionsKt___CollectionsKt.X5(u10, CollectionsKt___CollectionsKt.V5(N1().O())));
        DpiQosInitContainerFragment b10 = DpiQosInitContainerFragment.a.b(DpiQosInitContainerFragment.E3, c.f.nav_qos_app_select_graph, false, 2, (Object) null);
        b10.W3(new d0(this));
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        b10.show(childFragmentManager, DpiQosInitContainerFragment.class.getSimpleName());
    }

    /* access modifiers changed from: private */
    public static final void W1(DpiQosCustomSceneInfoFragment dpiQosCustomSceneInfoFragment, TPModalBottomSheet tPModalBottomSheet) {
        com.tplink.apps.data.qos.dpi.model.c w10;
        com.tplink.apps.data.qos.dpi.model.c w11;
        f0.p(dpiQosCustomSceneInfoFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        com.tplink.apps.data.qos.dpi.model.c w12 = dpiQosCustomSceneInfoFragment.O1().w();
        List<String> list = null;
        if ((w12 != null ? w12.v() : null) == null && (w11 = dpiQosCustomSceneInfoFragment.O1().w()) != null) {
            SceneModeAdapterInfo v10 = dpiQosCustomSceneInfoFragment.O1().v();
            List<String> categoryList = v10 != null ? v10.getCategoryList() : null;
            if (categoryList == null) {
                categoryList = CollectionsKt__CollectionsKt.F();
            }
            w11.G(new ArrayList(categoryList));
        }
        com.tplink.apps.data.qos.dpi.model.c w13 = dpiQosCustomSceneInfoFragment.O1().w();
        if ((w13 != null ? w13.u() : null) == null && (w10 = dpiQosCustomSceneInfoFragment.O1().w()) != null) {
            SceneModeAdapterInfo v11 = dpiQosCustomSceneInfoFragment.O1().v();
            List<String> appList = v11 != null ? v11.getAppList() : null;
            if (appList == null) {
                appList = CollectionsKt__CollectionsKt.F();
            }
            w10.F(new ArrayList(appList));
        }
        com.tplink.apps.data.qos.dpi.model.c w14 = dpiQosCustomSceneInfoFragment.O1().w();
        if (w14 != null) {
            com.tplink.apps.data.qos.dpi.model.c w15 = dpiQosCustomSceneInfoFragment.O1().w();
            List<String> v12 = w15 != null ? w15.v() : null;
            if (v12 == null) {
                v12 = CollectionsKt__CollectionsKt.F();
            }
            w14.G(CollectionsKt___CollectionsKt.T5(CollectionsKt___CollectionsKt.X5(v12, dpiQosCustomSceneInfoFragment.N1().Q())));
        }
        com.tplink.apps.data.qos.dpi.model.c w16 = dpiQosCustomSceneInfoFragment.O1().w();
        if (w16 != null) {
            com.tplink.apps.data.qos.dpi.model.c w17 = dpiQosCustomSceneInfoFragment.O1().w();
            List<String> u10 = w17 != null ? w17.u() : null;
            if (u10 == null) {
                u10 = CollectionsKt__CollectionsKt.F();
            }
            w16.F(CollectionsKt___CollectionsKt.T5(CollectionsKt___CollectionsKt.X5(u10, dpiQosCustomSceneInfoFragment.N1().P())));
        }
        com.tplink.apps.data.qos.dpi.model.c w18 = dpiQosCustomSceneInfoFragment.O1().w();
        if (w18 != null) {
            DpiQosAppViewModel N1 = dpiQosCustomSceneInfoFragment.N1();
            com.tplink.apps.data.qos.dpi.model.c w19 = dpiQosCustomSceneInfoFragment.O1().w();
            List<String> v13 = w19 != null ? w19.v() : null;
            com.tplink.apps.data.qos.dpi.model.c w20 = dpiQosCustomSceneInfoFragment.O1().w();
            if (w20 != null) {
                list = w20.u();
            }
            w18.F(N1.U(v13, list));
        }
        dpiQosCustomSceneInfoFragment.f38459r = CollectionsKt___CollectionsKt.T5(dpiQosCustomSceneInfoFragment.P1());
        DpiQosCustomSceneBaseInfoAdapter dpiQosCustomSceneBaseInfoAdapter = dpiQosCustomSceneInfoFragment.f38458q;
        f0.m(dpiQosCustomSceneBaseInfoAdapter);
        List<SceneAppMetadata> list2 = dpiQosCustomSceneInfoFragment.f38459r;
        f0.m(list2);
        dpiQosCustomSceneBaseInfoAdapter.n(list2.size());
        DpiQosFrequentlyAppAdapter dpiQosFrequentlyAppAdapter = dpiQosCustomSceneInfoFragment.f38460s;
        f0.m(dpiQosFrequentlyAppAdapter);
        List<SceneAppMetadata> list3 = dpiQosCustomSceneInfoFragment.f38459r;
        f0.m(list3);
        dpiQosFrequentlyAppAdapter.j(list3);
        DpiQosAppSelectedEmptyAdapter dpiQosAppSelectedEmptyAdapter = dpiQosCustomSceneInfoFragment.f38461t;
        f0.m(dpiQosAppSelectedEmptyAdapter);
        List<SceneAppMetadata> list4 = dpiQosCustomSceneInfoFragment.f38459r;
        f0.m(list4);
        dpiQosAppSelectedEmptyAdapter.g(list4.isEmpty());
        dpiQosCustomSceneInfoFragment.J1();
    }

    private final void X1() {
        new x2.b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).J(c.g.qos_scene_delete_alert_title).r(c.k.common_delete, new c0(this)).B(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public static final void Y1(DpiQosCustomSceneInfoFragment dpiQosCustomSceneInfoFragment, DialogInterface dialogInterface, int i10) {
        f0.p(dpiQosCustomSceneInfoFragment, "this$0");
        DpiQosViewModel t12 = dpiQosCustomSceneInfoFragment.t1();
        com.tplink.apps.data.qos.dpi.model.c w10 = dpiQosCustomSceneInfoFragment.O1().w();
        t12.F(w10 != null ? w10.x() : null);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void y1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: I1 */
    public e q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        e d10 = e.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        TPMaterialToolBar tPMaterialToolBar = d10.f48429c.f22378b;
        SceneModeAdapterInfo v10 = O1().v();
        tPMaterialToolBar.setTitle(v10 != null ? v10.getSceneName() : null);
        j1(d10.f48429c.f22378b);
        return d10;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00ed  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0162 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Q0() {
        /*
            r5 = this;
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r5.O1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            r1 = 0
            if (r0 == 0) goto L_0x0010
            java.lang.String r0 = r0.getName()
            goto L_0x0011
        L_0x0010:
            r0 = r1
        L_0x0011:
            r2 = 1
            if (r0 == 0) goto L_0x003b
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r5.O1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            if (r0 == 0) goto L_0x0023
            java.lang.String r0 = r0.getName()
            goto L_0x0024
        L_0x0023:
            r0 = r1
        L_0x0024:
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r3 = r5.O1()
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r3 = r3.v()
            if (r3 == 0) goto L_0x0033
            java.lang.String r3 = r3.getSceneName()
            goto L_0x0034
        L_0x0033:
            r3 = r1
        L_0x0034:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            if (r0 != 0) goto L_0x003b
            return r2
        L_0x003b:
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r5.O1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            if (r0 == 0) goto L_0x004a
            java.lang.String r0 = r0.w()
            goto L_0x004b
        L_0x004a:
            r0 = r1
        L_0x004b:
            if (r0 == 0) goto L_0x0074
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r5.O1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            if (r0 == 0) goto L_0x005c
            java.lang.String r0 = r0.w()
            goto L_0x005d
        L_0x005c:
            r0 = r1
        L_0x005d:
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r3 = r5.O1()
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r3 = r3.v()
            if (r3 == 0) goto L_0x006c
            java.lang.String r3 = r3.getSceneIconTag()
            goto L_0x006d
        L_0x006c:
            r3 = r1
        L_0x006d:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            if (r0 != 0) goto L_0x0074
            return r2
        L_0x0074:
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r5.O1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            if (r0 == 0) goto L_0x0083
            java.util.List r0 = r0.v()
            goto L_0x0084
        L_0x0083:
            r0 = r1
        L_0x0084:
            if (r0 != 0) goto L_0x008a
            java.util.List r0 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x008a:
            int r0 = r0.size()
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r3 = r5.O1()
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r3 = r3.v()
            if (r3 == 0) goto L_0x009d
            java.util.List r3 = r3.getCategoryList()
            goto L_0x009e
        L_0x009d:
            r3 = r1
        L_0x009e:
            if (r3 != 0) goto L_0x00a4
            java.util.List r3 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x00a4:
            int r3 = r3.size()
            if (r0 != r3) goto L_0x0163
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r5.O1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            r3 = 0
            if (r0 == 0) goto L_0x00e8
            java.util.List r0 = r0.v()
            if (r0 == 0) goto L_0x00e8
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r4 = r5.O1()
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r4 = r4.v()
            if (r4 == 0) goto L_0x00cc
            java.util.List r4 = r4.getCategoryList()
            goto L_0x00cd
        L_0x00cc:
            r4 = r1
        L_0x00cd:
            if (r4 != 0) goto L_0x00d3
            java.util.List r4 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x00d3:
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Set r4 = kotlin.collections.CollectionsKt___CollectionsKt.V5(r4)
            java.util.Set r0 = kotlin.collections.CollectionsKt___CollectionsKt.q5(r0, r4)
            if (r0 == 0) goto L_0x00e8
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r2
            if (r0 != r2) goto L_0x00e8
            r0 = r2
            goto L_0x00e9
        L_0x00e8:
            r0 = r3
        L_0x00e9:
            if (r0 == 0) goto L_0x00ed
            goto L_0x0163
        L_0x00ed:
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r5.O1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            if (r0 == 0) goto L_0x00fc
            java.util.List r0 = r0.u()
            goto L_0x00fd
        L_0x00fc:
            r0 = r1
        L_0x00fd:
            if (r0 != 0) goto L_0x0103
            java.util.List r0 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x0103:
            int r0 = r0.size()
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r4 = r5.O1()
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r4 = r4.v()
            if (r4 == 0) goto L_0x0116
            java.util.List r4 = r4.getAppList()
            goto L_0x0117
        L_0x0116:
            r4 = r1
        L_0x0117:
            if (r4 != 0) goto L_0x011d
            java.util.List r4 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x011d:
            int r4 = r4.size()
            if (r0 != r4) goto L_0x0163
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r5.O1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            if (r0 == 0) goto L_0x015e
            java.util.List r0 = r0.u()
            if (r0 == 0) goto L_0x015e
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r4 = r5.O1()
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r4 = r4.v()
            if (r4 == 0) goto L_0x0143
            java.util.List r1 = r4.getAppList()
        L_0x0143:
            if (r1 != 0) goto L_0x0149
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x0149:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Set r1 = kotlin.collections.CollectionsKt___CollectionsKt.V5(r1)
            java.util.Set r0 = kotlin.collections.CollectionsKt___CollectionsKt.q5(r0, r1)
            if (r0 == 0) goto L_0x015e
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r2
            if (r0 != r2) goto L_0x015e
            r0 = r2
            goto L_0x015f
        L_0x015e:
            r0 = r3
        L_0x015f:
            if (r0 == 0) goto L_0x0162
            goto L_0x0163
        L_0x0162:
            return r3
        L_0x0163:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.view.DpiQosCustomSceneInfoFragment.Q0():boolean");
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        super.l1(bundle);
        t1().W().j(this, new y(new DpiQosCustomSceneInfoFragment$subscribeViewModel$1(this)));
        R1();
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
        f0.p(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        ((e) N0()).f48428b.getViewTreeObserver().addOnGlobalLayoutListener(new b(this));
    }

    public void onCreate(@Nullable Bundle bundle) {
        setHasOptionsMenu(true);
        super.onCreate(bundle);
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        menuInflater.inflate(c.i.mp_menu_save, menu);
        v1(menu.findItem(c.g.common_save));
        J1();
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() == c.g.common_save) {
            t1().p0(O1().w());
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
