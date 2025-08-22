package com.tplink.apps.feature.parentalcontrols.onthego.view.profile;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.advancedsetting.ManageAppGuideFragment;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.toast.TPToast;
import com.tplink.nbu.bean.kidshield.TerminalInfoBean;
import i8.a;
import i8.x;
import sb.c;
import sb.d;

public class OnTheGoProfileRemoveGuideActivity extends BaseMvvmActivity<a> {
    public static final String W = "profile_name";
    public static final String X = "advanced_status";
    private static final int Y = 1;
    private static final int Z = 2;

    /* renamed from: b1  reason: collision with root package name */
    private static final int f37949b1 = 3;
    private int M = 1;
    private String P = "";
    private String Q = TerminalInfoBean.AdvancedStatus.SUPERVISED;
    private c S;

    private void p2() {
        Intent intent = getIntent();
        if (intent != null) {
            Bundle extras = intent.getExtras();
            if (!(extras == null || extras.getString(W) == null)) {
                this.P = extras.getString(W);
            }
            if (extras != null && extras.getString(X) != null) {
                this.Q = extras.getString(X);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(x xVar, View view) {
        if (this.S == null) {
            this.S = new c();
        }
        if (!this.S.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileRemoveGuideActivity", "lambda$showShareLinkDlg$5", new Object[]{view}))) {
            ClipboardManager clipboardManager = (ClipboardManager) getSystemService("clipboard");
            ClipData newPlainText = ClipData.newPlainText("link", xVar.f48191e.getText());
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(newPlainText);
            }
            TPToast.r(this, new v1());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(x xVar, View view) {
        if (this.S == null) {
            this.S = new c();
        }
        if (!this.S.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileRemoveGuideActivity", "lambda$showShareLinkDlg$6", new Object[]{view}))) {
            com.tplink.libtputility.platform.a.w(this, getString(c.k.common_share), xVar.f48191e.getText().toString());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(TPModalBottomSheet tPModalBottomSheet, View view) {
        x a10 = x.a(view);
        a10.f48195i.setText(c.f.kid_shield_desktop_download_title);
        a10.f48194h.setVisibility(0);
        a10.f48191e.setText(ManageAppGuideFragment.f37651w);
        a10.f48188b.setOnClickListener(new t1(this, a10));
        a10.f48193g.setOnClickListener(new u1(this, a10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileRemoveGuideActivity", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileRemoveGuideActivity", "lambda$subscribeViewModel$1", new Object[]{view}))) {
            y2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileRemoveGuideActivity", "lambda$subscribeViewModel$2", new Object[]{view}))) {
            int i10 = this.M;
            if (i10 == 1) {
                finish();
            } else if (i10 == 2) {
                z2(1);
            } else if (i10 == 3) {
                z2(2);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(View view) {
        if (this.S == null) {
            this.S = new sb.c();
        }
        if (!this.S.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileRemoveGuideActivity", "lambda$subscribeViewModel$3", new Object[]{view}))) {
            int i10 = this.M;
            if (i10 == 1) {
                z2(2);
            } else if (i10 == 2) {
                z2(3);
            } else if (i10 == 3) {
                y2();
            }
        }
    }

    private void y2() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.HALF_SCREEN).A(c.f.mp_svg_nav_info).z(false).m(c.f.mp_svg_nav_cross).j(c.k.common_close).f(c.d.sheet_kid_shield_share_link).g(new s1(this)).L(B0(), "TPModalBottomSheet");
    }

    private void z2(int i10) {
        int i11;
        Button button;
        int i12 = 8;
        ((a) this.J).f47975e.setVisibility(i10 == 1 ? 0 : 8);
        ((a) this.J).f47976f.setVisibility(i10 == 2 ? 0 : 8);
        ConstraintLayout constraintLayout = ((a) this.J).f47977g;
        if (i10 == 3) {
            i12 = 0;
        }
        constraintLayout.setVisibility(i12);
        if (i10 != 1) {
            if (i10 == 2) {
                ((a) this.J).f47990t.f22378b.setNavigationIcon(c.f.mp_svg_nav_arrow_start);
                button = ((a) this.J).f47974d;
                i11 = c.k.iot_lights_device_not_compatible_continue_text;
            } else if (i10 == 3) {
                ((a) this.J).f47990t.f22378b.setNavigationIcon(c.f.mp_svg_nav_arrow_start);
                button = ((a) this.J).f47974d;
                i11 = c.k.common_ok;
            }
            button.setText(i11);
            ((a) this.J).f47989s.setVisibility(4);
        } else {
            ((a) this.J).f47990t.f22378b.setNavigationIcon(c.f.mp_svg_nav_cross);
            ((a) this.J).f47979i.setText(TerminalInfoBean.AdvancedStatus.PRESUPERVISED.equals(this.Q) ? c.f.kid_shield_ios_remove_guide_pre_supervised_note : c.f.kid_shield_ios_remove_guide_note);
            ((a) this.J).f47974d.setText(c.k.iot_lights_device_not_compatible_continue_text);
            ((a) this.J).f47989s.setVisibility(0);
        }
        this.M = i10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        f1(((a) this.J).f47990t.f22378b);
        ((a) this.J).f47990t.f22378b.setNavigationIcon(c.f.mp_svg_nav_cross);
        p2();
        z2(1);
        ((a) this.J).f47982l.setText(getString(c.f.kid_shield_ios_remove_guide_pc_tips_2, new Object[]{this.P}));
        ((a) this.J).f47989s.setOnClickListener(new w1(this));
        ((a) this.J).f47984n.setOnClickListener(new x1(this));
        ((a) this.J).f47990t.f22378b.setNavigationOnClickListener(new y1(this));
        ((a) this.J).f47974d.setOnClickListener(new z1(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: o2 */
    public a t1(@Nullable Bundle bundle) {
        return a.c(getLayoutInflater());
    }
}
