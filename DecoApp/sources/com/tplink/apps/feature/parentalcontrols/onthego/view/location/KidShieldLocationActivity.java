package com.tplink.apps.feature.parentalcontrols.onthego.view.location;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.w0;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.location.guide.KidShieldAuthorizationGuideFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.location.guide.KidShieldLocationGetFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.location.map.LocationMapFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.nbu.bean.kidshield.TerminalLocationBean;
import dagger.hilt.android.AndroidEntryPoint;
import i8.b;
import java.util.List;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class KidShieldLocationActivity extends a<b> {
    private OnTheGoProfileDetailViewModel S;
    private c W;

    private void A2() {
        C2(KidShieldLocationGetFragment.N1(this.S.M4(), this.S.T4()));
    }

    private void B2(TerminalLocationBean terminalLocationBean) {
        List<Fragment> I0 = B0().I0();
        if (I0.isEmpty() || !(I0.get(0) instanceof LocationMapFragment)) {
            C2(LocationMapFragment.b2(this.S.M4(), this.S.T4()));
        } else {
            ((LocationMapFragment) I0.get(0)).e2(terminalLocationBean, false);
        }
    }

    private void q2() {
        if (getIntent() != null) {
            if (getIntent().getStringExtra(AtHomeBaseActivity.S) != null) {
                this.S.c5(getIntent().getStringExtra(AtHomeBaseActivity.S));
            }
            if (getIntent().getStringExtra(OnTheGoBaseFragment.f37725o) != null) {
                this.S.e5(getIntent().getStringExtra(OnTheGoBaseFragment.f37725o));
            }
        }
    }

    private void r2() {
        ((b) this.J).f48000c.f22378b.setTitle(c.k.iot_location_title);
        TerminalLocationBean V4 = this.S.V4();
        k f10 = this.S.W4().f();
        if (f10 == null || f10.h()) {
            if (V4 == null || n0.a(V4.getTimestamp(), System.currentTimeMillis()) >= 10) {
                A2();
                return;
            }
        } else if (this.S.f5() || V4 == null) {
            z2();
            return;
        }
        B2(V4);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(View view) {
        if (this.W == null) {
            this.W = new sb.c();
        }
        if (!this.W.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/location/KidShieldLocationActivity", "lambda$showLocationAccessGuideFragment$3", new Object[]{view}))) {
            A2();
            this.S.U4(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(View view) {
        if (this.W == null) {
            this.W = new sb.c();
        }
        if (!this.W.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/location/KidShieldLocationActivity", "lambda$showLocationErrorFragment$2", new Object[]{view}))) {
            if (this.S.f5()) {
                y2();
                return;
            }
            A2();
            this.S.U4(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(k kVar) {
        if (!kVar.h()) {
            if (!this.S.f5() && this.S.V4() != null) {
                B2(this.S.V4());
            } else {
                z2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(Boolean bool) {
        if (!Boolean.TRUE.equals(bool)) {
            return;
        }
        if (this.S.V4() == null) {
            z2();
        } else {
            B2(this.S.V4());
        }
    }

    private void x2() {
        new TPModalBottomSheet.Builder().A(c.f.mp_svg_nav_cross).x(c.k.common_close).h(false).f(c.d.sheet_location_help).g(new e()).u(TPModalBottomSheet.ScreenType.FULL_SCREEN).L(B0(), "");
    }

    private void y2() {
        KidShieldAuthorizationGuideFragment D3 = KidShieldAuthorizationGuideFragment.D3(this.S.M4(), this.S.T4());
        D3.E3(new d(this));
        D3.show(B0(), KidShieldAuthorizationGuideFragment.class.getSimpleName());
    }

    private void z2() {
        KidShieldLocationErrorFragment K1 = KidShieldLocationErrorFragment.K1(this.S.M4(), this.S.T4());
        K1.L1(new f(this));
        C2(K1);
    }

    public void C2(Fragment fragment) {
        if (fragment != null) {
            B0().u().C(c.C0331c.fragment, fragment).s();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        OnTheGoProfileDetailViewModel onTheGoProfileDetailViewModel = (OnTheGoProfileDetailViewModel) new w0(this).a(OnTheGoProfileDetailViewModel.class);
        this.S = onTheGoProfileDetailViewModel;
        onTheGoProfileDetailViewModel.W4().j(this, new b(this));
        this.S.S4().j(this, new c(this));
        q2();
        r2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_help, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == c.g.menu_item_help) {
            x2();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: p2 */
    public b t1(@Nullable Bundle bundle) {
        return b.c(getLayoutInflater());
    }
}
