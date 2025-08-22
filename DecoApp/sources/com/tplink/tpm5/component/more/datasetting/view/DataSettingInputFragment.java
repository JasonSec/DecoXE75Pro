package com.tplink.tpm5.component.more.datasetting.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.Cdo;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import tg.d;

public class DataSettingInputFragment extends BaseMvvmModalSheet<Cdo> {
    private static final String O2 = "title";
    private static final String V2 = "flow";

    /* renamed from: y2  reason: collision with root package name */
    private static final String f62344y2 = "from_adjust";
    private boolean V1;

    /* renamed from: b2  reason: collision with root package name */
    private String f62345b2;

    /* renamed from: i2  reason: collision with root package name */
    private double f62346i2;

    /* renamed from: v2  reason: collision with root package name */
    private String f62347v2;

    /* renamed from: w2  reason: collision with root package name */
    private d f62348w2;

    /* renamed from: x2  reason: collision with root package name */
    private b f62349x2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            DataSettingInputFragment.this.L3(editable.toString());
            DataSettingInputFragment.this.z3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public interface b {
        void a(double d10);
    }

    private void A3() {
        if (getArguments() != null) {
            this.V1 = getArguments().getBoolean(f62344y2);
            this.f62345b2 = getArguments().getString("title");
            this.f62346i2 = getArguments().getDouble(V2);
        }
    }

