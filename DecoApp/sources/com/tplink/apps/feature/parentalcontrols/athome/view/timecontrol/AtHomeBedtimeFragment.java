package com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b7.b;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.data.parentalcontrols.athome.model.d;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import dagger.hilt.android.AndroidEntryPoint;
import g8.d1;
import g8.e1;
import g8.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import sb.c;

@AndroidEntryPoint
public class AtHomeBedtimeFragment extends u2<k, AtHomeProfileDetailViewModel> {

    /* renamed from: z  reason: collision with root package name */
    private static final String f37093z = "bedtime_mode_off";

    /* renamed from: t  reason: collision with root package name */
    protected d f37094t;

    /* renamed from: u  reason: collision with root package name */
    private k f37095u;

    /* renamed from: v  reason: collision with root package name */
    private e1 f37096v;

    /* renamed from: w  reason: collision with root package name */
    private d1 f37097w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f37098x;

    /* renamed from: y  reason: collision with root package name */
    private c f37099y;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        if (this.f37099y == null) {
            this.f37099y = new c();
        }
        if (!this.f37099y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeBedtimeFragment", "lambda$initView$14", new Object[]{view}))) {
            Q2(40);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        if (this.f37099y == null) {
            this.f37099y = new c();
        }
        if (!this.f37099y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeBedtimeFragment", "lambda$initView$15", new Object[]{view}))) {
            x1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_BED_TIME);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.f37099y == null) {
            this.f37099y = new c();
        }
        if (!this.f37099y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeBedtimeFragment", "lambda$initView$2", new Object[]{view}))) {
            o2("workday");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.f37099y == null) {
            this.f37099y = new c();
        }
        if (!this.f37099y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeBedtimeFragment", "lambda$initView$3", new Object[]{view}))) {
            o2("custom");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.f37099y == null) {
            this.f37099y = new c();
        }
        if (!this.f37099y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeBedtimeFragment", "lambda$initView$4", new Object[]{view}))) {
            Q2(32);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view) {
        if (this.f37099y == null) {
            this.f37099y = new c();
        }
        if (!this.f37099y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeBedtimeFragment", "lambda$initView$5", new Object[]{view}))) {
            Q2(33);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(View view) {
        if (this.f37099y == null) {
            this.f37099y = new c();
        }
        if (!this.f37099y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeBedtimeFragment", "lambda$initView$6", new Object[]{view}))) {
            Q2(34);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(View view) {
        if (this.f37099y == null) {
            this.f37099y = new c();
        }
        if (!this.f37099y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeBedtimeFragment", "lambda$initView$7", new Object[]{view}))) {
            O2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(View view) {
        if (this.f37099y == null) {
            this.f37099y = new c();
        }
        if (!this.f37099y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeBedtimeFragment", "lambda$initView$8", new Object[]{view}))) {
            Q2(41);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(View view) {
        if (this.f37099y == null) {
            this.f37099y = new c();
        }
        if (!this.f37099y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeBedtimeFragment", "lambda$initView$9", new Object[]{view}))) {
            Q2(35);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(byte b10, byte b11) {
        a aVar = this.f36479k;
        if (aVar != null) {
            aVar.f1(Byte.valueOf(b10));
            this.f36479k.d1(Byte.valueOf(b11));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(byte b10) {
        a aVar = this.f36479k;
        if (aVar != null) {
            aVar.f1(Byte.valueOf(b10));
        }
    }

    public static AtHomeBedtimeFragment M2(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        AtHomeBedtimeFragment atHomeBedtimeFragment = new AtHomeBedtimeFragment();
        atHomeBedtimeFragment.setArguments(bundle);
        return atHomeBedtimeFragment;
    }

    private void N2(TPTwoLineItemView tPTwoLineItemView, boolean z10) {
        tPTwoLineItemView.setEnabled(!z10);
        tPTwoLineItemView.getTitle().setEnabled(!z10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00f3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void P2() {
        /*
            r5 = this;
            g8.k r0 = r5.f37095u
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f47355h
            boolean r0 = r0.I()
            r1 = 8
            r2 = 0
            if (r0 == 0) goto L_0x0025
            g8.k r0 = r5.f37095u
            com.tplink.design.text.TPTextView r0 = r0.f47362o
            R r3 = r5.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r3 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r3
            boolean r3 = r3.D0()
            if (r3 != 0) goto L_0x0021
            boolean r3 = r5.f37098x
            if (r3 == 0) goto L_0x0021
            r3 = r2
            goto L_0x0022
        L_0x0021:
            r3 = r1
        L_0x0022:
            r0.setVisibility(r3)
        L_0x0025:
            g8.k r0 = r5.f37095u
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f47350c
            boolean r0 = r0.I()
            if (r0 == 0) goto L_0x003d
            g8.k r0 = r5.f37095u
            com.tplink.design.text.TPTextView r0 = r0.f47362o
            boolean r3 = r5.f37098x
            if (r3 == 0) goto L_0x0039
            r3 = r2
            goto L_0x003a
        L_0x0039:
            r3 = r1
        L_0x003a:
            r0.setVisibility(r3)
        L_0x003d:
            g8.e1 r0 = r5.f37096v
            com.google.android.material.card.MaterialCardView r0 = r0.f47247f
            boolean r3 = r5.f37098x
            java.lang.String r4 = "workday"
            if (r3 == 0) goto L_0x0053
            R r3 = r5.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r3 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r3
            boolean r3 = r3.P2(r4)
            if (r3 == 0) goto L_0x0053
            r3 = r1
            goto L_0x0054
        L_0x0053:
            r3 = r2
        L_0x0054:
            r0.setVisibility(r3)
            g8.k r0 = r5.f37095u
            android.widget.TextView r0 = r0.f47361n
            r0.setVisibility(r2)
            g8.k r0 = r5.f37095u
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f47355h
            boolean r0 = r0.I()
            if (r0 == 0) goto L_0x008d
            g8.k r0 = r5.f37095u
            android.widget.TextView r0 = r0.f47361n
            boolean r3 = r5.f37098x
            if (r3 == 0) goto L_0x0083
            R r3 = r5.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r3 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r3
            boolean r3 = r3.P2(r4)
            if (r3 == 0) goto L_0x0083
            R r3 = r5.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r3 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r3
            int r3 = r3.l0()
            goto L_0x0085
        L_0x0083:
            int r3 = com.tplink.apps.feature.parentalcontrols.athome.c.h.mp_hs_parent_control_homecare_time_effect_bedtime_weekday
        L_0x0085:
            java.lang.String r3 = r5.H0(r3)
            r0.setText(r3)
            goto L_0x00b2
        L_0x008d:
            g8.k r0 = r5.f37095u
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f47350c
            boolean r0 = r0.I()
            if (r0 == 0) goto L_0x00ab
            g8.k r0 = r5.f37095u
            android.widget.TextView r0 = r0.f47361n
            boolean r3 = r5.f37098x
            if (r3 == 0) goto L_0x00a8
            R r3 = r5.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r3 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r3
            int r3 = r3.l0()
            goto L_0x0085
        L_0x00a8:
            int r3 = com.tplink.apps.feature.parentalcontrols.athome.c.h.mp_hs_parent_control_homecare_time_effect_bedtime_custom
            goto L_0x0085
        L_0x00ab:
            g8.k r0 = r5.f37095u
            android.widget.TextView r0 = r0.f47361n
            r0.setVisibility(r1)
        L_0x00b2:
            g8.k r0 = r5.f37095u
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f47355h
            android.widget.ImageView r0 = r0.getEndIcon()
            boolean r3 = r5.f37098x
            if (r3 == 0) goto L_0x00ca
            R r3 = r5.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r3 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r3
            boolean r3 = r3.P2(r4)
            if (r3 == 0) goto L_0x00ca
            r3 = r2
            goto L_0x00cb
        L_0x00ca:
            r3 = r1
        L_0x00cb:
            r0.setVisibility(r3)
            g8.k r0 = r5.f37095u
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f47350c
            android.widget.ImageView r0 = r0.getEndIcon()
            boolean r3 = r5.f37098x
            if (r3 == 0) goto L_0x00db
            r1 = r2
        L_0x00db:
            r0.setVisibility(r1)
            g8.e1 r0 = r5.f37096v
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f47246e
            boolean r1 = r5.f37098x
            r3 = 1
            if (r1 == 0) goto L_0x00f3
            R r1 = r5.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.P2(r4)
            if (r1 == 0) goto L_0x00f3
            r1 = r3
            goto L_0x00f4
        L_0x00f3:
            r1 = r2
        L_0x00f4:
            r5.N2(r0, r1)
            g8.e1 r0 = r5.f37096v
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f47248g
            boolean r1 = r5.f37098x
            if (r1 == 0) goto L_0x010a
            R r1 = r5.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.P2(r4)
            if (r1 == 0) goto L_0x010a
            r2 = r3
        L_0x010a:
            r5.N2(r0, r2)
            g8.d1 r0 = r5.f37097w
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f47218f
            boolean r1 = r5.f37098x
            r5.N2(r0, r1)
            g8.d1 r0 = r5.f37097w
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f47216d
            boolean r1 = r5.f37098x
            r5.N2(r0, r1)
            g8.d1 r0 = r5.f37097w
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f47220h
            boolean r1 = r5.f37098x
            r5.N2(r0, r1)
            g8.d1 r0 = r5.f37097w
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f47221i
            boolean r1 = r5.f37098x
            r5.N2(r0, r1)
            g8.d1 r0 = r5.f37097w
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f47219g
            boolean r1 = r5.f37098x
            r5.N2(r0, r1)
            g8.d1 r0 = r5.f37097w
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f47215c
            boolean r1 = r5.f37098x
            r5.N2(r0, r1)
            g8.d1 r0 = r5.f37097w
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f47217e
            boolean r1 = r5.f37098x
            r5.N2(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeBedtimeFragment.P2():void");
    }

    private void R2() {
        String string = getString(c.k.common_off);
        this.f37097w.f47218f.setContentText(r2(0) ? k2(this.f37094t.i(0), this.f37098x) : string);
        this.f37097w.f47216d.setContentText(r2(1) ? k2(this.f37094t.i(1), this.f37098x) : string);
        this.f37097w.f47220h.setContentText(r2(2) ? k2(this.f37094t.i(2), this.f37098x) : string);
        this.f37097w.f47221i.setContentText(r2(3) ? k2(this.f37094t.i(3), this.f37098x) : string);
        this.f37097w.f47219g.setContentText(r2(4) ? k2(this.f37094t.i(4), this.f37098x) : string);
        this.f37097w.f47215c.setContentText(r2(5) ? k2(this.f37094t.i(5), this.f37098x) : string);
        this.f37097w.f47217e.setContentText(r2(6) ? k2(this.f37094t.i(6), this.f37098x) : string);
        TPTwoLineItemView tPTwoLineItemView = this.f37097w.f47218f;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f37097w.f47218f.getTitle().getText());
        sb2.append(AppInfo.f17638o);
        sb2.append(r2(0) ? n2(this.f37094t.i(0)) : string);
        tPTwoLineItemView.setContentDescription(sb2.toString());
        TPTwoLineItemView tPTwoLineItemView2 = this.f37097w.f47216d;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(this.f37097w.f47216d.getTitle().getText());
        sb3.append(AppInfo.f17638o);
        sb3.append(r2(1) ? n2(this.f37094t.i(1)) : string);
        tPTwoLineItemView2.setContentDescription(sb3.toString());
        TPTwoLineItemView tPTwoLineItemView3 = this.f37097w.f47220h;
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f37097w.f47220h.getTitle().getText());
        sb4.append(AppInfo.f17638o);
        sb4.append(r2(2) ? n2(this.f37094t.i(2)) : string);
        tPTwoLineItemView3.setContentDescription(sb4.toString());
        TPTwoLineItemView tPTwoLineItemView4 = this.f37097w.f47221i;
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.f37097w.f47221i.getTitle().getText());
        sb5.append(AppInfo.f17638o);
        sb5.append(r2(3) ? n2(this.f37094t.i(3)) : string);
        tPTwoLineItemView4.setContentDescription(sb5.toString());
        TPTwoLineItemView tPTwoLineItemView5 = this.f37097w.f47219g;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f37097w.f47219g.getTitle().getText());
        sb6.append(AppInfo.f17638o);
        sb6.append(r2(4) ? n2(this.f37094t.i(4)) : string);
        tPTwoLineItemView5.setContentDescription(sb6.toString());
        TPTwoLineItemView tPTwoLineItemView6 = this.f37097w.f47215c;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(this.f37097w.f47215c.getTitle().getText());
        sb7.append(AppInfo.f17638o);
        sb7.append(r2(5) ? n2(this.f37094t.i(5)) : string);
        tPTwoLineItemView6.setContentDescription(sb7.toString());
        TPTwoLineItemView tPTwoLineItemView7 = this.f37097w.f47217e;
        StringBuilder sb8 = new StringBuilder();
        sb8.append(this.f37097w.f47217e.getTitle().getText());
        sb8.append(AppInfo.f17638o);
        if (r2(6)) {
            string = n2(this.f37094t.i(6));
        }
        sb8.append(string);
        tPTwoLineItemView7.setContentDescription(sb8.toString());
    }

    private void S2() {
        String str;
        TPTwoLineItemView tPTwoLineItemView;
        boolean z10 = true;
        if (this.f37094t.o() != null) {
            if (Boolean.TRUE.equals(this.f37094t.o().n())) {
                this.f37096v.f47246e.setContentText((CharSequence) k2(this.f37094t.o(), this.f37098x && ((AtHomeProfileDetailViewModel) this.f36480l).P2("workday")));
                tPTwoLineItemView = this.f37096v.f47246e;
                str = this.f37096v.f47246e.getTitle().getText() + AppInfo.f17638o + n2(this.f37094t.o());
            } else {
                TPTwoLineItemView tPTwoLineItemView2 = this.f37096v.f47246e;
                int i10 = c.k.common_off;
                tPTwoLineItemView2.setContentText(i10);
                tPTwoLineItemView = this.f37096v.f47246e;
                str = this.f37096v.f47246e.getTitle().getText() + AppInfo.f17638o + getString(i10);
            }
            tPTwoLineItemView.setContentDescription(str);
        }
        if (this.f37094t.n() == null) {
            return;
        }
        if (Boolean.TRUE.equals(this.f37094t.n().n())) {
            TPTwoLineItemView tPTwoLineItemView3 = this.f37096v.f47248g;
            ProfileBedClockTime n10 = this.f37094t.n();
            if (!this.f37098x || !((AtHomeProfileDetailViewModel) this.f36480l).P2("workday")) {
                z10 = false;
            }
            tPTwoLineItemView3.setContentText((CharSequence) k2(n10, z10));
            this.f37096v.f47248g.setContentDescription(this.f37096v.f47248g.getTitle().getText() + AppInfo.f17638o + n2(this.f37094t.n()));
            return;
        }
        this.f37096v.f47248g.setContentText(c.k.common_off);
    }

    private void h2(d dVar) {
        dVar.u(this.f37094t.m());
        if ("daily".equals(this.f37094t.m())) {
            dVar.s(this.f37094t.k());
        } else if ("workday".equals(this.f37094t.m())) {
            dVar.w(this.f37094t.o());
            dVar.v(this.f37094t.n());
        } else {
            dVar.r(this.f37094t.j());
        }
    }

    /* JADX WARNING: type inference failed for: r2v5, types: [com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime] */
    /* JADX WARNING: type inference failed for: r2v7, types: [com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void j2(com.tplink.apps.data.parentalcontrols.athome.model.d r5) {
        /*
            r4 = this;
            com.tplink.apps.data.parentalcontrols.athome.model.a r0 = r4.f36479k
            com.tplink.apps.data.parentalcontrols.athome.model.d r0 = r0.L()
            com.tplink.apps.data.parentalcontrols.athome.model.d r1 = r4.f37094t
            java.lang.String r1 = r1.m()
            java.lang.String r2 = "daily"
            boolean r1 = r2.equals(r1)
            r2 = 0
            if (r1 == 0) goto L_0x0032
            com.tplink.apps.data.parentalcontrols.athome.model.d r1 = r4.f37094t
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime r1 = r1.k()
            if (r0 != 0) goto L_0x001e
            goto L_0x0022
        L_0x001e:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime r2 = r0.k()
        L_0x0022:
            boolean r0 = java.util.Objects.equals(r1, r2)
            if (r0 != 0) goto L_0x0096
            com.tplink.apps.data.parentalcontrols.athome.model.d r0 = r4.f37094t
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime r0 = r0.k()
            r5.s(r0)
            goto L_0x0096
        L_0x0032:
            com.tplink.apps.data.parentalcontrols.athome.model.d r1 = r4.f37094t
            java.lang.String r1 = r1.m()
            java.lang.String r3 = "workday"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x007a
            com.tplink.apps.data.parentalcontrols.athome.model.d r1 = r4.f37094t
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime r1 = r1.o()
            if (r0 != 0) goto L_0x004a
            r3 = r2
            goto L_0x004e
        L_0x004a:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime r3 = r0.o()
        L_0x004e:
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 != 0) goto L_0x005d
            com.tplink.apps.data.parentalcontrols.athome.model.d r1 = r4.f37094t
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime r1 = r1.o()
            r5.w(r1)
        L_0x005d:
            com.tplink.apps.data.parentalcontrols.athome.model.d r1 = r4.f37094t
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime r1 = r1.n()
            if (r0 != 0) goto L_0x0066
            goto L_0x006a
        L_0x0066:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime r2 = r0.n()
        L_0x006a:
            boolean r0 = java.util.Objects.equals(r1, r2)
            if (r0 != 0) goto L_0x0096
            com.tplink.apps.data.parentalcontrols.athome.model.d r0 = r4.f37094t
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime r0 = r0.n()
            r5.v(r0)
            goto L_0x0096
        L_0x007a:
            com.tplink.apps.data.parentalcontrols.athome.model.d r1 = r4.f37094t
            java.util.List r1 = r1.j()
            if (r0 != 0) goto L_0x0083
            goto L_0x0087
        L_0x0083:
            java.util.List r2 = r0.j()
        L_0x0087:
            boolean r0 = com.tplink.apps.feature.parentalcontrols.athome.utils.d.o(r1, r2)
            if (r0 == 0) goto L_0x0096
            com.tplink.apps.data.parentalcontrols.athome.model.d r0 = r4.f37094t
            java.util.List r0 = r0.j()
            r5.r(r0)
        L_0x0096:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeBedtimeFragment.j2(com.tplink.apps.data.parentalcontrols.athome.model.d):void");
    }

    private SpannableStringBuilder k2(ProfileBedClockTime profileBedClockTime, boolean z10) {
        boolean h10 = PlatformUtils.h(requireContext());
        int i10 = z10 ? c.C0330c.svg_moon_disable : c.C0330c.svg_moon_enable;
        int i11 = z10 ? c.C0330c.svg_sun_disable : c.C0330c.svg_sun_enable;
        int C0 = z10 ? 0 : C0();
        int m10 = profileBedClockTime.m();
        String u10 = h10 ? b.u(m10) : b.y(m10);
        int p10 = profileBedClockTime.p();
        String u11 = h10 ? b.u(p10) : b.y(p10);
        com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
        Context context = getContext();
        return H.y(context, u10 + " - ", i10, C0, true).append(com.tplink.apps.extensions.spannable.a.H().y(getContext(), u11, i11, C0, true));
    }

    private ProfileBedClockTime l2(ProfileBedClockTime profileBedClockTime) {
        ProfileBedClockTime profileBedClockTime2 = new ProfileBedClockTime();
        if (profileBedClockTime != null) {
            if (profileBedClockTime.n() != null) {
                profileBedClockTime2.t(profileBedClockTime.n());
            }
            profileBedClockTime2.s(profileBedClockTime.k());
            profileBedClockTime2.u(profileBedClockTime.o());
        }
        return profileBedClockTime2;
    }

    private List<ProfileBedClockTime> m2(List<ProfileBedClockTime> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (ProfileBedClockTime l22 : list) {
                arrayList.add(l2(l22));
            }
        }
        return arrayList;
    }

    private String n2(ProfileBedClockTime profileBedClockTime) {
        boolean h10 = PlatformUtils.h(requireContext());
        int m10 = profileBedClockTime.m();
        String u10 = h10 ? b.u(m10) : b.y(m10);
        int p10 = profileBedClockTime.p();
        String u11 = h10 ? b.u(p10) : b.y(p10);
        return u10 + ", " + getString(c.k.led_off_time_to) + ", " + u11;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00f6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void o2(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "bedtime_mode_off"
            boolean r1 = r0.equals(r8)
            java.lang.String r2 = "custom"
            java.lang.String r3 = "workday"
            r4 = 0
            r5 = 8
            if (r1 == 0) goto L_0x001e
            com.tplink.apps.data.parentalcontrols.athome.model.d r1 = r7.f37094t
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r1.t(r6)
        L_0x0016:
            g8.k r1 = r7.f37095u
            android.widget.TextView r1 = r1.f47361n
            r1.setVisibility(r5)
            goto L_0x0076
        L_0x001e:
            com.tplink.apps.data.parentalcontrols.athome.model.d r1 = r7.f37094t
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r1.t(r6)
            com.tplink.apps.data.parentalcontrols.athome.model.d r1 = r7.f37094t
            r1.u(r8)
            g8.k r1 = r7.f37095u
            android.widget.TextView r1 = r1.f47361n
            r1.setVisibility(r4)
            boolean r1 = r3.equals(r8)
            if (r1 == 0) goto L_0x005c
            g8.k r1 = r7.f37095u
            android.widget.TextView r1 = r1.f47361n
            boolean r6 = r7.f37098x
            if (r6 == 0) goto L_0x0052
            R r6 = r7.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r6 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r6
            boolean r6 = r6.P2(r3)
            if (r6 == 0) goto L_0x0052
            R r6 = r7.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r6 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r6
            int r6 = r6.l0()
            goto L_0x0054
        L_0x0052:
            int r6 = com.tplink.apps.feature.parentalcontrols.athome.c.h.mp_hs_parent_control_homecare_time_effect_bedtime_weekday
        L_0x0054:
            java.lang.String r6 = r7.H0(r6)
            r1.setText(r6)
            goto L_0x0076
        L_0x005c:
            boolean r1 = r2.equals(r8)
            if (r1 == 0) goto L_0x0016
            g8.k r1 = r7.f37095u
            android.widget.TextView r1 = r1.f47361n
            boolean r6 = r7.f37098x
            if (r6 == 0) goto L_0x0073
            R r6 = r7.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r6 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r6
            int r6 = r6.l0()
            goto L_0x0054
        L_0x0073:
            int r6 = com.tplink.apps.feature.parentalcontrols.athome.c.h.mp_hs_parent_control_homecare_time_effect_bedtime_custom
            goto L_0x0054
        L_0x0076:
            g8.k r1 = r7.f37095u
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f47354g
            boolean r0 = r0.equals(r8)
            r1.setActionChecked(r0)
            g8.k r0 = r7.f37095u
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f47352e
            java.lang.String r1 = "daily"
            boolean r6 = r1.equals(r8)
            r0.setActionChecked(r6)
            g8.k r0 = r7.f37095u
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f47355h
            boolean r6 = r3.equals(r8)
            r0.setActionChecked(r6)
            g8.k r0 = r7.f37095u
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f47350c
            boolean r6 = r2.equals(r8)
            r0.setActionChecked(r6)
            g8.k r0 = r7.f37095u
            com.google.android.material.card.MaterialCardView r0 = r0.f47357j
            boolean r1 = r1.equals(r8)
            if (r1 == 0) goto L_0x00b0
            r1 = r4
            goto L_0x00b1
        L_0x00b0:
            r1 = r5
        L_0x00b1:
            r0.setVisibility(r1)
            g8.e1 r0 = r7.f37096v
            android.widget.LinearLayout r0 = r0.getRoot()
            boolean r1 = r3.equals(r8)
            if (r1 == 0) goto L_0x00c2
            r1 = r4
            goto L_0x00c3
        L_0x00c2:
            r1 = r5
        L_0x00c3:
            r0.setVisibility(r1)
            g8.d1 r0 = r7.f37097w
            com.google.android.material.card.MaterialCardView r0 = r0.getRoot()
            boolean r1 = r2.equals(r8)
            if (r1 == 0) goto L_0x00d4
            r1 = r4
            goto L_0x00d5
        L_0x00d4:
            r1 = r5
        L_0x00d5:
            r0.setVisibility(r1)
            R r0 = r7.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r0
            boolean r0 = r0.D0()
            if (r0 == 0) goto L_0x00f6
            g8.k r0 = r7.f37095u
            com.tplink.design.text.TPTextView r0 = r0.f47362o
            boolean r1 = r7.f37098x
            if (r1 == 0) goto L_0x00f1
            boolean r8 = r2.equals(r8)
            if (r8 == 0) goto L_0x00f1
            goto L_0x00f2
        L_0x00f1:
            r4 = r5
        L_0x00f2:
            r0.setVisibility(r4)
            goto L_0x0121
        L_0x00f6:
            boolean r0 = r3.equals(r8)
            if (r0 == 0) goto L_0x0106
            R r0 = r7.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r0
            boolean r0 = r0.P2(r3)
            if (r0 != 0) goto L_0x010c
        L_0x0106:
            boolean r8 = r2.equals(r8)
            if (r8 == 0) goto L_0x011a
        L_0x010c:
            g8.k r8 = r7.f37095u
            com.tplink.design.text.TPTextView r8 = r8.f47362o
            boolean r0 = r7.f37098x
            if (r0 == 0) goto L_0x0115
            goto L_0x0116
        L_0x0115:
            r4 = r5
        L_0x0116:
            r8.setVisibility(r4)
            goto L_0x0121
        L_0x011a:
            g8.k r8 = r7.f37095u
            com.tplink.design.text.TPTextView r8 = r8.f47362o
            r8.setVisibility(r5)
        L_0x0121:
            r7.p1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeBedtimeFragment.o2(java.lang.String):void");
    }

    /* access modifiers changed from: private */
    public void p2(Boolean bool) {
        com.tplink.design.dialog.b.d();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            r1();
        } else {
            TPSnackBar.p(((k) this.f28066b).getRoot(), getString(c.h.kid_shield_bedtime_fail), new o());
        }
    }

    private boolean q2() {
        d L = this.f36479k.L();
        if (L == null || !Objects.equals(L.l(), this.f37094t.l())) {
            return true;
        }
        if (Boolean.FALSE.equals(L.l())) {
            return false;
        }
        if (!Objects.equals(L.m(), this.f37094t.m())) {
            return true;
        }
        if ("daily".equals(L.m()) && !Objects.equals(L.k(), this.f37094t.k())) {
            return true;
        }
        if ("workday".equals(this.f37094t.m()) && (!Objects.equals(L.o(), this.f37094t.o()) || !Objects.equals(L.n(), this.f37094t.n()))) {
            return true;
        }
        if ("custom".equals(L.m())) {
            return com.tplink.apps.feature.parentalcontrols.athome.utils.d.o(L.j(), this.f37094t.j());
        }
        return false;
    }

    private boolean r2(int i10) {
        return this.f37094t.p(i10);
    }

    private boolean s2() {
        d dVar = this.f37094t;
        boolean z10 = false;
        if (dVar == null) {
            return false;
        }
        if (Boolean.FALSE.equals(dVar.l())) {
            return true;
        }
        String m10 = this.f37094t.m() != null ? this.f37094t.m() : "daily";
        m10.hashCode();
        char c10 = 65535;
        switch (m10.hashCode()) {
            case -1349088399:
                if (m10.equals("custom")) {
                    c10 = 0;
                    break;
                }
                break;
            case 95346201:
                if (m10.equals("daily")) {
                    c10 = 1;
                    break;
                }
                break;
            case 1525159659:
                if (m10.equals("workday")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                if (this.f37094t.j() != null) {
                    Iterator<ProfileBedClockTime> it2 = this.f37094t.j().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (Boolean.TRUE.equals(it2.next().n())) {
                            }
                        }
                    }
                    return !z10;
                }
                z10 = true;
                return !z10;
            case 1:
                return this.f37094t.k() != null;
            case 2:
                return (this.f37094t.o() != null && Boolean.TRUE.equals(this.f37094t.o().n())) || (this.f37094t.n() != null && Boolean.TRUE.equals(this.f37094t.n().n()));
            default:
                return false;
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ kotlin.d1 t2(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        aVar.Q(0);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(View view) {
        if (this.f37099y == null) {
            this.f37099y = new sb.c();
        }
        if (!this.f37099y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeBedtimeFragment", "lambda$initView$0", new Object[]{view}))) {
            o2(f37093z);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(View view) {
        if (this.f37099y == null) {
            this.f37099y = new sb.c();
        }
        if (!this.f37099y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeBedtimeFragment", "lambda$initView$1", new Object[]{view}))) {
            o2("daily");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(View view) {
        if (this.f37099y == null) {
            this.f37099y = new sb.c();
        }
        if (!this.f37099y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeBedtimeFragment", "lambda$initView$10", new Object[]{view}))) {
            Q2(36);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(View view) {
        if (this.f37099y == null) {
            this.f37099y = new sb.c();
        }
        if (!this.f37099y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeBedtimeFragment", "lambda$initView$11", new Object[]{view}))) {
            Q2(37);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(View view) {
        if (this.f37099y == null) {
            this.f37099y = new sb.c();
        }
        if (!this.f37099y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeBedtimeFragment", "lambda$initView$12", new Object[]{view}))) {
            Q2(38);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.f37099y == null) {
            this.f37099y = new sb.c();
        }
        if (!this.f37099y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeBedtimeFragment", "lambda$initView$13", new Object[]{view}))) {
            Q2(39);
        }
    }

    /* access modifiers changed from: protected */
    public void A1() {
        if (q2()) {
            com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
            a aVar = new a(this.f36478j);
            aVar.M0(i2());
            ((AtHomeProfileDetailViewModel) this.f36480l).o(aVar);
            return;
        }
        r1();
    }

    /* access modifiers changed from: protected */
    public void B1() {
        o2(Boolean.TRUE.equals(this.f37094t.l()) ? this.f37094t.m() : f37093z);
        this.f37095u.f47358k.setContentText((CharSequence) k2(this.f37094t.k(), false));
        TPTwoLineItemView tPTwoLineItemView = this.f37095u.f47358k;
        tPTwoLineItemView.setContentDescription(this.f37095u.f47358k.getTitle().getText() + AppInfo.f17638o + n2(this.f37094t.k()));
        S2();
        R2();
        p1();
    }

    /* access modifiers changed from: protected */
    public void C1() {
        this.f37095u.f47361n.setText(H0(((AtHomeProfileDetailViewModel) this.f36480l).l0()));
        this.f37095u.f47362o.setText(H0(((AtHomeProfileDetailViewModel) this.f36480l).m0()));
        this.f37095u.f47354g.getActionRadio().setClickable(false);
        this.f37095u.f47352e.getActionRadio().setClickable(false);
        this.f37095u.f47355h.getActionRadio().setClickable(false);
        this.f37095u.f47350c.getActionRadio().setClickable(false);
        this.f37095u.f47354g.setOnClickListener(new h(this));
        this.f37095u.f47352e.setOnClickListener(new y(this));
        this.f37095u.f47355h.setOnClickListener(new z(this));
        this.f37095u.f47350c.setOnClickListener(new a0(this));
        this.f37095u.f47358k.setOnClickListener(new i(this));
        this.f37096v.f47246e.setOnClickListener(new j(this));
        this.f37096v.f47248g.setOnClickListener(new k(this));
        this.f37096v.f47244c.setOnClickListener(new l(this));
        this.f37097w.f47218f.setOnClickListener(new m(this));
        this.f37097w.f47216d.setOnClickListener(new n(this));
        this.f37097w.f47220h.setOnClickListener(new s(this));
        this.f37097w.f47221i.setOnClickListener(new t(this));
        this.f37097w.f47219g.setOnClickListener(new u(this));
        this.f37097w.f47215c.setOnClickListener(new v(this));
        this.f37097w.f47217e.setOnClickListener(new w(this));
        this.f37095u.f47362o.setOnClickListener(new x(this));
        P2();
        g.g(this.f37095u.f47362o).g();
    }

    /* access modifiers changed from: protected */
    public void G1() {
        ((AtHomeProfileDetailViewModel) this.f36480l).a0().j(getViewLifecycleOwner(), new r(this));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdaySplitEditFragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void O2() {
        /*
            r3 = this;
            R r0 = r3.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r0
            boolean r0 = r0.J0()
            if (r0 == 0) goto L_0x001f
            java.lang.String r0 = r3.f36478j
            com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdaySplitEditFragment r0 = com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdaySplitEditFragment.X3(r0)
            com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.p r1 = new com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.p
            r1.<init>(r3)
            r0.Y3(r1)
            androidx.fragment.app.FragmentManager r1 = r3.getChildFragmentManager()
            java.lang.Class<com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdaySplitEditFragment> r2 = com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdaySplitEditFragment.class
            goto L_0x0033
        L_0x001f:
            java.lang.String r0 = r3.f36478j
            com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment r0 = com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment.Z3(r0)
            com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.q r1 = new com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.q
            r1.<init>(r3)
            r0.b4(r1)
            androidx.fragment.app.FragmentManager r1 = r3.getChildFragmentManager()
            java.lang.Class<com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment> r2 = com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment.class
        L_0x0033:
            java.lang.String r2 = r2.getName()
            r0.show(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeBedtimeFragment.O2():void");
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        R r10 = this.f36480l;
        return r10 != null && !((AtHomeProfileDetailViewModel) r10).P2(this.f37094t.m()) && q2();
    }

    /* access modifiers changed from: protected */
    public void Q2(int i10) {
        ((AtHomeProfileDetailViewModel) this.f36480l).W3(this.f37094t);
        getParentFragmentManager().u().y(this).f(c.d.parental_control_container, AtHomeBedtimeEditFragment.k2(i10, this.f36478j)).o((String) null).r();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        j1(this.f37095u.f47360m.f22378b);
        B1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: g2 */
    public k q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        k d10 = k.d(layoutInflater, viewGroup, false);
        this.f37095u = d10;
        this.f37096v = d10.f47363p;
        this.f37097w = d10.f47356i;
        d10.f47360m.f22378b.setTitle(c.h.family_care_bed_time);
        this.f37095u.f47360m.f22378b.setNavigationIcon(c.f.mp_svg_nav_arrow_start);
        setHasOptionsMenu(true);
        j1(this.f37095u.f47360m.f22378b);
        return this.f37095u;
    }

    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    /* access modifiers changed from: protected */
    public d i2() {
        d dVar = new d();
        Boolean bool = Boolean.TRUE;
        if (bool.equals(this.f37094t.l())) {
            dVar.t(bool);
            if (Objects.equals(this.f37094t.m(), this.f36479k.N())) {
                j2(dVar);
            } else {
                h2(dVar);
            }
        } else {
            dVar.t(Boolean.FALSE);
        }
        return dVar;
    }

    @CallSuper
    @MainThread
    public /* bridge */ /* synthetic */ void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @CallSuper
    public /* bridge */ /* synthetic */ void onAttach(Context context) {
        super.onAttach(context);
    }

    public /* bridge */ /* synthetic */ LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return super.onGetLayoutInflater(bundle);
    }

    /* access modifiers changed from: protected */
    public void p1() {
        MenuItem menuItem = this.f36481m;
        if (menuItem != null) {
            menuItem.setEnabled(!((AtHomeProfileDetailViewModel) this.f36480l).P2(this.f37094t.m()) && q2() && s2());
        }
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f36478j = arguments.getString(AtHomeBaseActivity.S);
        }
        d t22 = ((AtHomeProfileDetailViewModel) this.f36480l).t2();
        this.f37094t = t22;
        if (t22 == null) {
            this.f37094t = new d();
            d L = this.f36479k.L();
            if (L != null) {
                this.f37094t.t(L.l());
                this.f37094t.u(L.m());
                this.f37094t.s(l2(L.k()));
                this.f37094t.w(l2(L.o()));
                this.f37094t.v(l2(L.n()));
                this.f37094t.r(m2(L.j()));
            } else {
                r1();
            }
        }
        this.f37098x = ((AtHomeProfileDetailViewModel) this.f36480l).Q2();
    }

    /* access modifiers changed from: protected */
    public int t1() {
        return c.i.mp_menu_save;
    }

    /* access modifiers changed from: protected */
    public int u1() {
        return c.g.common_save;
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> v1() {
        return AtHomeProfileDetailViewModel.class;
    }
}
