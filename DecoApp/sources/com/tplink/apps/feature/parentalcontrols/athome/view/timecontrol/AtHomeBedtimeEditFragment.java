package com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.format.DateFormat;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b7.b;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime;
import com.tplink.apps.data.parentalcontrols.athome.model.d;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import dagger.hilt.android.AndroidEntryPoint;
import g8.l;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import sb.c;

@AndroidEntryPoint
public class AtHomeBedtimeEditFragment extends t2<l, AtHomeProfileDetailViewModel> {

    /* renamed from: y  reason: collision with root package name */
    public static final String f37087y = "data_source";

    /* renamed from: t  reason: collision with root package name */
    private int f37088t;

    /* renamed from: u  reason: collision with root package name */
    protected d f37089u;

    /* renamed from: v  reason: collision with root package name */
    private ProfileBedClockTime f37090v = new ProfileBedClockTime(Boolean.TRUE, 0, 300);

    /* renamed from: w  reason: collision with root package name */
    private byte f37091w = 0;

    /* renamed from: x  reason: collision with root package name */
    private c f37092x;

    private void T1() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.H(((l) this.f28066b).f47386l);
        cVar.K(((l) this.f28066b).f47381g.getId(), 7, ((l) this.f28066b).f47386l.getId(), 7);
        cVar.K(((l) this.f28066b).f47379e.getId(), 6, ((l) this.f28066b).f47386l.getId(), 6);
        cVar.K(((l) this.f28066b).f47379e.getId(), 3, ((l) this.f28066b).f47376b.getId(), 4);
        cVar.r(((l) this.f28066b).f47386l);
    }

    private void U1(int i10) {
        this.f37090v.t(this.f37089u.i(i10).n());
        this.f37090v.s(this.f37089u.i(i10).k());
        this.f37090v.u(this.f37089u.i(i10).o());
    }

    private void V1(int i10) {
        this.f37089u.q(i10, this.f37090v);
    }

    private SpannableStringBuilder X1(int i10) {
        boolean h10 = PlatformUtils.h(requireContext());
        String y10 = b.y(i10);
        if (h10) {
            return new SpannableStringBuilder(b.u(i10));
        }
        String Y1 = Y1(i10);
        int indexOf = y10.indexOf(Y1);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(y10);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(16, true), indexOf, Y1.length() + indexOf, 33);
        return spannableStringBuilder;
    }

    private String Y1(int i10) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.set(11, i10 / 60);
        instance.set(12, i10 % 60);
        instance.set(13, 0);
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "a"), Locale.getDefault()).format(instance.getTime());
    }

    private String Z1() {
        int i10;
        switch (this.f37088t) {
            case 33:
                i10 = c.k.parent_control_time_control_workday;
                break;
            case 34:
                i10 = c.h.family_care_time_mode_weekends;
                break;
            case 35:
                i10 = c.k.parent_control_time_control_monday;
                break;
            case 36:
                i10 = c.k.parent_control_time_control_tuesday;
                break;
            case 37:
                i10 = c.k.parent_control_time_control_wednesday;
                break;
            case 38:
                i10 = c.k.parent_control_time_control_thursday;
                break;
            case 39:
                i10 = c.k.parent_control_time_control_friday;
                break;
            case 40:
                i10 = c.k.parent_control_time_control_saturday;
                break;
            case 41:
                i10 = c.k.parent_control_time_control_sunday;
                break;
            default:
                i10 = c.h.family_care_bed_time;
                break;
        }
        return getString(i10);
    }

    private void a2() {
        g.g(((l) this.f28066b).f47378d).r(new e(this));
        g.g(((l) this.f28066b).f47380f).r(new f(this));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0020, code lost:
        U1(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0032, code lost:
        r2.f37090v = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void b2() {
        /*
            r2 = this;
            R r0 = r2.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r0
            com.tplink.apps.data.parentalcontrols.athome.model.d r0 = r0.t2()
            r2.f37089u = r0
            if (r0 != 0) goto L_0x000d
            return
        L_0x000d:
            int r1 = r2.f37088t
            switch(r1) {
                case 32: goto L_0x002e;
                case 33: goto L_0x0029;
                case 34: goto L_0x0024;
                case 35: goto L_0x001f;
                case 36: goto L_0x001d;
                case 37: goto L_0x001b;
                case 38: goto L_0x0019;
                case 39: goto L_0x0017;
                case 40: goto L_0x0015;
                case 41: goto L_0x0013;
                default: goto L_0x0012;
            }
        L_0x0012:
            goto L_0x0034
        L_0x0013:
            r0 = 0
            goto L_0x0020
        L_0x0015:
            r0 = 6
            goto L_0x0020
        L_0x0017:
            r0 = 5
            goto L_0x0020
        L_0x0019:
            r0 = 4
            goto L_0x0020
        L_0x001b:
            r0 = 3
            goto L_0x0020
        L_0x001d:
            r0 = 2
            goto L_0x0020
        L_0x001f:
            r0 = 1
        L_0x0020:
            r2.U1(r0)
            goto L_0x0034
        L_0x0024:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime r0 = r0.n()
            goto L_0x0032
        L_0x0029:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime r0 = r0.o()
            goto L_0x0032
        L_0x002e:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime r0 = r0.k()
        L_0x0032:
            r2.f37090v = r0
        L_0x0034:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeBedtimeEditFragment.b2():void");
    }

    private boolean c2() {
        int i10 = this.f37088t;
        return 35 == i10 || 36 == i10 || 37 == i10 || 38 == i10 || 39 == i10 || 40 == i10 || 41 == i10;
    }

    private boolean d2() {
        int i10 = this.f37088t;
        return 33 == i10 || 34 == i10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String e2() {
        return g.s(getString(c.h.family_care_go_to_bed), ((l) this.f28066b).f47376b.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String f2() {
        return g.s(getString(c.h.family_care_get_up), ((l) this.f28066b).f47377c.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g2(int i10, int i11) {
        this.f37090v.s(Integer.valueOf(i10));
        this.f37090v.u(Integer.valueOf(i11));
        n2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.f37090v.t(Boolean.valueOf(z10));
            m2(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i2(View view) {
        if (this.f37092x == null) {
            this.f37092x = new sb.c();
        }
        if (!this.f37092x.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeBedtimeEditFragment", "lambda$initView$1", new Object[]{view}))) {
            l2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j2(byte b10) {
        this.f37091w = b10;
    }

    public static AtHomeBedtimeEditFragment k2(int i10, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("data_source", i10);
        bundle.putString(AtHomeBaseActivity.S, str);
        AtHomeBedtimeEditFragment atHomeBedtimeEditFragment = new AtHomeBedtimeEditFragment();
        atHomeBedtimeEditFragment.setArguments(bundle);
        return atHomeBedtimeEditFragment;
    }

    private void l2() {
        AtHomeWorkdaySyncFragment K3 = AtHomeWorkdaySyncFragment.K3(this.f37088t, this.f37091w);
        K3.N3(new d(this));
        K3.show(getChildFragmentManager(), AtHomeWorkdaySyncFragment.class.getName());
    }

    private void m2(boolean z10) {
        ((l) this.f28066b).f47385k.setEnable(z10);
        int i10 = 0;
        ((l) this.f28066b).f47386l.setVisibility(z10 ? 0 : 8);
        MaterialCardView materialCardView = ((l) this.f28066b).f47384j;
        if (!c2() || !z10) {
            i10 = 8;
        }
        materialCardView.setVisibility(i10);
    }

    private void n2() {
        ((l) this.f28066b).f47376b.setTextSize(28.0f);
        ((l) this.f28066b).f47377c.setTextSize(28.0f);
        ((l) this.f28066b).f47376b.setText(X1(this.f37090v.m()));
        ((l) this.f28066b).f47377c.setText(X1(this.f37090v.p()));
        ((l) this.f28066b).f47385k.setIs24Format(PlatformUtils.h(requireContext()));
        TextView textView = ((l) this.f28066b).f47381g;
        textView.setContentDescription(((l) this.f28066b).f47381g.getText() + ((l) this.f28066b).f47376b.getText().toString());
        TextView textView2 = ((l) this.f28066b).f47379e;
        textView2.setContentDescription(((l) this.f28066b).f47379e.getText() + ((l) this.f28066b).f47377c.getText().toString());
    }

    /* access modifiers changed from: protected */
    public void B1() {
        ((l) this.f28066b).f47385k.setTime(this.f37090v.m(), this.f37090v.p(), PlatformUtils.h(requireContext()));
        ((l) this.f28066b).f47385k.setOnTimeChangeListener(new a(this));
        n2();
    }

    /* access modifiers changed from: protected */
    public void C1() {
        ((l) this.f28066b).f47388n.f22378b.setTitle(Z1());
        if (c2() || d2()) {
            Boolean bool = Boolean.TRUE;
            m2(bool.equals(this.f37090v.n()));
            ((l) this.f28066b).f47387m.setVisibility(0);
            ((l) this.f28066b).f47387m.setActionChecked(bool.equals(this.f37090v.n()));
            ((l) this.f28066b).f47387m.getItemViewHelper().t(new b(this));
        } else {
            ((l) this.f28066b).f47387m.setVisibility(8);
            ((l) this.f28066b).f47385k.setEnable(true);
            ((l) this.f28066b).f47384j.setVisibility(8);
        }
        ((l) this.f28066b).f47384j.setOnClickListener(new c(this));
        if (g.E(requireContext())) {
            T1();
        }
        a2();
    }

    /* access modifiers changed from: protected */
    public void G1() {
    }

    /* access modifiers changed from: protected */
    /* renamed from: S1 */
    public l q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        l d10 = l.d(layoutInflater, viewGroup, false);
        setHasOptionsMenu(true);
        j1(d10.f47388n.f22378b);
        return d10;
    }

    /* access modifiers changed from: protected */
    public void W1() {
        int i10;
        switch (this.f37088t) {
            case 32:
                this.f37089u.s(this.f37090v);
                break;
            case 33:
                this.f37089u.w(this.f37090v);
                break;
            case 34:
                this.f37089u.v(this.f37090v);
                break;
            case 35:
                V1(1);
                break;
            case 36:
                i10 = 2;
                break;
            case 37:
                i10 = 3;
                break;
            case 38:
                i10 = 4;
                break;
            case 39:
                i10 = 5;
                break;
            case 40:
                i10 = 6;
                break;
            case 41:
                V1(0);
                break;
        }
        V1(i10);
        if (this.f37091w != 0) {
            for (int i11 = 0; i11 < 7; i11++) {
                if (((this.f37091w >> i11) & 1) == 1) {
                    V1(6 - i11);
                }
            }
        }
    }

    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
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

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menu.clear();
    }

    public /* bridge */ /* synthetic */ LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return super.onGetLayoutInflater(bundle);
    }

    public void onResume() {
        super.onResume();
        n2();
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        if (getArguments() != null) {
            this.f37088t = getArguments().getInt("data_source");
        }
        b2();
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> v1() {
        return AtHomeProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public boolean z1() {
        W1();
        ((AtHomeProfileDetailViewModel) this.f36480l).W3(this.f37089u);
        return false;
    }
}
