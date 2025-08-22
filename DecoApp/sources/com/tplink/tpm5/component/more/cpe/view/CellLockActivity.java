package com.tplink.tpm5.component.more.cpe.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.design.extentions.f;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.repository.bo.CellLockInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.CellLockLteBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.CellLockNrBean;
import com.tplink.tpm5.component.more.cpe.view.CellLockContainerFragment;
import com.tplink.tpm5.component.more.cpe.viewmodel.r;
import gk.u0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class CellLockActivity extends BaseActivity<u0> {

    /* renamed from: x1  reason: collision with root package name */
    private static final int f62042x1 = 9;
    /* access modifiers changed from: private */
    public r Q;
    private MenuItem S;
    /* access modifiers changed from: private */
    public Integer W = -1;
    /* access modifiers changed from: private */
    public String X = "";
    private String Y = null;
    /* access modifiers changed from: private */
    public String Z = null;

    /* renamed from: b1  reason: collision with root package name */
    private final g<Intent> f62043b1 = registerForActivityResult(new b.n(), new o(this));

    /* renamed from: i1  reason: collision with root package name */
    private final g<Intent> f62044i1 = registerForActivityResult(new b.n(), new w(this));

    /* renamed from: v1  reason: collision with root package name */
    private sb.c f62045v1;

    class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f62046a;

        a(String str) {
            this.f62046a = str;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().equals("00")) {
                editable.delete(0, 1);
            }
            if (editable.length() > 9) {
                editable.delete(8, editable.length() - 1);
            }
            if (CellLockActivity.this.Q.y(((u0) CellLockActivity.this.J).f85600m.getText())) {
                tPTextField = ((u0) CellLockActivity.this.J).f85600m;
                str = null;
            } else {
                tPTextField = ((u0) CellLockActivity.this.J).f85600m;
                str = this.f62046a;
            }
            tPTextField.setError((CharSequence) str);
            CellLockActivity.this.g4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f62048a;

        b(String str) {
            this.f62048a = str;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().equals("00")) {
                editable.delete(0, 1);
            }
            if (editable.length() > 9) {
                editable.delete(8, editable.length() - 1);
            }
            if (CellLockActivity.this.Q.w(((u0) CellLockActivity.this.J).f85590c.getText())) {
                tPTextField = ((u0) CellLockActivity.this.J).f85590c;
                str = null;
            } else {
                tPTextField = ((u0) CellLockActivity.this.J).f85590c;
                str = CellLockActivity.this.getString(R.string.cell_lock_range_invalid_multi, new Object[]{this.f62048a});
            }
            tPTextField.setError((CharSequence) str);
            CellLockActivity.this.g4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class c implements TextWatcher {
        c() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().equals("00")) {
                editable.delete(0, 1);
            }
            if (editable.length() > 9) {
                editable.delete(8, editable.length() - 1);
            }
            if (CellLockActivity.this.Q.z(((u0) CellLockActivity.this.J).f85601n.getText())) {
                tPTextField = ((u0) CellLockActivity.this.J).f85601n;
                str = null;
            } else {
                tPTextField = ((u0) CellLockActivity.this.J).f85601n;
                CellLockActivity cellLockActivity = CellLockActivity.this;
                str = cellLockActivity.getString(R.string.cell_lock_range_invalid, new Object[]{cellLockActivity.Q.k().getPciRange().get(0), CellLockActivity.this.Q.k().getPciRange().get(1)});
            }
            tPTextField.setError((CharSequence) str);
            CellLockActivity.this.g4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class d implements TextWatcher {
        d() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().equals("00")) {
                editable.delete(0, 1);
            }
            if (editable.length() > 9) {
                editable.delete(8, editable.length() - 1);
            }
            if (CellLockActivity.this.Q.x(((u0) CellLockActivity.this.J).f85599l.getText(), CellLockActivity.this.X, CellLockActivity.this.W)) {
                tPTextField = ((u0) CellLockActivity.this.J).f85599l;
                str = null;
            } else {
                tPTextField = ((u0) CellLockActivity.this.J).f85599l;
                str = CellLockActivity.this.Z;
            }
            tPTextField.setError((CharSequence) str);
            CellLockActivity.this.g4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class e implements CellLockContainerFragment.a {
        e() {
        }

        public void a() {
            ((u0) CellLockActivity.this.J).f85589b.setContentText(CellLockActivity.this.Q.i());
            CellLockActivity cellLockActivity = CellLockActivity.this;
            cellLockActivity.h4(cellLockActivity.Q.i());
            TPTwoLineItemView tPTwoLineItemView = ((u0) CellLockActivity.this.J).f85602o;
            tPTwoLineItemView.setContentText(CellLockActivity.this.Q.r() + CellLockActivity.this.getString(R.string.cell_lock_scs_unit_suffix));
            CellLockActivity cellLockActivity2 = CellLockActivity.this;
            cellLockActivity2.j4(Integer.valueOf(cellLockActivity2.W3(cellLockActivity2.Q.r())));
            CellLockActivity.this.k4();
            ((u0) CellLockActivity.this.J).f85599l.setText(CellLockActivity.this.Q.p());
            ((u0) CellLockActivity.this.J).f85601n.setText(CellLockActivity.this.Q.q());
            ((u0) CellLockActivity.this.J).f85597j.setVisibility(0);
            ((u0) CellLockActivity.this.J).f85594g.setVisibility(0);
            CellLockActivity.this.g4();
            CellLockActivity.this.Q.h();
        }

        public void b() {
            ((u0) CellLockActivity.this.J).f85596i.setActionChecked(false);
            ((u0) CellLockActivity.this.J).f85596i.K(false);
            ((u0) CellLockActivity.this.J).f85597j.setVisibility(8);
            ((u0) CellLockActivity.this.J).f85594g.setVisibility(8);
            CellLockActivity.this.Q.h();
            CellLockActivity.this.g4();
        }
    }

    private void A3() {
        l2(R.string.common_cell_lock);
        ((u0) this.J).f85592e.F(true);
        ((u0) this.J).f85596i.F(true);
        if (this.Q.v()) {
            ((u0) this.J).f85603p.getRoot().setVisibility(0);
        }
        ((u0) this.J).f85602o.setOnClickListener(new s(this));
        ((u0) this.J).f85589b.setOnClickListener(new t(this));
        q3(false);
    }

    private boolean B3() {
        return C3() || E3();
    }

    private boolean C3() {
        if (this.Q.j() == null && ((u0) this.J).f85592e.I()) {
            return true;
        }
        if (this.Q.j() == null) {
            return false;
        }
        if (!this.Q.j().isCellLockLteEnable()) {
            return ((u0) this.J).f85592e.I();
        }
        if (((u0) this.J).f85592e.I() && ((u0) this.J).f85600m.getText().equals(String.valueOf(this.Q.j().getPci()))) {
            return !((u0) this.J).f85590c.getText().equals(String.valueOf(this.Q.j().getEarfcn()));
        }
        return true;
    }

    private boolean D3() {
        return !((u0) this.J).f85592e.I() || (((u0) this.J).f85592e.I() && this.Q.y(((u0) this.J).f85600m.getText()) && this.Q.w(((u0) this.J).f85590c.getText()));
    }

    private boolean E3() {
        if (this.Q.k() == null && ((u0) this.J).f85596i.I()) {
            return true;
        }
        if (this.Q.k() == null) {
            return false;
        }
        if (!this.Q.k().isCellLockNrEnable()) {
            return ((u0) this.J).f85596i.I();
        }
        if (!((u0) this.J).f85596i.I() || !((u0) this.J).f85601n.getText().equals(String.valueOf(this.Q.k().getPci())) || !((u0) this.J).f85599l.getText().equals(String.valueOf(this.Q.k().getNrarfcn()))) {
            return true;
        }
        if (Objects.equals(this.Q.k().getScs(), this.W) || this.Q.k().getBandCoupleInfo() != null) {
            return !Objects.equals(this.Q.k().getBand(), this.X) && this.Q.k().getBandCoupleInfo() == null;
        }
        return true;
    }

    private boolean F3() {
        boolean z10 = ((u0) this.J).f85596i.I() && this.Q.z(((u0) this.J).f85601n.getText()) && this.Q.x(((u0) this.J).f85599l.getText(), this.X, this.W);
        boolean z11 = (this.Q.k() != null && this.Q.k().getBandCoupleInfo() == null) || (this.W.intValue() != -1 && !"".equals(this.X));
        if (((u0) this.J).f85596i.I()) {
            return z10 && z11;
        }
        return true;
    }

    private boolean G3() {
        return D3() && F3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            if (this.Q.v()) {
                onPageReadOnly(((u0) this.J).getRoot());
                ((u0) this.J).f85592e.setActionChecked(!z10);
            } else if (z10) {
                o3();
            } else {
                ((u0) this.J).f85593f.setVisibility(8);
                ((u0) this.J).f85592e.K(false);
            }
            g4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            if (this.Q.v()) {
                onPageReadOnly(((u0) this.J).getRoot());
                ((u0) this.J).f85596i.setActionChecked(!z10);
            } else if (z10) {
                p3();
            } else {
                ((u0) this.J).f85597j.setVisibility(8);
                ((u0) this.J).f85594g.setVisibility(8);
                ((u0) this.J).f85596i.K(false);
            }
            g4();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int J3(List list, List list2) {
        if (!list.isEmpty() && !list2.isEmpty()) {
            return ((Integer) list.get(0)).intValue() - ((Integer) list2.get(0)).intValue();
        }
        if (!list.isEmpty()) {
            return -1;
        }
        list2.isEmpty();
        return 1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(String str, View view, boolean z10) {
        if (z10) {
            ((u0) this.J).f85590c.setError((CharSequence) null);
            ((u0) this.J).f85590c.setHelperText(getString(R.string.cell_lock_range_hint_multi, new Object[]{str}));
            return;
        }
        ((u0) this.J).f85590c.setHelperText((CharSequence) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(View view, boolean z10) {
        if (z10) {
            ((u0) this.J).f85599l.setError((CharSequence) null);
            ((u0) this.J).f85599l.setHelperText(this.Y);
            return;
        }
        ((u0) this.J).f85599l.setHelperText((CharSequence) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(String str, View view, boolean z10) {
        if (z10) {
            ((u0) this.J).f85600m.setError((CharSequence) null);
            ((u0) this.J).f85600m.setHelperText(str);
            return;
        }
        ((u0) this.J).f85600m.setHelperText((CharSequence) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(View view, boolean z10) {
        if (z10) {
            ((u0) this.J).f85601n.setError((CharSequence) null);
            ((u0) this.J).f85601n.setHelperText(getString(R.string.cell_lock_range_hint, new Object[]{this.Q.k().getPciRange().get(0), this.Q.k().getPciRange().get(1)}));
            return;
        }
        ((u0) this.J).f85601n.setHelperText((CharSequence) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(View view) {
        if (this.f62045v1 == null) {
            this.f62045v1 = new sb.c();
        }
        if (!this.f62045v1.b(sb.d.b("com/tplink/tpm5/component/more/cpe/view/CellLockActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.Q.v()) {
                onPageReadOnly(((u0) this.J).getRoot());
            } else {
                u3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(View view) {
        if (this.f62045v1 == null) {
            this.f62045v1 = new sb.c();
        }
        if (!this.f62045v1.b(sb.d.b("com/tplink/tpm5/component/more/cpe/view/CellLockActivity", "lambda$initView$3", new Object[]{view}))) {
            if (this.Q.v()) {
                onPageReadOnly(((u0) this.J).getRoot());
            } else {
                t3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(ActivityResult activityResult) {
        if (activityResult.c() == -1 && activityResult.b() != null) {
            String stringExtra = activityResult.b().getStringExtra(CellLockSettingActivity.X);
            TPTwoLineItemView tPTwoLineItemView = ((u0) this.J).f85602o;
            tPTwoLineItemView.setContentText(stringExtra + getString(R.string.cell_lock_scs_unit_suffix));
            j4(Integer.valueOf(W3(stringExtra)));
            ((u0) this.J).f85599l.setVisibility(0);
            k4();
            g4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(ActivityResult activityResult) {
        if (activityResult.c() == -1 && activityResult.b() != null) {
            h4(activityResult.b().getStringExtra(CellLockSettingActivity.X));
            ((u0) this.J).f85589b.setContentText(this.X);
            ((u0) this.J).f85602o.setContentText((int) R.string.common_required);
            ((u0) this.J).f85599l.setText((String) null);
            ((u0) this.J).f85599l.setError((CharSequence) null);
            ((u0) this.J).f85599l.setVisibility(8);
            g4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(DialogInterface dialogInterface, int i10) {
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(View view) {
        K1(FeedBackWebActivity.class);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void U3(androidx.appcompat.app.c cVar) {
        TextView textView = (TextView) cVar.findViewById(16908299);
        if (textView != null) {
            textView.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(DialogInterface dialogInterface, int i10) {
        finish();
    }

    /* access modifiers changed from: private */
    public int W3(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return -1;
        }
    }

    private void X3() {
        CellLockLteBean cellLockLteBean;
        CellLockInfoBean cellLockInfoBean = new CellLockInfoBean();
        CellLockNrBean cellLockNrBean = null;
        if (C3()) {
            cellLockLteBean = new CellLockLteBean();
            cellLockLteBean.setEnable(Boolean.valueOf(((u0) this.J).f85592e.I()));
            if (((u0) this.J).f85592e.I()) {
                cellLockLteBean.setPci(Integer.valueOf(W3(((u0) this.J).f85600m.getText())));
                cellLockLteBean.setEarfcn(Integer.valueOf(W3(((u0) this.J).f85590c.getText())));
            }
        } else {
            cellLockLteBean = null;
        }
        cellLockInfoBean.setCellLockLte(cellLockLteBean);
        if (E3()) {
            cellLockNrBean = new CellLockNrBean();
            cellLockNrBean.setEnable(Boolean.valueOf(((u0) this.J).f85596i.I()));
            if (((u0) this.J).f85596i.I()) {
                cellLockNrBean.setPci(Integer.valueOf(W3(((u0) this.J).f85601n.getText())));
                cellLockNrBean.setNrarfcn(Integer.valueOf(W3(((u0) this.J).f85599l.getText())));
                cellLockNrBean.setScs(this.W);
                cellLockNrBean.setBand(this.X);
            }
        }
        cellLockInfoBean.setCellLockNr(cellLockNrBean);
        this.Q.H(cellLockInfoBean);
    }

    private void Y3(String str) {
        ((u0) this.J).f85590c.addTextChangedListener(new b(str));
    }

    private void Z3() {
        new x2.b(this).B(R.string.common_ok, new u(this)).m(R.string.cell_lock_conflict_with_band_tip).O();
    }

    private void a4(Boolean bool, boolean z10) {
        int i10 = 0;
        if (Boolean.TRUE.equals(bool)) {
            ((u0) this.J).f85597j.setVisibility(0);
            Group group = ((u0) this.J).f85594g;
            if (!z10) {
                i10 = 8;
            }
            group.setVisibility(i10);
            ((u0) this.J).f85596i.K(true);
            return;
        }
        ((u0) this.J).f85597j.setVisibility(8);
        ((u0) this.J).f85594g.setVisibility(8);
        ((u0) this.J).f85596i.K(false);
    }

    private void b4() {
        f.o(new x2.b(this).B(R.string.common_ok, (DialogInterface.OnClickListener) null).n(com.tplink.tpm5.util.spannable.d.H().o(this, R.string.cell_lock_set_failed_need_support, getString(R.string.common_technical_support), "sans-serif-medium", true, nk.b.r(this), nk.b.u(this), new z(this))), new a0());
    }

    private void c4(int i10) {
        new x2.b(this, 2132017987).B(R.string.cell_lock_leave_anyway, new q(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).m(i10).O();
    }

    private void d4() {
        this.Q.l().j(this, new e0(this));
        this.Q.s().j(this, new p(this));
    }

    /* access modifiers changed from: private */
    public void e4(CellLockInfoBean cellLockInfoBean) {
        if (cellLockInfoBean != null) {
            if (cellLockInfoBean.getCellLockLte() != null) {
                this.Q.F(cellLockInfoBean.getCellLockLte());
                y3();
                w3();
                k3();
                ((u0) this.J).f85591d.setVisibility(0);
                m3(cellLockInfoBean.getCellLockLte());
            } else {
                this.Q.F((CellLockLteBean) null);
                ((u0) this.J).f85591d.setVisibility(8);
            }
            if (cellLockInfoBean.getCellLockNr() != null) {
                this.Q.G(cellLockInfoBean.getCellLockNr());
                h4(cellLockInfoBean.getCellLockNr().getBand());
                j4(cellLockInfoBean.getCellLockNr().getScs());
                z3();
                x3();
                l3();
                ((u0) this.J).f85595h.setVisibility(0);
                n3(cellLockInfoBean.getCellLockNr());
            } else {
                this.Q.G((CellLockNrBean) null);
                ((u0) this.J).f85595h.setVisibility(8);
            }
            q3(false);
        }
    }

    private void f4(CellLockLteBean cellLockLteBean) {
        TPSingleLineItemView tPSingleLineItemView;
        ((u0) this.J).f85592e.setActionChecked(cellLockLteBean.getEnable().booleanValue());
        boolean z10 = false;
        if (Boolean.TRUE.equals(cellLockLteBean.getEnable())) {
            ((u0) this.J).f85593f.setVisibility(0);
            tPSingleLineItemView = ((u0) this.J).f85592e;
            z10 = true;
        } else {
            ((u0) this.J).f85593f.setVisibility(8);
            tPSingleLineItemView = ((u0) this.J).f85592e;
        }
        tPSingleLineItemView.K(z10);
        if (!(cellLockLteBean.getPci() == null || cellLockLteBean.getPci().intValue() == -1)) {
            ((u0) this.J).f85600m.setText(cellLockLteBean.getPci().toString());
        }
        if (cellLockLteBean.getEarfcn() != null && cellLockLteBean.getEarfcn().intValue() != -1) {
            ((u0) this.J).f85590c.setText(cellLockLteBean.getEarfcn().toString());
        }
    }

    /* access modifiers changed from: private */
    public void g4() {
        q3(B3() && G3() && !this.Q.v());
    }

    /* access modifiers changed from: private */
    public void h4(String str) {
        if (str == null) {
            str = "";
        }
        this.X = str;
    }

    private void i4(CellLockNrBean cellLockNrBean) {
        ((u0) this.J).f85596i.setActionChecked(cellLockNrBean.getEnable().booleanValue());
        a4(cellLockNrBean.getEnable(), cellLockNrBean.getNrarfcnRange() == null);
        if (!Boolean.FALSE.equals(cellLockNrBean.getEnable())) {
            if (!(cellLockNrBean.getPci() == null || cellLockNrBean.getPci().intValue() == -1)) {
                ((u0) this.J).f85601n.setText(cellLockNrBean.getPci().toString());
            }
            if (!(cellLockNrBean.getNrarfcn() == null || cellLockNrBean.getNrarfcn().intValue() == -1)) {
                ((u0) this.J).f85599l.setText(cellLockNrBean.getNrarfcn().toString());
            }
            if (!(cellLockNrBean.getScs() == null || cellLockNrBean.getScs().intValue() == -1)) {
                TPTwoLineItemView tPTwoLineItemView = ((u0) this.J).f85602o;
                tPTwoLineItemView.setContentText(cellLockNrBean.getScs() + getString(R.string.cell_lock_scs_unit_suffix));
            }
            if (cellLockNrBean.getBand() != null && !cellLockNrBean.getBand().equals("")) {
                ((u0) this.J).f85589b.setContentText(cellLockNrBean.getBand());
            }
        }
    }

    /* access modifiers changed from: private */
    public void j4(Integer num) {
        this.W = Integer.valueOf(num != null ? num.intValue() : -1);
    }

    private void k3() {
        ((u0) this.J).f85592e.F(false);
        ((u0) this.J).f85592e.setActionMode(3);
        ((u0) this.J).f85592e.setActionCheckedChangeListener(new x(this));
    }

    /* access modifiers changed from: private */
    public void k4() {
        List list;
        Map map = this.Q.k().getBandCoupleInfo().get(this.X);
        if (map != null && (list = (List) map.get(this.W)) != null && list.size() > 1) {
            this.Y = getString(R.string.cell_lock_range_hint, new Object[]{list.get(0), list.get(1)});
            this.Z = getString(R.string.cell_lock_range_invalid, new Object[]{list.get(0), list.get(1)});
        }
    }

    private void l3() {
        ((u0) this.J).f85596i.F(false);
        ((u0) this.J).f85596i.setActionMode(3);
        ((u0) this.J).f85596i.setActionCheckedChangeListener(new d0(this));
    }

    private void m3(CellLockLteBean cellLockLteBean) {
        if (this.Q.t(cellLockLteBean)) {
            f4(cellLockLteBean);
            return;
        }
        ((u0) this.J).f85592e.getActionSwitch().setClickable(false);
        ((u0) this.J).f85592e.setActionChecked(false);
    }

    private void n3(CellLockNrBean cellLockNrBean) {
        if (this.Q.u(cellLockNrBean)) {
            i4(cellLockNrBean);
            return;
        }
        ((u0) this.J).f85596i.getActionSwitch().setClickable(false);
        ((u0) this.J).f85596i.setActionChecked(false);
    }

    private void o3() {
        ((u0) this.J).f85593f.setVisibility(0);
        ((u0) this.J).f85592e.K(true);
    }

    private void p3() {
        Group group;
        if (Objects.isNull(this.Q.k().getBandCoupleInfo())) {
            group = ((u0) this.J).f85597j;
        } else if (this.Q.k().isCellLockNrEnable()) {
            ((u0) this.J).f85597j.setVisibility(0);
            group = ((u0) this.J).f85594g;
        } else {
            CellLockContainerFragment s32 = s3();
            s32.F3(new e());
            s32.show(B0(), CellLockContainerFragment.class.getName());
            return;
        }
        group.setVisibility(0);
        ((u0) this.J).f85596i.K(true);
    }

    private void q3(boolean z10) {
        MenuItem menuItem = this.S;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    private void t3() {
        ArrayList arrayList = new ArrayList(this.Q.k().getSortedBandList());
        Intent intent = new Intent(this, CellLockSettingActivity.class);
        intent.putStringArrayListExtra(CellLockSettingActivity.Y, arrayList);
        intent.putExtra(CellLockSettingActivity.W, this.X);
        intent.putExtra(CellLockSettingActivity.S, 0);
        this.f62044i1.b(intent);
    }

    private void u3() {
        ArrayList arrayList = new ArrayList();
        for (Integer num : this.Q.k().getSortedScsList(this.X)) {
            arrayList.add(num.toString());
        }
        Intent intent = new Intent(this, CellLockSettingActivity.class);
        intent.putStringArrayListExtra(CellLockSettingActivity.Y, arrayList);
        intent.putExtra(CellLockSettingActivity.W, this.W.toString());
        intent.putExtra(CellLockSettingActivity.S, 1);
        this.f62043b1.b(intent);
    }

    /* access modifiers changed from: private */
    public void v3(Integer num) {
        if (num == null) {
            q3(false);
            com.tplink.design.dialog.b.l(this);
        } else if (num.intValue() == 0) {
            com.tplink.design.dialog.b.t(this, Integer.valueOf(R.string.common_succeeded));
            q3(false);
            finish();
        } else if (num.intValue() == -1) {
            com.tplink.design.dialog.b.t(this, Integer.valueOf(R.string.common_succeeded));
            q3(false);
            Z3();
        } else {
            com.tplink.design.dialog.b.d();
            if (num.intValue() == 1) {
                nk.b.D(getString(R.string.common_failed), ((u0) this.J).getRoot());
            } else {
                b4();
            }
            q3(true);
        }
    }

    private void w3() {
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList(this.Q.j().getBandCoupleInfo().values());
        Collections.sort(arrayList, new b0());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (i10 != arrayList.size() - 1) {
                sb2.append(((List) arrayList.get(i10)).get(0));
                sb2.append("-");
                sb2.append(((List) arrayList.get(i10)).get(1));
                sb2.append(", ");
            } else {
                sb2.append(((List) arrayList.get(i10)).get(0));
                sb2.append("-");
                sb2.append(((List) arrayList.get(i10)).get(1));
            }
        }
        String sb3 = sb2.toString();
        EditText editText = ((u0) this.J).f85590c.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new c0(this, sb3));
        }
        Y3(sb3);
    }

    private void x3() {
        if (this.Q.k().getNrarfcnRange() != null) {
            this.Y = getString(R.string.cell_lock_range_hint, new Object[]{this.Q.k().getNrarfcnRange().get(0), this.Q.k().getNrarfcnRange().get(1)});
            this.Z = getString(R.string.cell_lock_range_invalid, new Object[]{this.Q.k().getNrarfcnRange().get(0), this.Q.k().getNrarfcnRange().get(1)});
        } else {
            k4();
        }
        EditText editText = ((u0) this.J).f85599l.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new r(this));
        }
        ((u0) this.J).f85599l.addTextChangedListener(new d());
    }

    private void y3() {
        String string = getString(R.string.cell_lock_range_hint);
        String string2 = getString(R.string.cell_lock_range_invalid);
        if (this.Q.j().getPciRange() != null && this.Q.j().getPciRange().size() >= 2) {
            string = getString(R.string.cell_lock_range_hint, new Object[]{this.Q.j().getPciRange().get(0), this.Q.j().getPciRange().get(1)});
            string2 = getString(R.string.cell_lock_range_invalid, new Object[]{this.Q.j().getPciRange().get(0), this.Q.j().getPciRange().get(1)});
        }
        EditText editText = ((u0) this.J).f85600m.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new v(this, string));
        }
        ((u0) this.J).f85600m.addTextChangedListener(new a(string2));
    }

    private void z3() {
        EditText editText = ((u0) this.J).f85601n.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new y(this));
        }
        ((u0) this.J).f85601n.addTextChangedListener(new c());
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        MenuItem menuItem = this.S;
        if (menuItem == null) {
            return false;
        }
        return menuItem.isEnabled();
    }

    /* access modifiers changed from: protected */
    public void Z1() {
        boolean z10 = true;
        boolean z11 = this.Q.j() != null && ((u0) this.J).f85592e.I() && !this.Q.j().isCellLockLteEnable();
        if (this.Q.k() == null || !((u0) this.J).f85596i.I() || this.Q.k().isCellLockNrEnable()) {
            z10 = false;
        }
        if (z11 || z10) {
            int i10 = z11 ? R.string.cell_lock_wont_turn_tip_lte : R.string.cell_lock_wont_turn_tip_nr;
            if (z11 && z10) {
                i10 = R.string.cell_lock_wont_turn_tip;
            }
            c4(i10);
            return;
        }
        super.Z1();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.Q = (r) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(r3());
        A3();
        d4();
        this.Q.m();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: j3 */
    public u0 t1(@Nullable Bundle bundle) {
        return u0.c(getLayoutInflater());
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        this.S = menu.findItem(R.id.common_save);
        g4();
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            nk.b.y(this, getCurrentFocus());
            if (this.Q.v()) {
                onPageReadOnly(((u0) this.J).getRoot());
            } else if (G3()) {
                X3();
            } else {
                q3(false);
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public Class<? extends r> r3() {
        return r.class;
    }

    /* access modifiers changed from: protected */
    public CellLockContainerFragment s3() {
        return new CellLockContainerFragment();
    }
}
