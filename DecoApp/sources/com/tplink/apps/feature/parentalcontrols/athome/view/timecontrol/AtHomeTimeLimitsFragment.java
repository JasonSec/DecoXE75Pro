package com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.data.parentalcontrols.athome.model.l;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.e3;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.bean.i;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.dialog.b;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.text.TPTextView;
import dagger.hilt.android.AndroidEntryPoint;
import g8.x;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import sb.c;

@AndroidEntryPoint
public class AtHomeTimeLimitsFragment extends x2<x, AtHomeProfileDetailViewModel> {

    /* renamed from: x  reason: collision with root package name */
    private static final String f37113x = "time_limits_mode_off";

    /* renamed from: t  reason: collision with root package name */
    protected l f37114t;

    /* renamed from: u  reason: collision with root package name */
    private e3 f37115u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f37116v;

    /* renamed from: w  reason: collision with root package name */
    private c f37117w;

    private void Z1(l lVar) {
        if (!Objects.equals(this.f37114t.q(), this.f36479k.n0())) {
            lVar.E(this.f37114t.q());
            if (!"daily".equals(this.f37114t.q())) {
                if ("workday".equals(this.f37114t.q())) {
                    lVar.I(this.f37114t.u());
                    lVar.H(this.f37114t.t());
                    lVar.G(this.f37114t.s());
                    lVar.F(this.f37114t.r());
                    return;
                }
                lVar.D(this.f37114t.p());
                lVar.A(this.f37114t.l());
                return;
            }
        } else if ("daily".equals(this.f37114t.q())) {
            if (Objects.equals(this.f37114t.n(), this.f36479k.l0())) {
                return;
            }
        } else if ("workday".equals(this.f37114t.q())) {
            if (!Objects.equals(this.f37114t.u(), this.f36479k.r0())) {
                lVar.I(this.f37114t.u());
            }
            if (!Objects.equals(this.f37114t.t(), this.f36479k.q0())) {
                lVar.H(this.f37114t.t());
            }
            if (!Objects.equals(this.f37114t.s(), this.f36479k.p0())) {
                lVar.G(this.f37114t.s());
            }
            if (Objects.equals(this.f37114t.r(), this.f36479k.o0())) {
                return;
            }
            lVar.F(this.f37114t.r());
            return;
        } else {
            if (!Objects.equals(this.f37114t.p(), this.f36479k.j0())) {
                lVar.D(this.f37114t.p());
            }
            if (!d.o(this.f37114t.l(), this.f36479k.k0())) {
                return;
            }
            lVar.A(this.f37114t.l());
            return;
        }
        lVar.B(this.f37114t.n());
    }

    private l a2(l lVar) {
        l lVar2 = new l();
        lVar2.C(lVar.o());
        lVar2.E(lVar.q() == null ? "daily" : lVar.q());
        lVar2.B(lVar.n());
        lVar2.I(lVar.u());
        lVar2.H(lVar.t());
        lVar2.G(lVar.s());
        lVar2.F(lVar.r());
        lVar2.D(lVar.p());
        ArrayList arrayList = new ArrayList();
        if (lVar.l() != null) {
            arrayList.addAll(lVar.l());
        }
        lVar2.A(arrayList);
        return lVar2;
    }

