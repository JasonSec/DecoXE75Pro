package com.tplink.tpm5.component.parentalcontrol.tm.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.bumptech.glide.k;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.design.dialog.b;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.view.base.ParentControlTMContainerActivity;
import com.tplink.tpm5.component.parentalcontrol.tm.view.client.ParentControlTMClientEditActivity;
import com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.f0;
import com.tplink.tpm5.widget.AppBarStateChangeListener;
import g8.b1;
import g8.g;
import java.io.File;
import org.jetbrains.annotations.Nullable;
import sb.c;

public class ParentControlTMProfileInfoActivity extends BaseActivity {
    public static final String Z = "tm_owner_client_list";
    /* access modifiers changed from: private */
    public g Q;
    private b1 S;
    private f0 W;
    private OwnerBean X;
    private c Y;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f75892a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel[] r0 = com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f75892a = r0
                com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel r1 = com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel.TYKE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f75892a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel r1 = com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel.PRE_TEEN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f75892a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel r1 = com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel.TEEN     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f75892a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel r1 = com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel.ADULT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.tm.view.ParentControlTMProfileInfoActivity.a.<clinit>():void");
        }
    }

    private void A2() {
        Bundle extras;
        Intent intent = getIntent();
        if (!(intent == null || (extras = intent.getExtras()) == null)) {
            this.X = (OwnerBean) extras.getSerializable(ParentControlTMProfileSettingFragment.M4);
        }
        if (this.X == null) {
            finish();
        }
    }

    private String B2(int i10, int i11) {
        return "(" + getString(R.string.parent_control_tm_filter_level, new Object[]{z2(i10, i11)}) + ")";
    }

    private void C2(int i10) {
        Intent intent = new Intent(this, ParentControlTMContainerActivity.class);
        intent.putExtra(ParentControlTMProfileSettingFragment.M4, this.X);
        intent.putExtra("page_state", i10);
        startActivity(intent);
    }

    private void D2() {
        ParentControlTMProfileSettingFragment y42 = ParentControlTMProfileSettingFragment.y4(this.X);
        y42.D4(new h(this));
        y42.show(B0(), ParentControlTMProfileSettingFragment.class.getName());
    }

    private void E2() {
        this.W.y0(this.X);
        Intent intent = new Intent(this, ParentControlTMClientEditActivity.class);
        intent.putExtra(ParentControlTMProfileSettingFragment.M4, this.X);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public void F2(Boolean bool) {
        b.d();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            finish();
        } else {
            d.w(getString(R.string.common_failed), this.Q.getRoot());
        }
    }

    private void G2() {
        com.tplink.design.util.accessibility.g.g(this.Q.f47275g).g();
    }

    private void H2() {
        this.Q.f47270b.e(new AppBarStateChangeListener() {
            public void onStateChanged(AppBarLayout appBarLayout, AppBarStateChangeListener.State state, int i10) {
                float abs = ((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange());
                ParentControlTMProfileInfoActivity.this.Q.f47273e.setAlpha(abs);
                ParentControlTMProfileInfoActivity.this.Q.f47275g.setAlpha(1.0f - abs);
                if (i10 > 0) {
                    float f10 = 1.0f + abs;
                    ParentControlTMProfileInfoActivity.this.Q.f47276h.setScaleX(f10);
                    ParentControlTMProfileInfoActivity.this.Q.f47276h.setScaleY(f10);
                    ParentControlTMProfileInfoActivity.this.Q.f47277i.setTranslationY(20.0f * abs);
                    ParentControlTMProfileInfoActivity.this.Q.f47277i.setTextSize((abs * 3.0f) + 17.0f);
                } else if (i10 < 0) {
                    float f11 = 1.0f - (0.26f * abs);
                    ParentControlTMProfileInfoActivity.this.Q.f47276h.setScaleX(f11);
                    ParentControlTMProfileInfoActivity.this.Q.f47276h.setScaleY(f11);
                    ParentControlTMProfileInfoActivity.this.Q.f47277i.setTranslationY(-20.0f * abs);
                    ParentControlTMProfileInfoActivity.this.Q.f47277i.setTextSize(20.0f - (abs * 3.0f));
                }
            }
        });
    }

    private void I2() {
        if (this.W.Z(this.X)) {
            this.S.f47158k.setEndIcon((int) R.drawable.shape_circle_network_error);
        } else {
            this.S.f47158k.setEndIcon((Drawable) null);
        }
        W2();
        Z2();
        Y2();
        boolean z10 = true;
        X2(this.X.getBedTimeBean() != null && this.X.getBedTimeBean().isSetupSchoolNightBedTime(), this.X.getBedTimeBean() != null && this.X.getBedTimeBean().isSetupWeekendNightBedTime());
        boolean z11 = this.X.getTimeLimitBean() != null && this.X.getTimeLimitBean().isWorkdayLimitTime();
        if (this.X.getTimeLimitBean() == null || !this.X.getTimeLimitBean().isWeekendLimitTime()) {
            z10 = false;
        }
        a3(z11, z10);
        this.S.f47160m.setVisibility(8);
        this.S.f47166s.K(false);
        this.S.f47166s.getEndIcon().setVisibility(8);
        this.Q.f47275g.setOnClickListener(new m(this));
        this.S.f47158k.setOnClickListener(new n(this));
        this.S.f47156i.setTitleText((int) R.string.parent_control_tm_block_title);
        this.S.f47156i.setOnClickListener(new o(this));
        this.S.f47159l.setOnClickListener(new p(this));
        this.S.f47154g.setOnClickListener(new q(this));
        this.S.f47166s.setOnClickListener(new r(this));
        this.S.f47161n.setOnClickListener(new i(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(String str) {
        this.X.setName(str);
        W2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/ParentControlTMProfileInfoActivity", "lambda$initView$1", new Object[]{view}))) {
            D2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/ParentControlTMProfileInfoActivity", "lambda$initView$2", new Object[]{view}))) {
            E2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/ParentControlTMProfileInfoActivity", "lambda$initView$3", new Object[]{view}))) {
            C2(2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/ParentControlTMProfileInfoActivity", "lambda$initView$4", new Object[]{view}))) {
            C2(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/ParentControlTMProfileInfoActivity", "lambda$initView$5", new Object[]{view}))) {
            C2(3);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/ParentControlTMProfileInfoActivity", "lambda$initView$6", new Object[]{view}))) {
            C2(4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/ParentControlTMProfileInfoActivity", "lambda$initView$7", new Object[]{view}))) {
            V2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(OwnerBean ownerBean) {
        if (ownerBean != null && !TextUtils.isEmpty(ownerBean.getOwnerId()) && ownerBean.getOwnerId().equals(this.X.getOwnerId())) {
            this.X = ownerBean;
            I2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(DialogInterface dialogInterface, int i10) {
        b.n(this, (Integer) null, (CharSequence) null);
        this.W.t0(this.X.getOwnerId());
    }

    private String T2(int i10) {
        if (i10 <= 1) {
            return getString(R.string.parent_control_website_block_num_single, new Object[]{Integer.valueOf(i10)});
        }
        return getString(R.string.parent_control_website_block_num_multi, new Object[]{Integer.valueOf(i10)});
    }

    private void U2() {
        this.W.S().j(this, new j(this));
        this.W.M().j(this, new k(this));
    }

    private void V2() {
        new x2.b(this, 2132017987).d(true).K(getString(R.string.family_care_delete_title, new Object[]{this.X.getName()})).n(getString(R.string.family_care_delete_tip, new Object[]{this.X.getName()})).B(R.string.common_delete, new l(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void W2() {
        k<Drawable> G;
        String x10 = this.W.x(this.X.getOwnerId());
        if (x10 != null) {
            if ("custom".equals(x10) || "default".equals(x10)) {
                String C = this.W.C(this.X.getOwnerId());
                Bitmap c10 = C != null ? f7.a.c(this, new File(C)) : null;
                G = c10 != null ? com.bumptech.glide.c.H(this).l(c10) : com.bumptech.glide.c.H(this).p(Integer.valueOf(com.tplink.apps.feature.parentalcontrols.athome.utils.a.i("default")));
            } else {
                G = com.bumptech.glide.c.H(this).p(Integer.valueOf(com.tplink.apps.feature.parentalcontrols.athome.utils.a.i(x10)));
            }
            ((k) ((k) G.z0(com.tplink.libtputility.platform.a.b(this, 76.0f))).k()).u1(this.Q.f47276h);
        }
        this.Q.f47277i.setText(this.X.getName());
        int size = this.W.u(this.X.getClientBean()).size();
        this.S.f47158k.getTitle().setText(size == 1 ? getString(R.string.qos_device_connt_unit, new Object[]{Integer.valueOf(size)}) : getString(R.string.qos_devices_connt_unit, new Object[]{Integer.valueOf(size)}));
    }

    private void X2(boolean z10, boolean z11) {
        String str;
        boolean Y2 = this.W.Y();
        if (!z10 || !z11) {
            str = z11 ? getString(R.string.family_care_time_mode_weekends) : z10 ? Y2 ? getString(R.string.parent_control_time_limit_bedtime_school_night) : getString(R.string.parent_control_time_control_workday) : getString(R.string.common_off);
        } else {
            Object[] objArr = new Object[2];
            objArr[0] = Y2 ? getString(R.string.parent_control_time_limit_bedtime_school_night) : getString(R.string.parent_control_time_control_workday);
            objArr[1] = getString(R.string.family_care_time_mode_weekends);
            str = String.format("%s & %s", objArr);
        }
        this.S.f47154g.setContentText(str);
    }

    private void Y2() {
        if (this.X.getFilterLevelDetailBean() == null || this.X.getFilterLevelDetailBean().getWebsiteList().isEmpty()) {
            this.S.f47156i.setContentText((int) R.string.m6_iot_space_detail_display_none);
        } else {
            this.S.f47156i.setContentText(T2(this.X.getFilterLevelDetailBean().getWebsiteList().size()));
        }
    }

    private void Z2() {
        String str;
        TPTwoLineItemView tPTwoLineItemView;
        if (this.X.getFilterLevel() != null) {
            int i10 = a.f75892a[this.X.getFilterLevel().ordinal()];
            if (i10 == 1) {
                tPTwoLineItemView = this.S.f47159l;
                str = getString(R.string.parent_control_tm_filter_level_tyke, new Object[]{B2(0, 7)});
            } else if (i10 == 2) {
                tPTwoLineItemView = this.S.f47159l;
                str = getString(R.string.parent_control_tm_filter_level_pre_teen, new Object[]{B2(8, 12)});
            } else if (i10 == 3) {
                tPTwoLineItemView = this.S.f47159l;
                str = getString(R.string.parent_control_tm_filter_level_teen, new Object[]{B2(13, 17)});
            } else if (i10 == 4) {
                this.S.f47159l.setContentText(getString(R.string.parent_control_tm_filter_level_adult, new Object[]{"(" + getString(R.string.parent_control_tm_filter_level, new Object[]{"18+"}) + ")"}));
                return;
            } else {
                return;
            }
            tPTwoLineItemView.setContentText(str);
        }
    }

    private void a3(boolean z10, boolean z11) {
        this.S.f47166s.setContentText((!z10 || !z11) ? z11 ? R.string.family_care_time_mode_weekends : z10 ? R.string.parent_control_time_control_workday : R.string.common_off : R.string.family_care_time_mode_workday);
    }

    private String z2(int i10, int i11) {
        return getString(R.string.homecare_report_date_with_dash, new Object[]{Integer.toString(i10), Integer.toString(i11)});
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.W = (f0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(f0.class);
        I2();
        U2();
        G2();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        OwnerBean ownerBean = this.X;
        if (ownerBean != null && ownerBean.getOwnerId() != null) {
            this.W.s0(this.X.getOwnerId());
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        g c10 = g.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        this.Q.f47272d.setLayoutResource(R.layout.layout_parent_control_info_pro);
        this.S = b1.a(this.Q.f47272d.inflate());
        H2();
        A2();
    }
}
