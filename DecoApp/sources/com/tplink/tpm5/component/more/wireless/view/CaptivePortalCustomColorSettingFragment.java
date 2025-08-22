package com.tplink.tpm5.component.more.wireless.view;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.google.android.material.textfield.TextInputEditText;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import com.tplink.tpm5.widget.GradientColorPickerView;
import gk.um;
import java.util.Locale;

public class CaptivePortalCustomColorSettingFragment extends TPModalBottomSheet {
    /* access modifiers changed from: private */
    public um X = null;
    private a0 Y;
    private b Z = null;

    /* renamed from: b1  reason: collision with root package name */
    private String f71077b1;

    /* renamed from: i1  reason: collision with root package name */
    private TextWatcher f71078i1 = null;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            String obj = editable.toString();
            if (obj.length() == 6) {
                CaptivePortalCustomColorSettingFragment.this.X.f85751b.setColor(Color.parseColor("#FF" + obj));
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public interface b {
        void a(String str);
    }

    private void J2() {
        b bVar = this.Z;
        if (bVar != null) {
            bVar.a(this.f71077b1);
        }
    }

    private void K2() {
        if (this.f71077b1 != null) {
            this.X.f85751b.setColor(Color.parseColor("#" + this.f71077b1));
        }
    }

    private void L2() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f71077b1 = arguments.getString("color", (String) null);
        }
        TypedValue typedValue = new TypedValue();
        requireContext().getTheme().resolveAttribute(16843499, typedValue, true);
        int complexToDimensionPixelSize = TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics());
        View inflate = View.inflate(requireContext(), R.layout.sheet_captive_portal_custom_color_setting, (ViewGroup) null);
        inflate.measure(0, 0);
        int measuredHeight = inflate.getMeasuredHeight() + complexToDimensionPixelSize;
        C2(Integer.valueOf(R.string.captive_portal_color_custom));
        W1(Integer.valueOf(measuredHeight));
        U1(Boolean.FALSE);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        Z1(2132017976);
        g2(Integer.valueOf(R.string.common_close));
        V1(new m0(this));
        S1(Integer.valueOf(R.layout.sheet_captive_portal_custom_color_setting));
    }

    private void M2() {
        if (W0() != null) {
            W0().getTitleView().setClickable(false);
        }
        this.f71078i1 = new a();
        Q2();
        this.X.f85751b.setOnColorChangedListener(new l0(this));
        K2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(TPModalBottomSheet tPModalBottomSheet) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(GradientColorPickerView gradientColorPickerView, int i10) {
        this.f71077b1 = this.Y.p(Integer.valueOf(i10));
        Q2();
        J2();
    }

    private void Q2() {
        int i10;
        this.X.f85754e.removeTextChangedListener(this.f71078i1);
        if (this.f71077b1 != null) {
            i10 = Color.parseColor("#" + this.f71077b1);
        } else {
            i10 = ContextCompat.getColor(requireContext(), R.color.tpds_white);
        }
        this.X.f85752c.setColor(i10);
        this.X.f85752c.postInvalidate();
        this.X.f85754e.setText(Integer.toHexString(i10).substring(2).toUpperCase(Locale.ROOT));
        TextInputEditText textInputEditText = this.X.f85754e;
        textInputEditText.setSelection(textInputEditText.getText().toString().length());
        this.X.f85754e.addTextChangedListener(this.f71078i1);
    }

    public void L1(@NonNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.X = um.a(view);
        this.Y = (a0) new w0((a1) this, (w0.b) new i((Fragment) this)).a(a0.class);
        M2();
    }

    public void P2(b bVar) {
        this.Z = bVar;
    }

    public void onCreate(@Nullable Bundle bundle) {
        L2();
        super.onCreate(bundle);
    }
}
