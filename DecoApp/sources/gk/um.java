package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.textfield.TextInputEditText;
import com.tplink.design.text.TPTextInputLayout;
import com.tplink.tpm5.R;
import com.tplink.tpm5.widget.ColorPresetView;
import com.tplink.tpm5.widget.GradientColorPickerView;
import t1.c;
import t1.d;

public final class um implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f85750a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final GradientColorPickerView f85751b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ColorPresetView f85752c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextInputLayout f85753d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextInputEditText f85754e;

    private um(@NonNull NestedScrollView nestedScrollView, @NonNull GradientColorPickerView gradientColorPickerView, @NonNull ColorPresetView colorPresetView, @NonNull TPTextInputLayout tPTextInputLayout, @NonNull TextInputEditText textInputEditText) {
        this.f85750a = nestedScrollView;
        this.f85751b = gradientColorPickerView;
        this.f85752c = colorPresetView;
        this.f85753d = tPTextInputLayout;
        this.f85754e = textInputEditText;
    }

    @NonNull
    public static um a(@NonNull View view) {
        int i10 = R.id.custom_color_picker;
        GradientColorPickerView gradientColorPickerView = (GradientColorPickerView) d.a(view, R.id.custom_color_picker);
        if (gradientColorPickerView != null) {
            i10 = R.id.custom_color_value_preview;
            ColorPresetView colorPresetView = (ColorPresetView) d.a(view, R.id.custom_color_value_preview);
            if (colorPresetView != null) {
                i10 = R.id.custom_color_value_tl;
                TPTextInputLayout tPTextInputLayout = (TPTextInputLayout) d.a(view, R.id.custom_color_value_tl);
                if (tPTextInputLayout != null) {
                    i10 = R.id.custom_color_value_tv;
                    TextInputEditText textInputEditText = (TextInputEditText) d.a(view, R.id.custom_color_value_tv);
                    if (textInputEditText != null) {
                        return new um((NestedScrollView) view, gradientColorPickerView, colorPresetView, tPTextInputLayout, textInputEditText);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static um c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static um d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_captive_portal_custom_color_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f85750a;
    }
}