    private byte b2(boolean z10, int i10) {
        byte byteValue = this.f37114t.p() == null ? 0 : this.f37114t.p().byteValue();
        return (byte) (z10 ? (1 << (6 - i10)) | byteValue : (127 - (1 << (6 - i10))) & byteValue);
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0143  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void c2(java.lang.String r10) {
        /*
            r9 = this;
            java.lang.String r0 = "time_limits_mode_off"
            boolean r1 = r0.equals(r10)
            java.lang.String r2 = "daily"
            r3 = 0
            java.lang.String r4 = "workday"
            r5 = 8
            if (r1 == 0) goto L_0x002a
            com.tplink.apps.data.parentalcontrols.athome.model.l r1 = r9.f37114t
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r1.C(r6)
            T r1 = r9.f28066b
            g8.x r1 = (g8.x) r1
            androidx.recyclerview.widget.RecyclerView r1 = r1.f47714i
            r1.setVisibility(r5)
        L_0x001f:
            T r1 = r9.f28066b
            g8.x r1 = (g8.x) r1
            android.widget.TextView r1 = r1.f47718m
            r1.setVisibility(r5)
            goto L_0x00ba
        L_0x002a:
            R r1 = r9.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.c3(r10)
            r6 = 1
            if (r1 != 0) goto L_0x0059
            com.tplink.apps.data.parentalcontrols.athome.model.l r1 = r9.f37114t
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            r1.C(r7)
            com.tplink.apps.data.parentalcontrols.athome.model.l r1 = r9.f37114t
            r1.E(r10)
            com.tplink.apps.feature.parentalcontrols.athome.adapter.e3 r1 = r9.f37115u
            com.tplink.apps.data.parentalcontrols.athome.model.l r7 = r9.f37114t
            boolean r8 = r9.f37116v
            if (r8 == 0) goto L_0x0055
            R r8 = r9.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r8 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r8
            boolean r8 = r8.c3(r10)
            if (r8 != 0) goto L_0x0054
            goto L_0x0055
        L_0x0054:
            r6 = r3
        L_0x0055:
            r1.U(r7, r6)
            goto L_0x0077
        L_0x0059:
            com.tplink.apps.data.parentalcontrols.athome.model.l r1 = r9.f37114t
            com.tplink.apps.data.parentalcontrols.athome.model.l r1 = r9.a2(r1)
            r1.E(r10)
            com.tplink.apps.feature.parentalcontrols.athome.adapter.e3 r7 = r9.f37115u
            boolean r8 = r9.f37116v
            if (r8 == 0) goto L_0x0074
            R r8 = r9.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r8 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r8
            boolean r8 = r8.c3(r10)
            if (r8 != 0) goto L_0x0073
            goto L_0x0074
        L_0x0073:
            r6 = r3
        L_0x0074:
            r7.U(r1, r6)
        L_0x0077:
            T r1 = r9.f28066b
            g8.x r1 = (g8.x) r1
            androidx.recyclerview.widget.RecyclerView r1 = r1.f47714i
            r1.setVisibility(r3)
            boolean r1 = r9.f37116v
            if (r1 == 0) goto L_0x0094
            boolean r1 = r2.equals(r10)
            if (r1 == 0) goto L_0x0094
            R r1 = r9.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.c3(r2)
            if (r1 == 0) goto L_0x001f
        L_0x0094:
            boolean r1 = r9.f37116v
            if (r1 == 0) goto L_0x00aa
            boolean r1 = r4.equals(r10)
            if (r1 == 0) goto L_0x00aa
            R r1 = r9.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.c3(r4)
            if (r1 != 0) goto L_0x00aa
            goto L_0x001f
        L_0x00aa:
            T r1 = r9.f28066b
            g8.x r1 = (g8.x) r1
            android.widget.TextView r1 = r1.f47718m
            boolean r6 = r9.f37116v
            if (r6 == 0) goto L_0x00b6
            r6 = r3
            goto L_0x00b7
        L_0x00b6:
            r6 = r5
        L_0x00b7:
            r1.setVisibility(r6)
        L_0x00ba:
            T r1 = r9.f28066b
            g8.x r1 = (g8.x) r1
            com.tplink.design.card.TPConstraintCardView r1 = r1.f47720o
            boolean r6 = r4.equals(r10)
            if (r6 == 0) goto L_0x00d6
            boolean r6 = r9.f37116v
            if (r6 == 0) goto L_0x00d4
            R r6 = r9.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r6 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r6
            boolean r6 = r6.c3(r4)
            if (r6 != 0) goto L_0x00d6
        L_0x00d4:
            r6 = r3
            goto L_0x00d7
        L_0x00d6:
            r6 = r5
        L_0x00d7:
            r1.setVisibility(r6)
            T r1 = r9.f28066b
            g8.x r1 = (g8.x) r1
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f47713h
            boolean r6 = r0.equals(r10)
            r1.setActionChecked(r6)
            T r1 = r9.f28066b
            g8.x r1 = (g8.x) r1
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f47712g
            boolean r6 = r2.equals(r10)
            r1.setActionChecked(r6)
            T r1 = r9.f28066b
            g8.x r1 = (g8.x) r1
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f47715j
            boolean r6 = r4.equals(r10)
            r1.setActionChecked(r6)
            T r1 = r9.f28066b
            g8.x r1 = (g8.x) r1
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f47710e
            java.lang.String r6 = "custom"
            boolean r6 = r6.equals(r10)
            r1.setActionChecked(r6)
            boolean r1 = r9.f37116v
            if (r1 == 0) goto L_0x012e
            boolean r1 = r2.equals(r10)
            if (r1 == 0) goto L_0x012e
            R r1 = r9.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.c3(r2)
            if (r1 != 0) goto L_0x012e
        L_0x0124:
            T r10 = r9.f28066b
            g8.x r10 = (g8.x) r10
            com.tplink.design.text.TPTextView r10 = r10.f47719n
            r10.setVisibility(r5)
            goto L_0x0158
        L_0x012e:
            boolean r1 = r9.f37116v
            if (r1 == 0) goto L_0x0143
            boolean r1 = r4.equals(r10)
            if (r1 == 0) goto L_0x0143
            R r1 = r9.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            boolean r1 = r1.c3(r4)
            if (r1 != 0) goto L_0x0143
            goto L_0x0124
        L_0x0143:
            T r1 = r9.f28066b
            g8.x r1 = (g8.x) r1
            com.tplink.design.text.TPTextView r1 = r1.f47719n
            boolean r2 = r9.f37116v
            if (r2 == 0) goto L_0x0154
            boolean r10 = r0.equals(r10)
            if (r10 != 0) goto L_0x0154
            goto L_0x0155
        L_0x0154:
            r3 = r5
        L_0x0155:
            r1.setVisibility(r3)
        L_0x0158:
            r9.p1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeTimeLimitsFragment.c2(java.lang.String):void");
    }

    private void d2(i iVar) {
        int i10;
        int i11;
        l lVar;
        switch (iVar.b()) {
            case 32:
                this.f37114t.B(Integer.valueOf(iVar.c() ? iVar.a().intValue() : 1440));
                return;
            case 33:
                this.f37114t.H(iVar.a());
                this.f37114t.I(Boolean.valueOf(iVar.c()));
                return;
            case 34:
                this.f37114t.F(iVar.a());
                this.f37114t.G(Boolean.valueOf(iVar.c()));
                return;
            case 35:
                lVar = this.f37114t;
                i11 = iVar.a().intValue();
                i10 = 1;
                break;
            case 36:
                lVar = this.f37114t;
                i11 = iVar.a().intValue();
                i10 = 2;
                break;
            case 37:
                lVar = this.f37114t;
                i11 = iVar.a().intValue();
                i10 = 3;
                break;
            case 38:
                lVar = this.f37114t;
                i11 = iVar.a().intValue();
                i10 = 4;
                break;
            case 39:
                lVar = this.f37114t;
                i11 = iVar.a().intValue();
                i10 = 5;
                break;
            case 40:
                lVar = this.f37114t;
                i11 = iVar.a().intValue();
                i10 = 6;
                break;
            case 41:
                lVar = this.f37114t;
                i11 = iVar.a().intValue();
                i10 = 0;
                break;
            default:
                return;
        }
        lVar.z(i10, i11);
        this.f37114t.D(Byte.valueOf(b2(iVar.c(), i10)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f2(View view) {
        if (this.f37117w == null) {
            this.f37117w = new c();
        }
        if (!this.f37117w.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeTimeLimitsFragment", "lambda$initEditView$8", new Object[]{view}))) {
            d2((i) view.getTag());
            p1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g2(View view) {
        if (this.f37117w == null) {
            this.f37117w = new c();
        }
        if (!this.f37117w.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeTimeLimitsFragment", "lambda$initView$2", new Object[]{view}))) {
            c2(f37113x);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h2(View view) {
        if (this.f37117w == null) {
            this.f37117w = new c();
        }
        if (!this.f37117w.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeTimeLimitsFragment", "lambda$initView$3", new Object[]{view}))) {
            r2("daily");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i2(View view) {
        if (this.f37117w == null) {
            this.f37117w = new c();
        }
        if (!this.f37117w.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeTimeLimitsFragment", "lambda$initView$4", new Object[]{view}))) {
            r2("workday");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j2(View view) {
        if (this.f37117w == null) {
            this.f37117w = new c();
        }
        if (!this.f37117w.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeTimeLimitsFragment", "lambda$initView$5", new Object[]{view}))) {
            r2("custom");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k2(View view) {
        if (this.f37117w == null) {
            this.f37117w = new c();
        }
        if (!this.f37117w.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeTimeLimitsFragment", "lambda$initView$6", new Object[]{view}))) {
            x1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_TIME_LIMITS);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l2(View view) {
        if (this.f37117w == null) {
            this.f37117w = new c();
        }
        if (!this.f37117w.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeTimeLimitsFragment", "lambda$initView$7", new Object[]{view}))) {
            s2();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 m2(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        aVar.Q(0);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n2(Boolean bool) {
        b.d();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            r1();
        } else {
            TPSnackBar.p(((x) this.f28066b).getRoot(), getString(c.h.kid_shield_timelimit_fail), new o1());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o2(byte b10) {
        a aVar = this.f36479k;
        if (aVar != null) {
            aVar.f1(Byte.valueOf(b10));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(byte b10, byte b11) {
        a aVar = this.f36479k;
        if (aVar != null) {
            aVar.f1(Byte.valueOf(b10));
            this.f36479k.d1(Byte.valueOf(b11));
        }
    }

    public static AtHomeTimeLimitsFragment q2(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        AtHomeTimeLimitsFragment atHomeTimeLimitsFragment = new AtHomeTimeLimitsFragment();
        atHomeTimeLimitsFragment.setArguments(bundle);
        return atHomeTimeLimitsFragment;
    }

    private void r2(String str) {
        c2(str);
    }

    private void t2() {
        int i10 = 0;
        ((x) this.f28066b).f47712g.getEndIcon().setVisibility((!this.f37116v || !((AtHomeProfileDetailViewModel) this.f36480l).c3("daily")) ? 8 : 0);
        ((x) this.f28066b).f47715j.getEndIcon().setVisibility((!this.f37116v || !((AtHomeProfileDetailViewModel) this.f36480l).c3("workday")) ? 8 : 0);
        ((x) this.f28066b).f47710e.getEndIcon().setVisibility(this.f37116v ? 0 : 8);
        ((x) this.f28066b).f47720o.setVisibility((!this.f37116v || !((AtHomeProfileDetailViewModel) this.f36480l).c3("workday")) ? 0 : 8);
        if (((AtHomeProfileDetailViewModel) this.f36480l).D0()) {
            T t10 = this.f28066b;
            ((x) t10).f47719n.setVisibility((!this.f37116v || !((x) t10).f47710e.I()) ? 8 : 0);
            T t11 = this.f28066b;
            TextView textView = ((x) t11).f47718m;
            if (!this.f37116v || !((x) t11).f47710e.I()) {
                i10 = 8;
            }
            textView.setVisibility(i10);
            return;
        }
        ((x) this.f28066b).f47719n.setVisibility(this.f37116v ? 0 : 8);
        TextView textView2 = ((x) this.f28066b).f47718m;
        if (!this.f37116v) {
            i10 = 8;
        }
        textView2.setVisibility(i10);
    }

    /* access modifiers changed from: protected */
    public void A1() {
        if (e2()) {
            b.n(requireContext(), (Integer) null, (CharSequence) null);
            a aVar = new a(this.f36478j);
            aVar.Y0(Y1());
            ((AtHomeProfileDetailViewModel) this.f36480l).o(aVar);
            return;
        }
        r1();
    }

    /* access modifiers changed from: protected */
    public void B1() {
        c2(Boolean.TRUE.equals(this.f37114t.o()) ? this.f37114t.q() : f37113x);
        this.f37115u.l(new x1(this));
    }

    /* access modifiers changed from: protected */
    public void C1() {
        e3 e3Var = new e3();
        this.f37115u = e3Var;
        ((x) this.f28066b).f47714i.setAdapter(e3Var);
        ((x) this.f28066b).f47718m.setText(H0(((AtHomeProfileDetailViewModel) this.f36480l).q0()));
        ((x) this.f28066b).f47719n.setText(H0(((AtHomeProfileDetailViewModel) this.f36480l).m0()));
        TPTextView tPTextView = ((x) this.f28066b).f47719n;
        tPTextView.setContentDescription(((x) this.f28066b).f47719n.getText() + ", " + getString(c.k.common_button));
        ((x) this.f28066b).f47713h.getActionRadio().setClickable(false);
        ((x) this.f28066b).f47712g.getActionRadio().setClickable(false);
        ((x) this.f28066b).f47715j.getActionRadio().setClickable(false);
        ((x) this.f28066b).f47710e.getActionRadio().setClickable(false);
        ((x) this.f28066b).f47713h.setOnClickListener(new p1(this));
        ((x) this.f28066b).f47712g.setOnClickListener(new q1(this));
        ((x) this.f28066b).f47715j.setOnClickListener(new r1(this));
        ((x) this.f28066b).f47710e.setOnClickListener(new s1(this));
        ((x) this.f28066b).f47719n.setOnClickListener(new t1(this));
        ((x) this.f28066b).f47708c.setOnClickListener(new u1(this));
        t2();
    }

    /* access modifiers changed from: protected */
    public void G1() {
        ((AtHomeProfileDetailViewModel) this.f36480l).a0().j(this, new n1(this));
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        R r10 = this.f36480l;
        return r10 != null && !((AtHomeProfileDetailViewModel) r10).c3(this.f37114t.q()) && e2();
    }

    /* access modifiers changed from: protected */
    /* renamed from: X1 */
    public x q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        x d10 = x.d(layoutInflater, viewGroup, false);
        d10.f47717l.f22378b.setTitle(c.k.device_owner_daily_time_title);
        d10.f47717l.f22378b.setNavigationIcon(c.f.mp_svg_nav_arrow_start);
        setHasOptionsMenu(true);
        j1(d10.f47717l.f22378b);
        return d10;
    }

    /* access modifiers changed from: protected */
    public l Y1() {
        l lVar = new l();
        Boolean bool = Boolean.TRUE;
        if (bool.equals(this.f37114t.o())) {
            lVar.C(bool);
            Z1(lVar);
        } else {
            lVar.C(Boolean.FALSE);
        }
        return lVar;
    }

    /* access modifiers changed from: protected */
    public boolean e2() {
        l i02 = this.f36479k.i0();
        if (i02 == null || !Objects.equals(i02.o(), this.f37114t.o())) {
            return true;
        }
        if (Boolean.FALSE.equals(i02.o())) {
            return false;
        }
        if (!Objects.equals(i02.q(), this.f37114t.q())) {
            return true;
        }
        if ("daily".equals(i02.q()) && !Objects.equals(i02.n(), this.f37114t.n())) {
            return true;
        }
        if ("workday".equals(i02.q()) && (!Objects.equals(i02.u(), this.f37114t.u()) || !Objects.equals(i02.s(), this.f37114t.s()) || !Objects.equals(i02.t(), this.f37114t.t()) || !Objects.equals(i02.r(), this.f37114t.r()))) {
            return true;
        }
        if (!"custom".equals(i02.q())) {
            return false;
        }
        if (!Objects.equals(i02.p(), this.f37114t.p())) {
            return true;
        }
        return d.o(i02.l(), this.f37114t.l());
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

    public /* bridge */ /* synthetic */ LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return super.onGetLayoutInflater(bundle);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00f3, code lost:
        if (r2.equals(r7.f37114t.u()) == false) goto L_0x00f6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void p1() {
        /*
            r7 = this;
            android.view.MenuItem r0 = r7.f36481m
            if (r0 == 0) goto L_0x00fa
            boolean r0 = r7.f37116v
            r1 = 1
            java.lang.String r2 = "workday"
            java.lang.String r3 = "custom"
            r4 = 0
            if (r0 == 0) goto L_0x009b
            com.tplink.apps.data.parentalcontrols.athome.model.a r0 = r7.f36479k
            java.lang.Boolean r0 = r0.m0()
            com.tplink.apps.data.parentalcontrols.athome.model.l r5 = r7.f37114t
            java.lang.Boolean r5 = r5.o()
            boolean r0 = java.util.Objects.equals(r0, r5)
            if (r0 != 0) goto L_0x009b
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            com.tplink.apps.data.parentalcontrols.athome.model.l r5 = r7.f37114t
            java.lang.Boolean r5 = r5.o()
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L_0x008c
            R r5 = r7.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r5 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r5
            com.tplink.apps.data.parentalcontrols.athome.model.l r6 = r7.f37114t
            java.lang.String r6 = r6.q()
            boolean r5 = r5.c3(r6)
            if (r5 != 0) goto L_0x008c
            android.view.MenuItem r5 = r7.f36481m
            boolean r6 = r7.e2()
            if (r6 == 0) goto L_0x0087
            com.tplink.apps.data.parentalcontrols.athome.model.l r6 = r7.f37114t
            java.lang.String r6 = r6.q()
            boolean r3 = r3.equals(r6)
            if (r3 == 0) goto L_0x0062
            com.tplink.apps.data.parentalcontrols.athome.model.l r3 = r7.f37114t
            java.lang.Byte r3 = r3.p()
            java.lang.Byte r6 = java.lang.Byte.valueOf(r4)
            boolean r3 = java.util.Objects.equals(r3, r6)
            if (r3 != 0) goto L_0x0087
        L_0x0062:
            com.tplink.apps.data.parentalcontrols.athome.model.l r3 = r7.f37114t
            java.lang.String r3 = r3.q()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0088
            com.tplink.apps.data.parentalcontrols.athome.model.l r2 = r7.f37114t
            java.lang.Boolean r2 = r2.s()
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L_0x0088
            com.tplink.apps.data.parentalcontrols.athome.model.l r2 = r7.f37114t
            java.lang.Boolean r2 = r2.u()
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0087
            goto L_0x0088
        L_0x0087:
            r1 = r4
        L_0x0088:
            r5.setEnabled(r1)
            goto L_0x00fa
        L_0x008c:
            android.view.MenuItem r0 = r7.f36481m
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            com.tplink.apps.data.parentalcontrols.athome.model.l r2 = r7.f37114t
            java.lang.Boolean r2 = r2.o()
            boolean r1 = r1.equals(r2)
            goto L_0x00f7
        L_0x009b:
            android.view.MenuItem r0 = r7.f36481m
            R r5 = r7.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r5 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r5
            com.tplink.apps.data.parentalcontrols.athome.model.l r6 = r7.f37114t
            java.lang.String r6 = r6.q()
            boolean r5 = r5.c3(r6)
            if (r5 != 0) goto L_0x00f6
            boolean r5 = r7.e2()
            if (r5 == 0) goto L_0x00f6
            com.tplink.apps.data.parentalcontrols.athome.model.l r5 = r7.f37114t
            java.lang.String r5 = r5.q()
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L_0x00cf
            com.tplink.apps.data.parentalcontrols.athome.model.l r3 = r7.f37114t
            java.lang.Byte r3 = r3.p()
            java.lang.Byte r5 = java.lang.Byte.valueOf(r4)
            boolean r3 = java.util.Objects.equals(r3, r5)
            if (r3 != 0) goto L_0x00f6
        L_0x00cf:
            com.tplink.apps.data.parentalcontrols.athome.model.l r3 = r7.f37114t
            java.lang.String r3 = r3.q()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x00f7
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            com.tplink.apps.data.parentalcontrols.athome.model.l r3 = r7.f37114t
            java.lang.Boolean r3 = r3.s()
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x00f7
            com.tplink.apps.data.parentalcontrols.athome.model.l r3 = r7.f37114t
            java.lang.Boolean r3 = r3.u()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x00f6
            goto L_0x00f7
        L_0x00f6:
            r1 = r4
        L_0x00f7:
            r0.setEnabled(r1)
        L_0x00fa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeTimeLimitsFragment.p1():void");
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        l i02 = this.f36479k.i0();
        this.f37114t = new l();
        if (i02 != null) {
            this.f37114t = a2(i02);
        } else {
            r1();
        }
        this.f37116v = ((AtHomeProfileDetailViewModel) this.f36480l).d3();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdaySplitEditFragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void s2() {
        /*
            r3 = this;
            R r0 = r3.f36480l
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r0
            boolean r0 = r0.J0()
            if (r0 == 0) goto L_0x001f
            java.lang.String r0 = r3.f36478j
            com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdaySplitEditFragment r0 = com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdaySplitEditFragment.X3(r0)
            com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.v1 r1 = new com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.v1
            r1.<init>(r3)
            r0.Y3(r1)
            androidx.fragment.app.FragmentManager r1 = r3.getChildFragmentManager()
            java.lang.Class<com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdaySplitEditFragment> r2 = com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdaySplitEditFragment.class
            goto L_0x0033
        L_0x001f:
            java.lang.String r0 = r3.f36478j
            com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment r0 = com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment.Z3(r0)
            com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.w1 r1 = new com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.w1
            r1.<init>(r3)
            r0.b4(r1)
            androidx.fragment.app.FragmentManager r1 = r3.getChildFragmentManager()
            java.lang.Class<com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment> r2 = com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment.class
        L_0x0033:
            java.lang.String r2 = r2.getName()
            r0.show(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeTimeLimitsFragment.s2():void");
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
