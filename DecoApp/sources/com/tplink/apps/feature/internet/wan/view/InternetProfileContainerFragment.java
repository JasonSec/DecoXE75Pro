package com.tplink.apps.feature.internet.wan.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.internet.wan.model.IPTVInfo;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.internet.c;
import com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel;
import com.tplink.apps.feature.internet.wan.viewmodel.z;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import o7.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 B2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002CDB\u0007¢\u0006\u0004\b@\u0010AJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0007H\u0002J\u001a\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0014J\u000e\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001dR\u001b\u0010%\u001a\u00020 8BX\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\"\u00102\u001a\u00020+8\u0006@\u0006X.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001b\u00107\u001a\u0002038BX\u0002¢\u0006\f\n\u0004\b4\u0010\"\u001a\u0004\b5\u00106R\u001b\u0010;\u001a\u0002088BX\u0002¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b9\u0010:R\u001b\u0010?\u001a\u00020<8BX\u0002¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b=\u0010>¨\u0006E"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetProfileContainerFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lo7/e;", "Lkotlin/d1;", "E3", "M3", "S3", "", "newPageState", "L3", "Landroidx/fragment/app/Fragment;", "fragment", "W3", "K3", "P3", "errorCode", "R3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "D3", "q3", "L2", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "", "m", "Lcom/tplink/apps/feature/internet/wan/view/InternetProfileContainerFragment$b;", "listener", "N3", "Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "x2", "Lkotlin/p;", "I3", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "mViewModel", "y2", "Landroidx/fragment/app/Fragment;", "mCurrentFragment", "O2", "Lcom/tplink/apps/feature/internet/wan/view/InternetProfileContainerFragment$b;", "Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "V2", "Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "J3", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "O3", "(Lcom/tplink/apps/feature/internet/wan/viewmodel/z;)V", "viewModelFactoryBuilder", "Lcom/tplink/apps/feature/internet/wan/view/InternetProfileNameFragment;", "w3", "G3", "()Lcom/tplink/apps/feature/internet/wan/view/InternetProfileNameFragment;", "mNameFragment", "Lcom/tplink/apps/feature/internet/wan/view/InternetProfileSettingFragment;", "H3", "()Lcom/tplink/apps/feature/internet/wan/view/InternetProfileSettingFragment;", "mProfileSettingFragment", "Lcom/tplink/apps/feature/internet/wan/view/InternetIPTVVlanSettingFragment;", "F3", "()Lcom/tplink/apps/feature/internet/wan/view/InternetIPTVVlanSettingFragment;", "mIPTVSettingFragment", "<init>", "()V", "E4", "a", "b", "internet_release"}, k = 1, mv = {1, 7, 1})
public class InternetProfileContainerFragment extends Hilt_InternetProfileContainerFragment<e> {
    @NotNull
    public static final a E4 = new a((u) null);
    @NotNull
    public static final String G5 = "currentProfile";
    public static final int G6 = 1;
    @NotNull
    public static final String M4 = "isCreate";
    public static final int M5 = 0;
    public static final int P7 = 2;
    public static final int P9 = 4;
    @NotNull
    public static final String S4 = "isReadOnly";
    public static final int S7 = 3;

    /* renamed from: cc  reason: collision with root package name */
    public static final int f31500cc = 6;

    /* renamed from: dc  reason: collision with root package name */
    public static final int f31501dc = 7;

    /* renamed from: pc  reason: collision with root package name */
    public static final int f31502pc = 8;

    /* renamed from: sa  reason: collision with root package name */
    public static final int f31503sa = 5;
    @NotNull
    private final p E3 = r.a(InternetProfileContainerFragment$mProfileSettingFragment$2.f31509a);
    @NotNull
    private final p M3 = r.a(InternetProfileContainerFragment$mIPTVSettingFragment$2.f31507a);
    @Nullable
    private b O2;
    @Inject
    public z V2;
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    private final p f31504w3 = r.a(InternetProfileContainerFragment$mNameFragment$2.f31508a);
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f31505x2 = r.a(new InternetProfileContainerFragment$mViewModel$2(this));
    @Nullable

