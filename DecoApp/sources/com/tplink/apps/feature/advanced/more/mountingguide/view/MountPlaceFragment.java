package com.tplink.apps.feature.advanced.more.mountingguide.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.navigation.fragment.f;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.apps.feature.advanced.more.mountingguide.adapter.DeviceMountPlaceAdapter;
import com.tplink.apps.feature.advanced.more.mountingguide.bean.analysis.MountGuideAnalysis;
import com.tplink.apps.feature.advanced.more.mountingguide.viewModel.MountGuideViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import k7.j;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b \u0010!J$\u0010\t\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8VX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/tplink/apps/feature/advanced/more/mountingguide/view/MountPlaceFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lk7/j;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "u1", "Lkotlin/d1;", "l1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "w1", "Lcom/tplink/apps/data/advanced/more/mountingguide/model/DeviceMountPlace;", "type", "z1", "", "L0", "Landroid/view/MenuItem;", "o", "Landroid/view/MenuItem;", "menuSkip", "Lcom/tplink/apps/feature/advanced/more/mountingguide/viewModel/MountGuideViewModel;", "p", "Lkotlin/p;", "v1", "()Lcom/tplink/apps/feature/advanced/more/mountingguide/viewModel/MountGuideViewModel;", "viewModel", "<init>", "()V", "more_release"}, k = 1, mv = {1, 7, 1})
public class MountPlaceFragment extends Hilt_MountPlaceFragment<j> {

    /* renamed from: q  reason: collision with root package name */
    private static c f30121q;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private MenuItem f30122o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f30123p = FragmentViewModelLazyKt.h(this, n0.d(MountGuideViewModel.class), new MountPlaceFragment$special$$inlined$activityViewModels$default$1(this), new MountPlaceFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new MountPlaceFragment$special$$inlined$activityViewModels$default$3(this));

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f30124a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace[] r0 = com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace r1 = com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace.OUTDOOR_POLE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace r1 = com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace.OUTDOOR_WALL     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace r1 = com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace.POE_WALL_JUNCTION_BOX     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace r1 = com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace.POE_WALL_OR_CEILING     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f30124a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.advanced.more.mountingguide.view.MountPlaceFragment.a.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public static final void x1(MountPlaceFragment mountPlaceFragment, DeviceMountPlace deviceMountPlace) {
        f0.p(mountPlaceFragment, "this$0");
        f0.p(deviceMountPlace, "type");
        mountPlaceFragment.z1(deviceMountPlace);
        Bundle bundle = new Bundle();
        bundle.putString(MountPlaceStartFragment.f30132w, deviceMountPlace.name());
        f.a(mountPlaceFragment).W(c.C0293c.action_mountPlaceFragment_to_mountDeviceFragment, bundle);
    }