    private double B3(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1.0d;
        }
        try {
            if (str.length() <= 12) {
                return Double.parseDouble(str);
            }
            return -1.0d;
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
            return -1.0d;
        }
    }

    private void D3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("KB");
        arrayList.add("MB");
        arrayList.add("GB");
        arrayList.add("TB");
        d dVar = new d(getContext(), arrayList);
        this.f62348w2 = dVar;
        dVar.setHasStableIds(true);
        ((Cdo) this.Y).f81393d.setAdapter(this.f62348w2);
        ((Cdo) this.Y).f81393d.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.f62348w2.k(new v(this));
    }

    private void E3() {
        ((Cdo) this.Y).f81392c.clearFocus();
        String b10 = FlowUnitUtils.b(this.f62346i2);
        this.f62347v2 = b10;
        if ("PB".equals(b10) || "EB".equals(this.f62347v2)) {
            this.f62347v2 = "TB";
        }
        DecimalFormat decimalFormat = new DecimalFormat("0.#", new DecimalFormatSymbols(Locale.US));
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        String format = decimalFormat.format(C3(this.f62346i2, this.f62347v2, true));
        if (this.f62346i2 <= 0.0d) {
            ((Cdo) this.Y).f81392c.setText("");
            EditText editText = ((Cdo) this.Y).f81392c.getEditText();
            Objects.requireNonNull(editText);
            editText.setHint("0");
        } else {
            ((Cdo) this.Y).f81392c.setText(format);
        }
        EditText editText2 = ((Cdo) this.Y).f81392c.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setSelection(((Cdo) this.Y).f81392c.getText().length());
        z3();
        D3();
        this.f62348w2.j(this.f62347v2);
        ((Cdo) this.Y).f81392c.addTextChangedListener(new a());
        ((Cdo) this.Y).f81392c.getEditText().setImeOptions(6);
        ((Cdo) this.Y).f81392c.getEditText().setImeActionLabel(getString(this.V1 ? R.string.common_done : R.string.common_save), 6);
        ((Cdo) this.Y).f81392c.getEditText().setOnEditorActionListener(new y(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(TPModalBottomSheet tPModalBottomSheet) {
        ((Cdo) this.Y).f81392c.clearFocus();
        EditText editText = ((Cdo) this.Y).f81392c.getEditText();
        Objects.requireNonNull(editText);
        ExtensionsKt.z(this, editText);
        if (this.f62349x2 != null) {
            double C3 = C3(B3(((Cdo) this.Y).f81392c.getText().trim()), this.f62347v2, false);
            this.f62346i2 = C3;
            this.f62349x2.a(C3);
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        this.f62347v2 = (String) view.getTag();
        z3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean H3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        ((Cdo) this.Y).f81392c.clearFocus();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean I3(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        dismiss();
        return true;
    }

    public static DataSettingInputFragment J3(boolean z10, String str, double d10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f62344y2, z10);
        bundle.putString("title", str);
        bundle.putDouble(V2, d10);
        DataSettingInputFragment dataSettingInputFragment = new DataSettingInputFragment();
        dataSettingInputFragment.setArguments(bundle);
        return dataSettingInputFragment;
    }

    /* access modifiers changed from: private */
    public void L3(String str) {
        if (str != null && str.length() != 0) {
            if (str.contains(com.alibaba.android.arouter.utils.b.f17338h) && str.length() - str.indexOf(46) > 2) {
                str = (String) str.subSequence(0, str.indexOf(46) + 2);
                ((Cdo) this.Y).f81392c.setText(str);
                EditText editText = ((Cdo) this.Y).f81392c.getEditText();
                Objects.requireNonNull(editText);
                editText.setSelection(str.length());
            }
            if (com.alibaba.android.arouter.utils.b.f17338h.equals(str.trim())) {
                str = "0" + str;
                ((Cdo) this.Y).f81392c.setText(str);
                EditText editText2 = ((Cdo) this.Y).f81392c.getEditText();
                Objects.requireNonNull(editText2);
                editText2.setSelection(2);
            }
            if (str.startsWith("0") && str.trim().length() > 1 && str.charAt(1) != '.') {
                ((Cdo) this.Y).f81392c.setText((String) str.subSequence(0, 1));
                EditText editText3 = ((Cdo) this.Y).f81392c.getEditText();
                Objects.requireNonNull(editText3);
                editText3.setSelection(1);
            }
        }
    }

    /* access modifiers changed from: private */
    public void z3() {
        boolean z10 = false;
        if (!(Math.floor(C3(B3(((Cdo) this.Y).f81392c.getText().trim()), this.f62347v2, false)) == this.f62346i2 || B3(((Cdo) this.Y).f81392c.getText().trim()) == -1.0d)) {
            z10 = true;
        }
        h2(Boolean.valueOf(z10));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0045, code lost:
        r5 = r5 * 1024.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        return r5 * 1024.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        return r5 / r7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public double C3(double r5, java.lang.String r7, boolean r8) {
        /*
            r4 = this;
            r7.hashCode()
            int r0 = r7.hashCode()
            r1 = -1
            switch(r0) {
                case 2267: goto L_0x0022;
                case 2453: goto L_0x0017;
                case 2670: goto L_0x000c;
                default: goto L_0x000b;
            }
        L_0x000b:
            goto L_0x002c
        L_0x000c:
            java.lang.String r0 = "TB"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x0015
            goto L_0x002c
        L_0x0015:
            r1 = 2
            goto L_0x002c
        L_0x0017:
            java.lang.String r0 = "MB"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x0020
            goto L_0x002c
        L_0x0020:
            r1 = 1
            goto L_0x002c
        L_0x0022:
            java.lang.String r0 = "GB"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x002b
            goto L_0x002c
        L_0x002b:
            r1 = 0
        L_0x002c:
            r2 = 4652218415073722368(0x4090000000000000, double:1024.0)
            switch(r1) {
                case 0: goto L_0x003f;
                case 1: goto L_0x0039;
                case 2: goto L_0x0032;
                default: goto L_0x0031;
            }
        L_0x0031:
            goto L_0x0047
        L_0x0032:
            if (r8 == 0) goto L_0x0037
            r7 = 4742290407621132288(0x41d0000000000000, double:1.073741824E9)
            goto L_0x0043
        L_0x0037:
            double r5 = r5 * r2
            goto L_0x0045
        L_0x0039:
            if (r8 == 0) goto L_0x003d
            double r5 = r5 / r2
            goto L_0x0047
        L_0x003d:
            double r5 = r5 * r2
            goto L_0x0047
        L_0x003f:
            if (r8 == 0) goto L_0x0045
            r7 = 4697254411347427328(0x4130000000000000, double:1048576.0)
        L_0x0043:
            double r5 = r5 / r7
            goto L_0x0047
        L_0x0045:
            double r5 = r5 * r2
            goto L_0x003d
        L_0x0047:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.datasetting.view.DataSettingInputFragment.C3(double, java.lang.String, boolean):double");
    }

    public void K3(b bVar) {
        this.f62349x2 = bVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        A3();
        u2(Integer.valueOf(this.V1 ? R.drawable.mp_svg_nav_cross : R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(this.V1 ? R.string.talkback_close : R.string.talkback_back));
        Y1(!this.V1 ? TPModalBottomSheet.ScreenType.NO_TITLE_FULL_SCREEN : TPModalBottomSheet.ScreenType.FULL_SCREEN);
        D2(this.f62345b2);
        U1(Boolean.valueOf(this.V1));
        o2(Integer.valueOf(this.V1 ? R.string.common_done : R.string.common_save));
        V1(new x(this));
        S1(Integer.valueOf(R.layout.sheet_data_setting_input));
    }

    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        if (this.V1) {
            return super.onCreateDialog(bundle);
        }
        com.google.android.material.bottomsheet.a aVar = new com.google.android.material.bottomsheet.a(requireContext(), getTheme());
        aVar.setOnKeyListener(new w(this));
        return aVar;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        E3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: y3 */
    public Cdo G2(@NonNull View view, @Nullable Bundle bundle) {
        return Cdo.a(view);
    }
}
