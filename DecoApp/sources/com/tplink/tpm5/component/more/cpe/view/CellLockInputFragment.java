package com.tplink.tpm5.component.more.cpe.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.repository.bo.CellLockNrBean;
import com.tplink.tpm5.component.more.cpe.viewmodel.r;
import gk.q8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CellLockInputFragment extends BaseFragment<q8> {

    /* renamed from: s  reason: collision with root package name */
    private static final int f62059s = 9;

    /* renamed from: l  reason: collision with root package name */
    private List<Integer> f62060l;

    /* renamed from: m  reason: collision with root package name */
    private List<Integer> f62061m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public r f62062n;

    /* renamed from: o  reason: collision with root package name */
    private String f62063o = null;

    /* renamed from: p  reason: collision with root package name */
    private String f62064p = null;

    /* renamed from: q  reason: collision with root package name */
    private String f62065q = null;

    /* renamed from: r  reason: collision with root package name */
    private String f62066r = null;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            if (editable.toString().equals("00")) {
                editable.delete(0, 1);
            }
            if (editable.length() > 9) {
                editable.delete(9, editable.length() - 1);
            }
            String obj = editable.toString();
            if (obj.isEmpty()) {
                ((q8) CellLockInputFragment.this.f21616j).f84689d.setError((CharSequence) null);
            } else {
                CellLockInputFragment.this.H1(Integer.parseInt(obj));
            }
            CellLockInputFragment.this.f62062n.K(obj);
            CellLockInputFragment.this.w1();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements TextWatcher {
        b() {
        }

        public void afterTextChanged(Editable editable) {
            if (editable.toString().equals("00")) {
                editable.delete(0, 1);
            }
            if (editable.length() > 9) {
                editable.delete(9, editable.length() - 1);
            }
            CellLockInputFragment.this.G1(editable.toString());
            CellLockInputFragment.this.f62062n.J(editable.toString());
            CellLockInputFragment.this.w1();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void A1() {
        int i10;
        if ((getParentFragment() instanceof CellLockContainerFragment) && getParentFragment().isAdded()) {
            CellLockContainerFragment cellLockContainerFragment = (CellLockContainerFragment) getParentFragment();
            cellLockContainerFragment.J3(R.drawable.mp_svg_nav_arrow_start);
            cellLockContainerFragment.I3(R.string.talkback_back);
            cellLockContainerFragment.H3(R.string.common_save);
        }
        CellLockNrBean k10 = this.f62062n.k();
        this.f62060l = new ArrayList();
        this.f62061m = new ArrayList();
        String i11 = this.f62062n.i();
        String r10 = this.f62062n.r();
        Map map = k10.getBandCoupleInfo().get(i11);
        if (!(k10.getBandCoupleInfo() == null || i11 == null || r10 == null || map == null)) {
            try {
                i10 = Integer.parseInt(r10);
            } catch (Exception unused) {
                i10 = -1;
            }
            this.f62060l = (List) map.get(Integer.valueOf(i10));
        }
        if (k10.getPciRange() != null) {
            this.f62061m = k10.getPciRange();
        }
        y1();
        z1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(View view, boolean z10) {
        TPTextField tPTextField = ((q8) this.f21616j).f84688c;
        if (z10) {
            tPTextField.setError((CharSequence) null);
            ((q8) this.f21616j).f84688c.setHelperText(this.f62063o);
            return;
        }
        String text = tPTextField.getText();
        G1(text);
        this.f62062n.J(text);
        w1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(View view, boolean z10) {
        if (z10) {
            ((q8) this.f21616j).f84689d.setError((CharSequence) null);
            ((q8) this.f21616j).f84689d.setHelperText(this.f62065q);
            return;
        }
        String text = ((q8) this.f21616j).f84689d.getText();
        if (text.isEmpty()) {
            ((q8) this.f21616j).f84689d.setError((CharSequence) null);
        } else {
            H1(Integer.parseInt(text));
        }
        this.f62062n.K(text);
        w1();
    }

    public static CellLockInputFragment D1() {
        return new CellLockInputFragment();
    }

    private void E1() {
        EditText editText = ((q8) this.f21616j).f84688c.getEditText();
        if (editText != null) {
            editText.addTextChangedListener(new b());
        }
    }

    private void F1() {
        EditText editText = ((q8) this.f21616j).f84689d.getEditText();
        if (editText != null) {
            editText.addTextChangedListener(new a());
        }
    }

    /* access modifiers changed from: private */
    public void G1(String str) {
        TPTextField tPTextField;
        String str2 = null;
        if (str.isEmpty()) {
            tPTextField = ((q8) this.f21616j).f84688c;
        } else {
            int parseInt = Integer.parseInt(((q8) this.f21616j).f84688c.getText());
            List<Integer> list = this.f62060l;
            if (list == null || list.size() < 2 || parseInt < this.f62060l.get(0).intValue() || parseInt > this.f62060l.get(1).intValue()) {
                tPTextField = ((q8) this.f21616j).f84688c;
                str2 = this.f62064p;
            } else {
                ((q8) this.f21616j).f84688c.setError((CharSequence) null);
                ((q8) this.f21616j).f84688c.setHelperText(this.f62063o);
                return;
            }
        }
        tPTextField.setError((CharSequence) str2);
    }

    /* access modifiers changed from: private */
    public void H1(int i10) {
        List<Integer> list = this.f62061m;
        if (list == null || list.size() < 2 || i10 < this.f62061m.get(0).intValue() || i10 > this.f62061m.get(1).intValue()) {
            ((q8) this.f21616j).f84689d.setError((CharSequence) this.f62066r);
            return;
        }
        ((q8) this.f21616j).f84689d.setError((CharSequence) null);
        ((q8) this.f21616j).f84689d.setHelperText(this.f62065q);
    }

    /* access modifiers changed from: private */
    public void w1() {
        boolean z10 = !((q8) this.f21616j).f84688c.getText().isEmpty() && ((q8) this.f21616j).f84688c.getError() == null && !((q8) this.f21616j).f84689d.getText().isEmpty() && ((q8) this.f21616j).f84689d.getError() == null;
        if ((getParentFragment() instanceof CellLockContainerFragment) && getParentFragment().isAdded()) {
            ((CellLockContainerFragment) getParentFragment()).G3(z10);
        }
    }

    private void y1() {
        this.f62063o = getString(R.string.cell_lock_range_hint);
        this.f62064p = getString(R.string.cell_lock_range_invalid);
        List<Integer> list = this.f62060l;
        if (list != null && list.size() >= 2) {
            this.f62063o = getString(R.string.cell_lock_range_hint, this.f62060l.get(0), this.f62060l.get(1));
            this.f62064p = getString(R.string.cell_lock_range_invalid, this.f62060l.get(0), this.f62060l.get(1));
        }
        ((q8) this.f21616j).f84688c.setHelperText(this.f62063o);
        EditText editText = ((q8) this.f21616j).f84688c.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new j0(this));
        }
        E1();
    }

    private void z1() {
        this.f62065q = getString(R.string.cell_lock_range_hint);
        this.f62066r = getString(R.string.cell_lock_range_invalid);
        List<Integer> list = this.f62061m;
        if (list != null && list.size() >= 2) {
            this.f62065q = getString(R.string.cell_lock_range_hint, this.f62061m.get(0), this.f62061m.get(1));
            this.f62066r = getString(R.string.cell_lock_range_invalid, this.f62061m.get(0), this.f62061m.get(1));
        }
        ((q8) this.f21616j).f84689d.setHelperText(this.f62065q);
        EditText editText = ((q8) this.f21616j).f84689d.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new k0(this));
        }
        F1();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        A1();
        ((q8) this.f21616j).f84687b.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.tpds_color_bottom_sheet_card_background));
        ((q8) this.f21616j).f84689d.setText(this.f62062n.q());
        ((q8) this.f21616j).f84688c.setText(this.f62062n.p());
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f62062n = (r) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(x1());
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: v1 */
    public q8 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return q8.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<? extends r> x1() {
        return r.class;
    }
}