    /* access modifiers changed from: private */
    public static final void y1(MountPlaceFragment mountPlaceFragment, View view) {
        if (f30121q == null) {
            f30121q = new sb.c();
        }
        if (!f30121q.b(d.b("com/tplink/apps/feature/advanced/more/mountingguide/view/MountPlaceFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(mountPlaceFragment, "this$0");
            mountPlaceFragment.v1().g();
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String L0() {
        return MountGuideAnalysis.SCREEN_ADD_MESH_OUTDOOR_MOUNTING_GUIDE_DETAILS;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        w1();
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(c.i.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(c.g.common_save);
        this.f30122o = findItem;
        if (findItem != null) {
            findItem.setTitle(getString(c.k.common_skip));
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: u1 */
    public j q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        j c10 = j.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    @NotNull
    public MountGuideViewModel v1() {
        return (MountGuideViewModel) this.f30123p.getValue();
    }

    public void w1() {
        String str;
        MountGuideViewModel v12;
        ArrayList<com.tplink.apps.data.advanced.more.mountingguide.model.a> k10;
        Bundle arguments = getArguments();
        boolean z10 = true;
        if (arguments != null && arguments.containsKey(MountPlaceStartFragment.f30134y)) {
            MountGuideViewModel v13 = v1();
            String string = requireArguments().getString(MountPlaceStartFragment.f30134y);
            if (string == null) {
                string = "OUTDOOR";
            }
            v13.s(string);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || !arguments2.containsKey(MountPlaceStartFragment.f30133x)) {
            z10 = false;
        }
        if (z10) {
            v1().r(requireArguments().getBoolean(MountPlaceStartFragment.f30133x, false));
        }
        ((j) N0()).f33730f.f22378b.setTitle("");
        ((j) N0()).f33730f.f22378b.setNavigationIcon(c.f.mp_svg_nav_arrow_start);
        j1(((j) N0()).f33730f.f22378b);
        TextView textView = ((j) N0()).f33728d;
        f0.o(textView, "viewBinding.mountNote");
        textView.setVisibility(8);
        Button button = ((j) N0()).f33729e;
        f0.o(button, "viewBinding.mountedBtn");
        button.setVisibility(8);
        ArrayList arrayList = new ArrayList();
        if (f0.g(v1().q(), MountPlaceStartFragment.f30131v)) {
            v12 = v1();
            str = "BLUETOOTH";
        } else if (f0.g(v1().m(), "OUTDOOR")) {
            k10 = v1().k("OUTDOOR");
            arrayList.addAll(k10);
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            ((j) N0()).f33726b.setAdapter(new DeviceMountPlaceAdapter(requireContext, arrayList, new c(this)));
            ((j) N0()).f33729e.setOnClickListener(new d(this));
        } else {
            str = "POE";
            if (f0.g(v1().m(), str)) {
                v12 = v1();
            }
            Context requireContext2 = requireContext();
            f0.o(requireContext2, "requireContext()");
            ((j) N0()).f33726b.setAdapter(new DeviceMountPlaceAdapter(requireContext2, arrayList, new c(this)));
            ((j) N0()).f33729e.setOnClickListener(new d(this));
        }
        k10 = v12.k(str);
        arrayList.addAll(k10);
        Context requireContext22 = requireContext();
        f0.o(requireContext22, "requireContext()");
        ((j) N0()).f33726b.setAdapter(new DeviceMountPlaceAdapter(requireContext22, arrayList, new c(this)));
        ((j) N0()).f33729e.setOnClickListener(new d(this));
    }

    public void z1(@NotNull DeviceMountPlace deviceMountPlace) {
        Object obj;
        int i10;
        String str;
        MountPlaceFragment mountPlaceFragment;
        f0.p(deviceMountPlace, "type");
        String str2 = f0.g(v1().q(), MountPlaceStartFragment.f30127r) ? "MountingGuide" : MountGuideAnalysis.CATEGORY_MOUNTING_GUIDE_ADD_AGENT;
        String str3 = f0.g(v1().q(), MountPlaceStartFragment.f30127r) ? MountGuideAnalysis.ACTION_ONBOARDING_OUTDOOR_ON_THE_POLE : MountGuideAnalysis.ACTION_CLICK_OUTDOOR_ON_THE_POLE;
        String str4 = f0.g(v1().q(), MountPlaceStartFragment.f30127r) ? MountGuideAnalysis.ACTION_ONBOARDING_OUTDOOR_ON_THE_WALL : MountGuideAnalysis.ACTION_CLICK_OUTDOOR_ON_THE_WALL;
        String str5 = f0.g(v1().q(), MountPlaceStartFragment.f30127r) ? MountGuideAnalysis.ACTION_ONBOARDING_POE_ON_THE_POLE : MountGuideAnalysis.ACTION_CLICK_POE_ON_THE_POLE;
        String str6 = f0.g(v1().q(), MountPlaceStartFragment.f30127r) ? MountGuideAnalysis.ACTION_ONBOARDING_POE_ON_THE_WALL : MountGuideAnalysis.ACTION_CLICK_POE_ON_THE_WALL;
        int i11 = a.f30124a[deviceMountPlace.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                str = null;
                i10 = 4;
                obj = null;
                mountPlaceFragment = this;
                str3 = str4;
            } else if (i11 == 3) {
                i10 = 4;
                obj = null;
                mountPlaceFragment = this;
                str3 = str5;
                str = null;
            } else if (i11 == 4) {
                str = null;
                i10 = 4;
                obj = null;
                mountPlaceFragment = this;
                str3 = str6;
            }
            BaseMvvmFragment.Z0(mountPlaceFragment, str2, str3, str, i10, obj);
        }
        str = null;
        i10 = 4;
        obj = null;
        mountPlaceFragment = this;
        BaseMvvmFragment.Z0(mountPlaceFragment, str2, str3, str, i10, obj);
    }
}
