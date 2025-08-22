package com.tplink.lib.networktoolsbox.ui.guiding.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.h;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.adapter.GuidePlacesListAdapter;
import com.tplink.lib.networktoolsbox.common.base.BaseFragment;
import com.tplink.lib.networktoolsbox.common.utils.e;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.guiding.viewModel.GuideViewModel;
import gm.l;
import ic.t0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b&\u0010'J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J$\u0010\u0011\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0015H\u0016J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016R\u001b\u0010 \u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroPermissionFragment;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lic/t0;", "Lkotlin/d1;", "S0", "R0", "V0", "X0", "T0", "Q0", "U0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "N0", "G0", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "Lcom/tplink/lib/networktoolsbox/ui/guiding/viewModel/GuideViewModel;", "f", "Lkotlin/p;", "P0", "()Lcom/tplink/lib/networktoolsbox/ui/guiding/viewModel/GuideViewModel;", "mViewModel", "Lcom/tplink/lib/networktoolsbox/common/adapter/GuidePlacesListAdapter;", "g", "O0", "()Lcom/tplink/lib/networktoolsbox/common/adapter/GuidePlacesListAdapter;", "adapter", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class GuideIntroPermissionFragment extends BaseFragment<t0> {

    /* renamed from: h  reason: collision with root package name */
    private static c f54312h;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f54313f = r.a(new GuideIntroPermissionFragment$mViewModel$2(this));
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f54314g = r.a(new GuideIntroPermissionFragment$adapter$2(this));

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroPermissionFragment$a", "Lcom/alibaba/android/arouter/facade/callback/NavigationCallback;", "Lcom/alibaba/android/arouter/facade/Postcard;", "postcard", "Lkotlin/d1;", "onLost", "onFound", "onInterrupt", "onArrival", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements NavigationCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ GuideIntroPermissionFragment f54315a;

        a(GuideIntroPermissionFragment guideIntroPermissionFragment) {
            this.f54315a = guideIntroPermissionFragment;
        }

        public void onArrival(@Nullable Postcard postcard) {
            FragmentActivity activity = this.f54315a.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }

        public void onFound(@Nullable Postcard postcard) {
        }

        public void onInterrupt(@Nullable Postcard postcard) {
        }

        public void onLost(@Nullable Postcard postcard) {
        }
    }

    public static final /* synthetic */ t0 J0(GuideIntroPermissionFragment guideIntroPermissionFragment) {
        return (t0) guideIntroPermissionFragment.u0();
    }

    private final GuidePlacesListAdapter O0() {
        return (GuidePlacesListAdapter) this.f54314g.getValue();
    }

    /* access modifiers changed from: private */
    public final GuideViewModel P0() {
        return (GuideViewModel) this.f54313f.getValue();
    }

    /* access modifiers changed from: private */
    public final void Q0() {
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        Context context = getContext();
        intent.setData(Uri.fromParts("package", context != null ? context.getPackageName() : null, (String) null));
        startActivity(intent);
    }

    private final void R0() {
        ((t0) u0()).f66823c.setAdapter(O0());
        Resources resources = getResources();
        int i10 = c.g.tools_dp_10;
        int e10 = h.e(getResources(), c.f.tools_transparent, (Resources.Theme) null);
        ((t0) u0()).f66823c.addItemDecoration(new e.b().j((int) resources.getDimension(i10), e10, (int) getResources().getDimension(i10)).l((int) getResources().getDimension(i10)).i((int) getResources().getDimension(i10)).h());
    }

    private final void S0() {
        R0();
        V0();
    }

    private final void T0() {
        ExtensionKt.i(this, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, new GuideIntroPermissionFragment$requestPermission$1(this)).c(new GuideIntroPermissionFragment$requestPermission$2(this, shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION")));
    }

    /* access modifiers changed from: private */
    public final void U0() {
        P0().saveUserConfig();
        P0().setPPDialogShowed();
        com.alibaba.android.arouter.launcher.a.j().d("/landing/Main").navigation((Context) getActivity(), (NavigationCallback) new a(this));
    }

    private final void V0() {
        ((t0) u0()).f66822b.setOnClickListener(new d(this));
    }

    /* access modifiers changed from: private */
    public static final void W0(GuideIntroPermissionFragment guideIntroPermissionFragment, View view) {
        if (f54312h == null) {
            f54312h = new sb.c();
        }
        if (!f54312h.b(d.b("com/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroPermissionFragment", "setOnClickListener$lambda$0", new Object[]{view}))) {
            f0.p(guideIntroPermissionFragment, "this$0");
            if (guideIntroPermissionFragment.P0().getPermissionItemList().get(0).getChecked()) {
                guideIntroPermissionFragment.T0();
            } else {
                guideIntroPermissionFragment.U0();
            }
        }
    }

    private final void X0() {
        P0().getPermissionChecked().j(this, new e(new GuideIntroPermissionFragment$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void Y0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void G0(@Nullable Bundle bundle) {
        S0();
        X0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: N0 */
    public t0 o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        t0 d10 = t0.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        setHasOptionsMenu(true);
        d10.f66824d.setTitle((CharSequence) "");
        F0(d10.f66824d);
        return d10;
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        menuInflater.inflate(c.m.tools_menu_guide_skip, menu);
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() != c.i.menu_guide_skip) {
            return super.onOptionsItemSelected(menuItem);
        }
        U0();
        return true;
    }
}
