package com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.data.parentalcontrols.athome.model.i;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.dialog.b;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import g8.d1;
import g8.e1;
import g8.t;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class AtHomeOffTimeFragment extends w2<t, AtHomeProfileDetailViewModel> {

    /* renamed from: z  reason: collision with root package name */
    private static final String f37106z = "off_time_mode_off";

    /* renamed from: t  reason: collision with root package name */
    private e1 f37107t;

    /* renamed from: u  reason: collision with root package name */
    private d1 f37108u;

    /* renamed from: v  reason: collision with root package name */
    protected i f37109v;

    /* renamed from: w  reason: collision with root package name */
    private final boolean[] f37110w = new boolean[48];

    /* renamed from: x  reason: collision with root package name */
    private boolean f37111x;

    /* renamed from: y  reason: collision with root package name */
    private c f37112y;

    private boolean B2() {
        if (Boolean.FALSE.equals(this.f37109v.o())) {
            return true;
        }
        String s10 = this.f37109v.s() != null ? this.f37109v.s() : "daily";
        s10.hashCode();
        boolean z10 = false;
        char c10 = 65535;
        switch (s10.hashCode()) {
            case -1349088399:
                if (s10.equals("custom")) {
                    c10 = 0;
                    break;
                }
                break;
            case 95346201:
                if (s10.equals("daily")) {
                    c10 = 1;
                    break;
                }
                break;
            case 1525159659:
                if (s10.equals("workday")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                if (this.f37109v.l() != null) {
                    int i10 = 0;
                    while (true) {
                        if (i10 < this.f37109v.l().size()) {
                            if (!this.f37109v.w(i10) || !C2(this.f37109v.l().get(i10))) {
                                i10++;
                            }
                        }
                    }
                    return !z10;
                }
                z10 = true;
                return !z10;
            case 1:
                return C2(this.f37109v.n());
            case 2:
                Boolean bool = Boolean.TRUE;
                if (!bool.equals(this.f37109v.r()) || !C2(this.f37109v.u())) {
                    return bool.equals(this.f37109v.q()) && C2(this.f37109v.t());
                }
                return true;
            default:
                return false;
        }
    }

    private boolean C2(List<Short> list) {
        if (list != null && !list.isEmpty()) {
            for (Short shortValue : list) {
                if (shortValue.shortValue() != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String D2() {
        String s10 = g.s(((t) this.f28066b).f47612e.getTitle().getText().toString(), ((t) this.f28066b).f47612e.getContent().getText().toString());
        return s10.replace("-", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(c.k.led_off_time_to));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String E2() {
        String s10 = g.s(((t) this.f28066b).f47623p.f47246e.getTitle().getText().toString(), ((t) this.f28066b).f47623p.f47246e.getContent().getText().toString());
        return s10.replace("-", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(c.k.led_off_time_to));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String F2() {
        String s10 = g.s(((t) this.f28066b).f47623p.f47248g.getTitle().getText().toString(), ((t) this.f28066b).f47623p.f47248g.getContent().getText().toString());
        return s10.replace("-", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(c.k.led_off_time_to));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String G2() {
        String s10 = g.s(((t) this.f28066b).f47610c.f47218f.getTitle().getText().toString(), ((t) this.f28066b).f47610c.f47218f.getContent().getText().toString());
        return s10.replace("-", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(c.k.led_off_time_to));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String H2() {
        String s10 = g.s(((t) this.f28066b).f47610c.f47216d.getTitle().getText().toString(), ((t) this.f28066b).f47610c.f47216d.getContent().getText().toString());
        return s10.replace("-", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(c.k.led_off_time_to));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String I2() {
        String s10 = g.s(((t) this.f28066b).f47610c.f47220h.getTitle().getText().toString(), ((t) this.f28066b).f47610c.f47220h.getContent().getText().toString());
        return s10.replace("-", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(c.k.led_off_time_to));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String J2() {
        String s10 = g.s(((t) this.f28066b).f47610c.f47221i.getTitle().getText().toString(), ((t) this.f28066b).f47610c.f47221i.getContent().getText().toString());
        return s10.replace("-", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(c.k.led_off_time_to));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String K2() {
        String s10 = g.s(((t) this.f28066b).f47610c.f47219g.getTitle().getText().toString(), ((t) this.f28066b).f47610c.f47219g.getContent().getText().toString());
        return s10.replace("-", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(c.k.led_off_time_to));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String L2() {
        String s10 = g.s(((t) this.f28066b).f47610c.f47215c.getTitle().getText().toString(), ((t) this.f28066b).f47610c.f47215c.getContent().getText().toString());
        return s10.replace("-", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(c.k.led_off_time_to));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String M2() {
        String s10 = g.s(((t) this.f28066b).f47610c.f47217e.getTitle().getText().toString(), ((t) this.f28066b).f47610c.f47217e.getContent().getText().toString());
        return s10.replace("-", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(c.k.led_off_time_to));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(View view) {
        if (this.f37112y == null) {
            this.f37112y = new sb.c();
        }
        if (!this.f37112y.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeOffTimeFragment", "lambda$initView$0", new Object[]{view}))) {
            x2(f37106z);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(View view) {
        if (this.f37112y == null) {
            this.f37112y = new sb.c();
        }
        if (!this.f37112y.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeOffTimeFragment", "lambda$initView$1", new Object[]{view}))) {
            i3("daily");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(View view) {
        if (this.f37112y == null) {
            this.f37112y = new sb.c();
        }
        if (!this.f37112y.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeOffTimeFragment", "lambda$initView$10", new Object[]{view}))) {
            k3(36);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(View view) {
        if (this.f37112y == null) {
            this.f37112y = new sb.c();
        }
        if (!this.f37112y.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeOffTimeFragment", "lambda$initView$11", new Object[]{view}))) {
            k3(37);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(View view) {
        if (this.f37112y == null) {
            this.f37112y = new sb.c();
        }
        if (!this.f37112y.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeOffTimeFragment", "lambda$initView$12", new Object[]{view}))) {
            k3(38);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(View view) {
        if (this.f37112y == null) {
            this.f37112y = new sb.c();
        }
        if (!this.f37112y.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeOffTimeFragment", "lambda$initView$13", new Object[]{view}))) {
            k3(39);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view) {
        if (this.f37112y == null) {
            this.f37112y = new sb.c();
        }
        if (!this.f37112y.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeOffTimeFragment", "lambda$initView$14", new Object[]{view}))) {
            k3(40);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        if (this.f37112y == null) {
            this.f37112y = new sb.c();
        }
        if (!this.f37112y.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeOffTimeFragment", "lambda$initView$15", new Object[]{view}))) {
            x1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_OFF_TIME);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        if (this.f37112y == null) {
            this.f37112y = new sb.c();
        }
        if (!this.f37112y.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeOffTimeFragment", "lambda$initView$2", new Object[]{view}))) {
            i3("workday");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(View view) {
        if (this.f37112y == null) {
            this.f37112y = new sb.c();
        }
        if (!this.f37112y.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeOffTimeFragment", "lambda$initView$3", new Object[]{view}))) {
            i3("custom");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(View view) {
        if (this.f37112y == null) {
            this.f37112y = new sb.c();
        }
        if (!this.f37112y.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeOffTimeFragment", "lambda$initView$4", new Object[]{view}))) {
            k3(32);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(View view) {
        if (this.f37112y == null) {
            this.f37112y = new sb.c();
        }
        if (!this.f37112y.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeOffTimeFragment", "lambda$initView$5", new Object[]{view}))) {
            k3(33);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(View view) {
        if (this.f37112y == null) {
            this.f37112y = new sb.c();
        }
        if (!this.f37112y.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeOffTimeFragment", "lambda$initView$6", new Object[]{view}))) {
            k3(34);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(View view) {
        if (this.f37112y == null) {
            this.f37112y = new sb.c();
        }
        if (!this.f37112y.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeOffTimeFragment", "lambda$initView$7", new Object[]{view}))) {
            l3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(View view) {
        if (this.f37112y == null) {
            this.f37112y = new sb.c();
        }
        if (!this.f37112y.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeOffTimeFragment", "lambda$initView$8", new Object[]{view}))) {
            k3(41);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(View view) {
        if (this.f37112y == null) {
            this.f37112y = new sb.c();
        }
        if (!this.f37112y.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeOffTimeFragment", "lambda$initView$9", new Object[]{view}))) {
            k3(35);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ kotlin.d1 d3(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        aVar.Q(0);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(Boolean bool) {
        b.d();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            r1();
        } else {
            TPSnackBar.p(((t) this.f28066b).getRoot(), getString(c.h.kid_shield_offtime_fail), new s0());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f3(byte b10, byte b11) {
        a aVar = this.f36479k;
        if (aVar != null) {
            aVar.f1(Byte.valueOf(b10));
            this.f36479k.d1(Byte.valueOf(b11));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(byte b10) {
        a aVar = this.f36479k;
        if (aVar != null) {
            aVar.f1(Byte.valueOf(b10));
        }
    }

    public static AtHomeOffTimeFragment h3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        AtHomeOffTimeFragment atHomeOffTimeFragment = new AtHomeOffTimeFragment();
        atHomeOffTimeFragment.setArguments(bundle);
        return atHomeOffTimeFragment;
    }

    private void i3(String str) {
        x2(str);
    }

    private void j3(TPTwoLineItemView tPTwoLineItemView, boolean z10) {
        tPTwoLineItemView.setEnabled(!z10);
        tPTwoLineItemView.getTitle().setEnabled(!z10);
    }

    private void m3() {
        int i10 = 0;
        ((t) this.f28066b).f47616i.getEndIcon().setVisibility(this.f37111x ? 0 : 8);
        ((t) this.f28066b).f47619l.getEndIcon().setVisibility(this.f37111x ? 0 : 8);
        ((t) this.f28066b).f47614g.getEndIcon().setVisibility(this.f37111x ? 0 : 8);
        ((t) this.f28066b).f47622o.setVisibility(this.f37111x ? 0 : 8);
        T t10 = this.f28066b;
        ((t) t10).f47621n.setVisibility((((t) t10).f47618k.getActionRadio().isChecked() || !this.f37111x) ? 8 : 0);
        MaterialCardView materialCardView = this.f37107t.f47247f;
        if (this.f37111x) {
            i10 = 8;
        }
        materialCardView.setVisibility(i10);
        j3(((t) this.f28066b).f47612e, this.f37111x);
        j3(this.f37107t.f47246e, this.f37111x);
        j3(this.f37107t.f47248g, this.f37111x);
        j3(this.f37108u.f47218f, this.f37111x);
        j3(this.f37108u.f47216d, this.f37111x);
        j3(this.f37108u.f47220h, this.f37111x);
        j3(this.f37108u.f47221i, this.f37111x);
        j3(this.f37108u.f47219g, this.f37111x);
        j3(this.f37108u.f47215c, this.f37111x);
        j3(this.f37108u.f47217e, this.f37111x);
    }

    private void r2(i iVar) {
        iVar.E(this.f37109v.s());
        if ("daily".equals(this.f37109v.s())) {
            iVar.z(this.f37109v.n());
        } else if ("workday".equals(this.f37109v.s())) {
            iVar.D(this.f37109v.r());
            iVar.G(this.f37109v.u());
            iVar.C(this.f37109v.q());
            iVar.F(this.f37109v.t());
        } else {
            iVar.B(this.f37109v.p());
            iVar.y(this.f37109v.l());
        }
    }

    private void t2(i iVar) {
        if ("daily".equals(this.f37109v.s())) {
            if (!Objects.equals(this.f37109v.n(), this.f36479k.Y())) {
                iVar.z(this.f37109v.n());
            }
        } else if ("workday".equals(this.f37109v.s())) {
            if (!Objects.equals(this.f37109v.r(), this.f36479k.d0())) {
                iVar.D(this.f37109v.r());
            }
            if (com.tplink.apps.feature.parentalcontrols.athome.utils.d.o(this.f37109v.u(), this.f36479k.e0())) {
                iVar.G(this.f37109v.u());
            }
            if (!Objects.equals(this.f37109v.q(), this.f36479k.b0())) {
                iVar.C(this.f37109v.q());
            }
            if (com.tplink.apps.feature.parentalcontrols.athome.utils.d.o(this.f37109v.t(), this.f36479k.c0())) {
                iVar.F(this.f37109v.t());
            }
        } else {
            if (!Objects.equals(this.f37109v.p(), this.f36479k.W())) {
                iVar.B(this.f37109v.p());
            }
            if (this.f37109v.l() != null) {
                for (int i10 = 0; i10 < this.f37109v.l().size(); i10++) {
                    List<List<Short>> X = this.f36479k.X();
                    if (com.tplink.apps.feature.parentalcontrols.athome.utils.d.o(this.f37109v.l().get(i10), X == null ? Collections.emptyList() : X.get(i10))) {
                        iVar.y(this.f37109v.l());
                        return;
                    }
                }
            }
        }
    }

    private String u2(List<Short> list, Boolean bool) {
        Integer valueOf;
        int i10 = 0;
        for (int i11 = 0; i11 < 6; i11++) {
            for (int i12 = 0; i12 < 8; i12++) {
                this.f37110w[(i11 * 8) + i12] = ((list.get(i11).shortValue() >> i12) & 1) == 1;
            }
        }
        ArrayList arrayList = new ArrayList();
        int i13 = 0;
        while (true) {
            boolean[] zArr = this.f37110w;
            if (i13 >= zArr.length) {
                break;
            }
            if (i13 != 0) {
                boolean z10 = zArr[i13];
                if (z10 != zArr[i13 - 1]) {
                    arrayList.add(Integer.valueOf(i13));
                }
                int i14 = i13 + 1;
                if (i14 == this.f37110w.length && z10 && arrayList.size() % 2 == 1) {
                    valueOf = Integer.valueOf(i14);
                }
                i13++;
            } else if (zArr[i13]) {
                valueOf = Integer.valueOf(i13);
            } else {
                i13++;
            }
            arrayList.add(valueOf);
            i13++;
        }
        StringBuilder sb2 = new StringBuilder();
        while (i10 < arrayList.size()) {
            sb2.append(w2(((Integer) arrayList.get(i10)).intValue()));
            sb2.append(" - ");
            sb2.append(w2(((Integer) arrayList.get(i10 + 1)).intValue()));
            i10 += 2;
            if (i10 < arrayList.size()) {
                sb2.append(", ");
            }
        }
        if (!arrayList.isEmpty()) {
            return Boolean.TRUE.equals(bool) ? sb2.toString() : getString(c.k.common_off);
        }
        return getString(Boolean.TRUE.equals(bool) ? c.k.advanced_mac_clone_client_please_select : c.k.common_off);
    }

    private String v2(int i10, int i11) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.set(11, i10);
        instance.set(12, i11);
        instance.set(13, 0);
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "hh:mm a"), Locale.getDefault()).format(instance.getTime());
    }

    private String w2(int i10) {
        if (com.tplink.libtputility.platform.a.o(getContext())) {
            i10 = (((i10 / 12) + 1) * 12) - (i10 % 12);
        }
        return v2(i10 / 2, i10 % 2 == 0 ? 0 : 30);
    }

    private void x2(String str) {
        int i10 = 0;
        if (f37106z.equals(str)) {
            this.f37109v.A(Boolean.FALSE);
            ((t) this.f28066b).f47621n.setVisibility(8);
        } else {
            if (!((AtHomeProfileDetailViewModel) this.f36480l).X2(str)) {
                this.f37109v.A(Boolean.TRUE);
                this.f37109v.E(str);
            }
            ((t) this.f28066b).f47621n.setVisibility(this.f37111x ? 0 : 8);
        }
        ((t) this.f28066b).f47618k.setActionChecked(f37106z.equals(str));
        ((t) this.f28066b).f47616i.setActionChecked("daily".equals(str));
        ((t) this.f28066b).f47619l.setActionChecked("workday".equals(str));
        ((t) this.f28066b).f47614g.setActionChecked("custom".equals(str));
        ((t) this.f28066b).f47611d.setVisibility("daily".equals(str) ? 0 : 8);
        this.f37107t.getRoot().setVisibility("workday".equals(str) ? 0 : 8);
        this.f37108u.getRoot().setVisibility("custom".equals(str) ? 0 : 8);
        TPTextView tPTextView = ((t) this.f28066b).f47622o;
        if (!this.f37111x || f37106z.equals(str)) {
            i10 = 8;
        }
        tPTextView.setVisibility(i10);
        p1();
    }

    private void y2() {
        g.g(((t) this.f28066b).f47612e).r(new u0(this));
        g.g(((t) this.f28066b).f47623p.f47246e).r(new v0(this));
        g.g(((t) this.f28066b).f47623p.f47248g).r(new w0(this));
        g.g(((t) this.f28066b).f47610c.f47218f).r(new x0(this));
        g.g(((t) this.f28066b).f47610c.f47216d).r(new y0(this));
        g.g(((t) this.f28066b).f47610c.f47220h).r(new z0(this));
        g.g(((t) this.f28066b).f47610c.f47221i).r(new a1(this));
        g.g(((t) this.f28066b).f47610c.f47219g).r(new b1(this));
        g.g(((t) this.f28066b).f47610c.f47215c).r(new c1(this));
        g.g(((t) this.f28066b).f47610c.f47217e).r(new d1(this));
    }

    private boolean z2(int i10) {
        return this.f37109v.w(i10);
    }

    /* access modifiers changed from: protected */
    public void A1() {
        if (A2()) {
            b.n(requireContext(), (Integer) null, (CharSequence) null);
            a aVar = new a(this.f36478j);
            aVar.U0(s2());
            ((AtHomeProfileDetailViewModel) this.f36480l).o(aVar);
            return;
        }
        r1();
    }

    /* access modifiers changed from: protected */
    public boolean A2() {
        i V = this.f36479k.V();
        if (V == null || !Objects.equals(V.o(), this.f37109v.o())) {
            return true;
        }
        if (Boolean.FALSE.equals(V.o())) {
            return false;
        }
        if (!Objects.equals(V.s(), this.f37109v.s())) {
            return true;
        }
        if ("daily".equals(V.s()) && com.tplink.apps.feature.parentalcontrols.athome.utils.d.o(V.n(), this.f37109v.n())) {
            return true;
        }
        if ("workday".equals(V.s()) && (!Objects.equals(V.r(), this.f37109v.r()) || !Objects.equals(V.q(), this.f37109v.q()) || com.tplink.apps.feature.parentalcontrols.athome.utils.d.o(V.u(), this.f37109v.u()) || com.tplink.apps.feature.parentalcontrols.athome.utils.d.o(V.t(), this.f37109v.t()))) {
            return true;
        }
        if (!"custom".equals(V.s())) {
            return false;
        }
        if (!Objects.equals(V.p(), this.f37109v.p())) {
            return true;
        }
        return com.tplink.apps.feature.parentalcontrols.athome.utils.d.o(V.l(), this.f37109v.l());
    }

    /* access modifiers changed from: protected */
    public void B1() {
        Boolean bool = Boolean.TRUE;
        x2(bool.equals(this.f37109v.o()) ? this.f37109v.s() : f37106z);
        ((t) this.f28066b).f47612e.setContentText(u2(this.f37109v.n(), bool));
        this.f37107t.f47246e.setContentText(u2(this.f37109v.u(), this.f37109v.r()));
        this.f37107t.f47248g.setContentText(u2(this.f37109v.t(), this.f37109v.q()));
        this.f37108u.f47218f.setContentText(u2(this.f37109v.m(0), Boolean.valueOf(z2(0))));
        this.f37108u.f47216d.setContentText(u2(this.f37109v.m(1), Boolean.valueOf(z2(1))));
        this.f37108u.f47220h.setContentText(u2(this.f37109v.m(2), Boolean.valueOf(z2(2))));
        this.f37108u.f47221i.setContentText(u2(this.f37109v.m(3), Boolean.valueOf(z2(3))));
        this.f37108u.f47219g.setContentText(u2(this.f37109v.m(4), Boolean.valueOf(z2(4))));
        this.f37108u.f47215c.setContentText(u2(this.f37109v.m(5), Boolean.valueOf(z2(5))));
        this.f37108u.f47217e.setContentText(u2(this.f37109v.m(6), Boolean.valueOf(z2(6))));
    }

    /* access modifiers changed from: protected */
    public void C1() {
        ((t) this.f28066b).f47621n.setText(H0(((AtHomeProfileDetailViewModel) this.f36480l).o0()));
        ((t) this.f28066b).f47622o.setText(H0(((AtHomeProfileDetailViewModel) this.f36480l).m0()));
        TPTextView tPTextView = ((t) this.f28066b).f47622o;
        tPTextView.setContentDescription(((t) this.f28066b).f47622o.getText() + ", " + getString(c.k.common_button));
        ((t) this.f28066b).f47618k.getActionRadio().setClickable(false);
        ((t) this.f28066b).f47616i.getActionRadio().setClickable(false);
        ((t) this.f28066b).f47619l.getActionRadio().setClickable(false);
        ((t) this.f28066b).f47614g.getActionRadio().setClickable(false);
        ((t) this.f28066b).f47618k.setOnClickListener(new f1(this));
        ((t) this.f28066b).f47616i.setOnClickListener(new j0(this));
        ((t) this.f28066b).f47619l.setOnClickListener(new k0(this));
        ((t) this.f28066b).f47614g.setOnClickListener(new l0(this));
        ((t) this.f28066b).f47612e.setOnClickListener(new m0(this));
        this.f37107t.f47246e.setOnClickListener(new n0(this));
        this.f37107t.f47248g.setOnClickListener(new o0(this));
        this.f37107t.f47244c.setOnClickListener(new p0(this));
        this.f37108u.f47218f.setOnClickListener(new q0(this));
        this.f37108u.f47216d.setOnClickListener(new r0(this));
        this.f37108u.f47220h.setOnClickListener(new g1(this));
        this.f37108u.f47221i.setOnClickListener(new h1(this));
        this.f37108u.f47219g.setOnClickListener(new i1(this));
        this.f37108u.f47215c.setOnClickListener(new j1(this));
        this.f37108u.f47217e.setOnClickListener(new k1(this));
        ((t) this.f28066b).f47622o.setOnClickListener(new l1(this));
        m3();
        y2();
    }

    /* access modifiers changed from: protected */
    public void G1() {
        ((AtHomeProfileDetailViewModel) this.f36480l).a0().j(getViewLifecycleOwner(), new e1(this));
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        R r10 = this.f36480l;
        return r10 != null && !((AtHomeProfileDetailViewModel) r10).X2(this.f37109v.s()) && A2();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        j1(((t) this.f28066b).f47620m.f22378b);
        B1();
    }

    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    /* access modifiers changed from: protected */
    public void k3(int i10) {
        ((AtHomeProfileDetailViewModel) this.f36480l).X3(this.f37109v);
        getParentFragmentManager().u().y(this).f(c.d.parental_control_container, AtHomeOffTimeEditFragment.m2(i10, this.f36478j)).o((String) null).r();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdaySplitEditFragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l3() {
        /*
            r3 = this;
            R r0 = r3.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r0
            boolean r0 = r0.J0()
            if (r0 == 0) goto L_0x001f
            java.lang.String r0 = r3.f36478j
            com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdaySplitEditFragment r0 = com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdaySplitEditFragment.X3(r0)
            com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.i0 r1 = new com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.i0
            r1.<init>(r3)
            r0.Y3(r1)
            androidx.fragment.app.FragmentManager r1 = r3.getChildFragmentManager()
            java.lang.Class<com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdaySplitEditFragment> r2 = com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdaySplitEditFragment.class
            goto L_0x0033
        L_0x001f:
            java.lang.String r0 = r3.f36478j
            com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment r0 = com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment.Z3(r0)
            com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.t0 r1 = new com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.t0
            r1.<init>(r3)
            r0.b4(r1)
            androidx.fragment.app.FragmentManager r1 = r3.getChildFragmentManager()
            java.lang.Class<com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment> r2 = com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment.class
        L_0x0033:
            java.lang.String r2 = r2.getName()
            r0.show(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeOffTimeFragment.l3():void");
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
        MenuItem menuItem;
        boolean z10;
        if (this.f36481m != null) {
            if (!this.f37111x || Objects.equals(this.f36479k.Z(), this.f37109v.o())) {
                menuItem = this.f36481m;
                z10 = !((AtHomeProfileDetailViewModel) this.f36480l).X2(this.f37109v.s()) && A2() && B2();
            } else {
                menuItem = this.f36481m;
                z10 = Boolean.FALSE.equals(this.f37109v.o());
            }
            menuItem.setEnabled(z10);
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: q2 */
    public t q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        t d10 = t.d(layoutInflater, viewGroup, false);
        this.f37107t = d10.f47623p;
        this.f37108u = d10.f47610c;
        d10.f47620m.f22378b.setTitle(c.h.family_care_off_time);
        setHasOptionsMenu(true);
        j1(d10.f47620m.f22378b);
        return d10;
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        i u22 = ((AtHomeProfileDetailViewModel) this.f36480l).u2();
        this.f37109v = u22;
        if (u22 == null) {
            this.f37109v = new i();
            i V = this.f36479k.V();
            if (V != null) {
                this.f37109v.A(V.o());
                this.f37109v.E(V.s());
                this.f37109v.z(V.n());
                this.f37109v.D(V.r());
                ArrayList arrayList = new ArrayList();
                if (V.u() != null) {
                    arrayList.addAll(V.u());
                }
                this.f37109v.G(arrayList);
                this.f37109v.C(V.q());
                ArrayList arrayList2 = new ArrayList();
                if (V.t() != null) {
                    arrayList2.addAll(V.t());
                }
                this.f37109v.F(arrayList2);
                this.f37109v.B(V.p());
                ArrayList arrayList3 = new ArrayList();
                if (V.l() != null) {
                    arrayList3.addAll(V.l());
                }
                this.f37109v.y(arrayList3);
            } else {
                r1();
            }
        }
        this.f37111x = ((AtHomeProfileDetailViewModel) this.f36480l).Y2();
    }

    /* access modifiers changed from: protected */
    public i s2() {
        i iVar = new i();
        Boolean bool = Boolean.TRUE;
        if (bool.equals(this.f37109v.o())) {
            iVar.A(bool);
            if (Objects.equals(this.f37109v.s(), this.f36479k.a0())) {
                t2(iVar);
            } else {
                r2(iVar);
            }
        } else {
            iVar.A(Boolean.FALSE);
        }
        return iVar;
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
