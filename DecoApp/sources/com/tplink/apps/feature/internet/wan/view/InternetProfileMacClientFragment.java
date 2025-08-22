package com.tplink.apps.feature.internet.wan.view;

import android.os.Bundle;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.internet.c;
import com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel;
import com.tplink.apps.feature.internet.wan.viewmodel.z;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import o7.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q7.g;
import sb.c;
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u000223B\u0007¢\u0006\u0004\b/\u00100J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u001a\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\"\u0010.\u001a\u00020(8\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00064"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetProfileMacClientFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lo7/k;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "Lkotlin/d1;", "A3", "E3", "I3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "z3", "q3", "L2", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "i0", "Lcom/tplink/apps/feature/internet/wan/view/InternetProfileMacClientFragment$b;", "listener", "G3", "Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "x2", "Lkotlin/p;", "C3", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "mViewModel", "Lq7/g;", "y2", "B3", "()Lq7/g;", "mAdapter", "", "O2", "Ljava/lang/String;", "mOriMac", "V2", "mSelectedMac", "w3", "Lcom/tplink/apps/feature/internet/wan/view/InternetProfileMacClientFragment$b;", "Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "D3", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "H3", "(Lcom/tplink/apps/feature/internet/wan/viewmodel/z;)V", "viewModelFactoryBuilder", "<init>", "()V", "M3", "a", "b", "internet_release"}, k = 1, mv = {1, 7, 1})
public final class InternetProfileMacClientFragment extends Hilt_InternetProfileMacClientFragment<k> implements TPModalBottomSheet.b {
    @NotNull
    private static final String E4 = "ori_selected_mac";
    @NotNull
    public static final a M3 = new a((u) null);
    private static c M4;
    @Inject
    public z E3;
    @Nullable
    private String O2;
    @Nullable
    private String V2;
    @Nullable

    /* renamed from: w3  reason: collision with root package name */
    private b f31511w3;
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f31512x2 = r.a(new InternetProfileMacClientFragment$mViewModel$2(this));
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    private final p f31513y2 = r.a(InternetProfileMacClientFragment$mAdapter$2.f31514a);

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetProfileMacClientFragment$a;", "", "", "mac", "Lcom/tplink/apps/feature/internet/wan/view/InternetProfileMacClientFragment;", "a", "ORI_SELECTED_MAC", "Ljava/lang/String;", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final InternetProfileMacClientFragment a(@Nullable String str) {
            Bundle bundle = new Bundle();
            bundle.putString(InternetProfileMacClientFragment.E4, str);
            InternetProfileMacClientFragment internetProfileMacClientFragment = new InternetProfileMacClientFragment();
            internetProfileMacClientFragment.setArguments(bundle);
            return internetProfileMacClientFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetProfileMacClientFragment$b;", "", "", "mac", "Lkotlin/d1;", "a", "internet_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@Nullable String str);
    }

    private final void A3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.O2 = arguments.getString(E4);
            this.V2 = null;
        }
    }

    /* access modifiers changed from: private */
    public final g B3() {
        return (g) this.f31513y2.getValue();
    }

    private final InternetProfileSettingViewModel C3() {
        return (InternetProfileSettingViewModel) this.f31512x2.getValue();
    }

    private final void E3() {
        ((k) Y2()).f33945b.setAdapter(B3());
        B3().k(this.O2);
        B3().j(new c2(this));
    }

    /* access modifiers changed from: private */
    public static final void F3(InternetProfileMacClientFragment internetProfileMacClientFragment, View view) {
        if (M4 == null) {
            M4 = new c();
        }
        boolean z10 = true;
        if (!M4.b(d.b("com/tplink/apps/feature/internet/wan/view/InternetProfileMacClientFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(internetProfileMacClientFragment, "this$0");
            String str = (String) view.getTag();
            internetProfileMacClientFragment.V2 = str;
            if (str == null || f0.g(str, internetProfileMacClientFragment.O2)) {
                z10 = false;
            }
            internetProfileMacClientFragment.h2(Boolean.valueOf(z10));
        }
    }

    private final void I3() {
        C3().b0().j(getViewLifecycleOwner(), new d2(new InternetProfileMacClientFragment$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void J3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    public final z D3() {
        z zVar = this.E3;
        if (zVar != null) {
            return zVar;
        }
        f0.S("viewModelFactoryBuilder");
        return null;
    }

    public final void G3(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f31511w3 = bVar;
    }

    public final void H3(@NotNull z zVar) {
        f0.p(zVar, "<set-?>");
        this.E3 = zVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.d.mp_wl_common_back));
        C2(Integer.valueOf(c.d.mp_wl_mac_clone_select_client));
        o2(Integer.valueOf(c.k.common_done));
        V1(this);
        S1(Integer.valueOf(c.C0296c.mp_wl_fragment_multiwan_param_select));
        h2(Boolean.FALSE);
    }

    public void i0(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        b bVar = this.f31511w3;
        if (bVar != null) {
            bVar.a(this.V2);
        }
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        A3();
        E3();
        I3();
        C3().Z();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: z3 */
    public k G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        k a10 = k.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}
