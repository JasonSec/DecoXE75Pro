package com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.data.parentalcontrols.athome.model.i;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.libtputility.platform.a;
import dagger.hilt.android.AndroidEntryPoint;
import g8.u;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class AtHomeOffTimeEditFragment extends v2<u, AtHomeProfileDetailViewModel> {

    /* renamed from: t  reason: collision with root package name */
    private int f37100t;

    /* renamed from: u  reason: collision with root package name */
    protected i f37101u;

    /* renamed from: v  reason: collision with root package name */
    private boolean[] f37102v = new boolean[48];

    /* renamed from: w  reason: collision with root package name */
    private boolean f37103w = true;

    /* renamed from: x  reason: collision with root package name */
    private byte f37104x = 0;

    /* renamed from: y  reason: collision with root package name */
    private c f37105y;

    private void S1(List<Short> list) {
        for (int i10 = 0; i10 < 6; i10++) {
            for (int i11 = 0; i11 < 8; i11++) {
                boolean[] zArr = this.f37102v;
                int i12 = (i10 * 8) + i11;
                boolean z10 = true;
                if (((list.get(i10).shortValue() >> i11) & 1) != 1) {
                    z10 = false;
                }
                zArr[i12] = z10;
            }
        }
    }

    private void T1(int i10) {
        this.f37103w = d2(i10);
        S1(this.f37101u.m(i10));
    }

    private void U1(int i10) {
        i iVar = this.f37101u;
        iVar.B(Byte.valueOf(X1(iVar.p() == null ? 0 : this.f37101u.p().byteValue(), ((u) this.f28066b).f47636f.I(), i10)));
        this.f37101u.x(i10, V1());
    }

    private List<Short> V1() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 6; i10++) {
            short s10 = 0;
            for (int i11 = 0; i11 < 8; i11++) {
                s10 = (short) (s10 + ((this.f37102v[(i10 * 8) + i11] ? 1 : 0) << i11));
            }
            arrayList.add(Short.valueOf(s10));
        }
        return arrayList;
    }

    private String W1(int i10, int i11) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.set(11, i10);
        instance.set(12, i11);
        instance.set(13, 0);
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a"), Locale.getDefault()).format(instance.getTime());
    }

    private byte X1(byte b10, boolean z10, int i10) {
        return (byte) (z10 ? b10 | (1 << (6 - i10)) : b10 & (127 - (1 << (6 - i10))));
    }

    private String Y1(int i10) {
        if (a.o(getContext())) {
            i10 = (((i10 / 12) + 1) * 12) - (i10 % 12);
        }
        return W1(i10 / 2, i10 % 2 == 0 ? 0 : 30);
    }

    private String Z1() {
        Integer valueOf;
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean[] zArr = this.f37102v;
            if (i11 >= zArr.length) {
                break;
            }
            if (i11 != 0) {
                boolean z10 = zArr[i11];
                if (z10 != zArr[i11 - 1]) {
                    arrayList.add(Integer.valueOf(i11));
                }
                int i12 = i11 + 1;
                if (i12 == this.f37102v.length && z10 && arrayList.size() % 2 == 1) {
                    valueOf = Integer.valueOf(i12);
                }
                i11++;
            } else if (zArr[i11]) {
                valueOf = Integer.valueOf(i11);
            } else {
                i11++;
            }
            arrayList.add(valueOf);
            i11++;
        }
        while (i10 < arrayList.size()) {
            sb2.append(Y1(((Integer) arrayList.get(i10)).intValue()));
            sb2.append(" - ");
            sb2.append(Y1(((Integer) arrayList.get(i10 + 1)).intValue()));
            i10 += 2;
            if (i10 < arrayList.size()) {
                sb2.append(", ");
            }
        }
        return sb2.toString();
    }

    private String a2() {
        int i10;
        switch (this.f37100t) {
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
                i10 = c.h.family_care_off_time;
                break;
        }
        return getString(i10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0020, code lost:
        T1(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004e, code lost:
        S1(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void c2() {
        /*
            r2 = this;
            R r0 = r2.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r0
            com.tplink.apps.data.parentalcontrols.athome.model.i r0 = r0.u2()
            r2.f37101u = r0
            if (r0 != 0) goto L_0x000d
            return
        L_0x000d:
            int r1 = r2.f37100t
            switch(r1) {
                case 32: goto L_0x004a;
                case 33: goto L_0x0037;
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
            goto L_0x0051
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
            r2.T1(r0)
            goto L_0x0051
        L_0x0024:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.Boolean r0 = r0.q()
            boolean r0 = r1.equals(r0)
            r2.f37103w = r0
            com.tplink.apps.data.parentalcontrols.athome.model.i r0 = r2.f37101u
            java.util.List r0 = r0.t()
            goto L_0x004e
        L_0x0037:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.Boolean r0 = r0.r()
            boolean r0 = r1.equals(r0)
            r2.f37103w = r0
            com.tplink.apps.data.parentalcontrols.athome.model.i r0 = r2.f37101u
            java.util.List r0 = r0.u()
            goto L_0x004e
        L_0x004a:
            java.util.List r0 = r0.n()
        L_0x004e:
            r2.S1(r0)
        L_0x0051:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeOffTimeEditFragment.c2():void");
    }

    private boolean d2(int i10) {
        return this.f37101u.w(i10);
    }

    private boolean e2() {
        int i10 = this.f37100t;
        return 35 == i10 || 36 == i10 || 37 == i10 || 38 == i10 || 39 == i10 || 40 == i10 || 41 == i10;
    }

    private boolean f2(boolean[] zArr) {
        for (boolean z10 : zArr) {
            if (z10) {
                return true;
            }
        }
        return false;
    }

    private boolean g2() {
        int i10 = this.f37100t;
        return 33 == i10 || 34 == i10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h2(boolean[] zArr) {
        System.arraycopy(zArr, 0, this.f37102v, 0, 48);
        o2();
        ((u) this.f28066b).f47635e.setContentDescription(Z1());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            int i10 = 0;
            ((u) this.f28066b).f47635e.setVisibility(z10 ? 0 : 8);
            ((u) this.f28066b).f47632b.setVisibility(z10 ? 0 : 8);
            MaterialCardView materialCardView = ((u) this.f28066b).f47637g;
            if (!z10 || !e2()) {
                i10 = 8;
            }
            materialCardView.setVisibility(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j2(View view) {
        if (this.f37105y == null) {
            this.f37105y = new sb.c();
        }
        if (!this.f37105y.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeOffTimeEditFragment", "lambda$initView$1", new Object[]{view}))) {
            n2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k2(View view) {
        if (this.f37105y == null) {
            this.f37105y = new sb.c();
        }
        if (!this.f37105y.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeOffTimeEditFragment", "lambda$initView$2", new Object[]{view}))) {
            p2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l2(byte b10) {
        this.f37104x = b10;
    }

    public static AtHomeOffTimeEditFragment m2(int i10, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("data_source", i10);
        bundle.putString(AtHomeBaseActivity.S, str);
        AtHomeOffTimeEditFragment atHomeOffTimeEditFragment = new AtHomeOffTimeEditFragment();
        atHomeOffTimeEditFragment.setArguments(bundle);
        return atHomeOffTimeEditFragment;
    }

    private void n2() {
        if (f2(this.f37102v)) {
            this.f37102v = new boolean[]{false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false};
        } else {
            this.f37102v = new boolean[]{true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true};
        }
        ((u) this.f28066b).f47635e.setSelectTime(this.f37102v);
        o2();
    }

    private void o2() {
        int i10;
        TPUnderlineButton tPUnderlineButton;
        if (f2(this.f37102v)) {
            tPUnderlineButton = ((u) this.f28066b).f47632b;
            i10 = c.k.m6_automation_add_new_task_trigger_deselect_all;
        } else {
            tPUnderlineButton = ((u) this.f28066b).f47632b;
            i10 = c.k.m6_automation_add_new_task_trigger_select_all;
        }
        tPUnderlineButton.setText(i10);
    }

    /* access modifiers changed from: protected */
    public void B1() {
        ((u) this.f28066b).f47635e.setContentDescription(Z1());
        ((u) this.f28066b).f47635e.setSelectTime(this.f37102v);
        ((u) this.f28066b).f47635e.setOnTimeSelectListener(new g0(this));
        o2();
    }

    /* access modifiers changed from: protected */
    public void C1() {
        ((u) this.f28066b).f47638h.f22378b.setTitle(a2());
        int i10 = 0;
        if (e2() || g2()) {
            ((u) this.f28066b).f47636f.getTitle().setText(a2());
            ((u) this.f28066b).f47636f.setActionChecked(this.f37103w);
            ((u) this.f28066b).f47635e.setVisibility(this.f37103w ? 0 : 8);
            ((u) this.f28066b).f47632b.setVisibility(this.f37103w ? 0 : 8);
            ((u) this.f28066b).f47636f.getActionSwitch().setOnUserCheckedChangeListener(new c0(this));
        } else {
            ((u) this.f28066b).f47636f.setVisibility(8);
        }
        ((u) this.f28066b).f47632b.setOnClickListener(new d0(this));
        MaterialCardView materialCardView = ((u) this.f28066b).f47637g;
        if (!this.f37103w || !e2()) {
            i10 = 8;
        }
        materialCardView.setVisibility(i10);
        ((u) this.f28066b).f47633c.setOnClickListener(new e0(this));
    }

    /* access modifiers changed from: protected */
    public void G1() {
    }

    /* access modifiers changed from: protected */
    /* renamed from: R1 */
    public u q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        u d10 = u.d(layoutInflater, viewGroup, false);
        setHasOptionsMenu(true);
        j1(d10.f47638h.f22378b);
        return d10;
    }

    /* access modifiers changed from: protected */
    public void b2() {
        int i10;
        switch (this.f37100t) {
            case 32:
                this.f37101u.z(V1());
                break;
            case 33:
                this.f37101u.D(Boolean.valueOf(((u) this.f28066b).f47636f.I()));
                this.f37101u.G(V1());
                break;
            case 34:
                this.f37101u.C(Boolean.valueOf(((u) this.f28066b).f47636f.I()));
                this.f37101u.F(V1());
                break;
            case 35:
                U1(1);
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
                U1(0);
                break;
        }
        U1(i10);
        if (this.f37104x != 0) {
            for (int i11 = 0; i11 < 7; i11++) {
                if (((this.f37104x >> i11) & 1) == 1) {
                    U1(6 - i11);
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

    /* access modifiers changed from: protected */
    public void p2() {
        AtHomeWorkdaySyncFragment K3 = AtHomeWorkdaySyncFragment.K3(this.f37100t, this.f37104x);
        K3.N3(new f0(this));
        K3.show(getChildFragmentManager(), AtHomeWorkdaySyncFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        if (getArguments() != null) {
            this.f37100t = getArguments().getInt("data_source");
        }
        c2();
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> v1() {
        return AtHomeProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public boolean z1() {
        b2();
        ((AtHomeProfileDetailViewModel) this.f36480l).X3(this.f37101u);
        return false;
    }
}