    /* renamed from: y2  reason: collision with root package name */
    private Fragment f31506y2;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005R\u0014\u0010\n\u001a\u00020\t8\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8\u0006XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u000e8\u0006XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u000e8\u0006XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u000e8\u0006XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u000e8\u0006XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010R\u0014\u0010\u0018\u001a\u00020\u000e8\u0006XT¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetProfileContainerFragment$a;", "", "", "isCreate", "isReadOnly", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "currentProfile", "Lcom/tplink/apps/feature/internet/wan/view/InternetProfileContainerFragment;", "a", "", "CURRENT_PROFILE", "Ljava/lang/String;", "IS_CREATE", "IS_READ_ONLY", "", "PAGE_STATE_IPTV_CREATE", "I", "PAGE_STATE_IPTV_EDIT", "PAGE_STATE_IPTV_READ_ONLY", "PAGE_STATE_NAME_CREATE", "PAGE_STATE_NAME_EDIT_DIAL", "PAGE_STATE_NAME_EDIT_NON_DIAL", "PAGE_STATE_PROFILE_CREATE", "PAGE_STATE_PROFILE_EDIT", "PAGE_STATE_PROFILE_READ_ONLY", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final InternetProfileContainerFragment a(boolean z10, boolean z11, @Nullable InternetMultiWanProfile internetMultiWanProfile) {
            Bundle bundle = new Bundle();
            bundle.putBoolean(InternetProfileContainerFragment.M4, z10);
            bundle.putBoolean(InternetProfileContainerFragment.S4, z11);
            if (internetMultiWanProfile != null) {
                bundle.putSerializable(InternetProfileContainerFragment.G5, internetMultiWanProfile);
            }
            InternetProfileContainerFragment internetProfileContainerFragment = new InternetProfileContainerFragment();
            internetProfileContainerFragment.setArguments(bundle);
            return internetProfileContainerFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetProfileContainerFragment$b;", "", "Lkotlin/d1;", "a", "internet_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a();
    }

    private final void E3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            I3().Y0(arguments.getBoolean(M4));
            I3().a1(arguments.getBoolean(S4));
            I3().Z0((InternetMultiWanProfile) arguments.getSerializable(G5));
        }
    }

    private final InternetIPTVVlanSettingFragment F3() {
        return (InternetIPTVVlanSettingFragment) this.M3.getValue();
    }

    private final InternetProfileNameFragment G3() {
        return (InternetProfileNameFragment) this.f31504w3.getValue();
    }

    private final InternetProfileSettingFragment H3() {
        return (InternetProfileSettingFragment) this.E3.getValue();
    }

    private final InternetProfileSettingViewModel I3() {
        return (InternetProfileSettingViewModel) this.f31505x2.getValue();
    }

    /* access modifiers changed from: private */
    public final void K3() {
        if ((!I3().I0() || I3().H0()) && !I3().o0()) {
            dismiss();
        } else {
            P3();
        }
    }

    /* access modifiers changed from: private */
    public final void L3(int i10) {
        Fragment fragment;
        com.tplink.libtputility.platform.a.m(requireActivity());
        switch (i10) {
            case 0:
            case 1:
            case 2:
                fragment = G3();
                break;
            case 3:
            case 4:
            case 5:
                fragment = H3();
                break;
            case 6:
            case 7:
            case 8:
                fragment = F3();
                break;
            default:
                return;
        }
        W3(fragment);
    }

    private final void M3() {
        Fragment H3;
        if (I3().o0()) {
            H3 = G3();
        } else {
            if (I3().D0()) {
                IPTVInfo iptvInfo = I3().g0().getIptvInfo();
                if (!f0.g(iptvInfo != null ? iptvInfo.getType() : null, "nat")) {
                    H3 = F3();
                }
            }
            H3 = H3();
        }
        W3(H3);
    }

    private final void P3() {
        new x2.b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).B(c.d.mp_wl_common_keep_editing, (DialogInterface.OnClickListener) null).r(c.d.mp_wl_common_discard, new w1(this)).m(c.d.mp_wl_common_discard_changes).O();
    }

    /* access modifiers changed from: private */
    public static final void Q3(InternetProfileContainerFragment internetProfileContainerFragment, DialogInterface dialogInterface, int i10) {
        f0.p(internetProfileContainerFragment, "this$0");
        com.tplink.libtputility.platform.a.m(internetProfileContainerFragment.requireActivity());
        internetProfileContainerFragment.dismiss();
    }

    /* access modifiers changed from: private */
    public final void R3(int i10) {
        TPSnackBar.Companion companion = TPSnackBar.f46707y;
        Window window = requireDialog().getWindow();
        f0.m(window);
        View decorView = window.getDecorView();
        f0.o(decorView, "requireDialog().window!!.decorView");
        String string = getString(r7.a.b(i10));
        f0.o(string, "getString(errorCode.getErrorToastResourceId())");
        companion.b(decorView, string, InternetProfileContainerFragment$showErrorToast$1.f31510a);
    }

    private final void S3() {
        I3().R().j(getViewLifecycleOwner(), new x1(new InternetProfileContainerFragment$subscribeToViewModel$1(this)));
        I3().h0().j(getViewLifecycleOwner(), new y1(new InternetProfileContainerFragment$subscribeToViewModel$2(this)));
        I3().X().j(getViewLifecycleOwner(), new z1(new InternetProfileContainerFragment$subscribeToViewModel$3(this)));
        I3().m0();
    }

    /* access modifiers changed from: private */
    public static final void T3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void U3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void V3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void W3(Fragment fragment) {
        if (fragment != null) {
            Fragment fragment2 = this.f31506y2;
            if (fragment2 != null) {
                f0.m(fragment2);
                if (f0.g(fragment2.getClass(), fragment.getClass())) {
                    return;
                }
            }
            FragmentManager childFragmentManager = getChildFragmentManager();
            f0.o(childFragmentManager, "childFragmentManager");
            androidx.fragment.app.f0 u10 = childFragmentManager.u();
            f0.o(u10, "fragmentManager.beginTransaction()");
            Fragment fragment3 = this.f31506y2;
            if (fragment3 != null) {
                f0.m(fragment3);
                u10.y(fragment3);
            }
            String canonicalName = fragment.getClass().getCanonicalName();
            if (fragment.isAdded()) {
                u10.T(fragment);
            } else {
                u10.g(c.b.internet_profile_fragment_container, fragment, canonicalName);
            }
            this.f31506y2 = fragment;
            u10.q();
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: D3 */
    public e G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        e a10 = e.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    @NotNull
    public final z J3() {
        z zVar = this.V2;
        if (zVar != null) {
            return zVar;
        }
        f0.S("viewModelFactoryBuilder");
        return null;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        X1(false);
        R1(false);
        setCancelable(false);
        S1(Integer.valueOf(c.C0296c.mp_wl_fragment_internet_profile_setting));
        h2(Boolean.FALSE);
    }

    public final void N3(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.O2 = bVar;
    }

    public final void O3(@NotNull z zVar) {
        f0.p(zVar, "<set-?>");
        this.V2 = zVar;
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        Integer f10 = I3().h0().f();
        if (!((f10 != null && f10.intValue() == 5) || (f10 != null && f10.intValue() == 8))) {
            if (((f10 != null && f10.intValue() == 0) || (f10 != null && f10.intValue() == 4)) || (f10 != null && f10.intValue() == 7)) {
                K3();
            } else {
                if (f10 != null && f10.intValue() == 1) {
                    I3().V0(4);
                } else if (f10 != null && f10.intValue() == 2) {
                    I3().V0(7);
                } else {
                    if ((f10 != null && f10.intValue() == 3) || (f10 != null && f10.intValue() == 6)) {
                        I3().V0(0);
                    }
                }
                I3().f1(false, (String) null);
            }
            return true;
        }
        dismiss();
        return true;
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        f0.p(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        b bVar = this.O2;
        if (bVar != null) {
            bVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        E3();
        M3();
        S3();
    }
}
