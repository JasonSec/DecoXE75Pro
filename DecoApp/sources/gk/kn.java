package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.picker.TPWheelView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class kn implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83260a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f83261b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final EditText f83262c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialDivider f83263d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83264e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f83265f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f83266g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPWheelView f83267h;

    private kn(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull EditText editText, @NonNull MaterialDivider materialDivider, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPWheelView tPWheelView) {
        this.f83260a = constraintLayout;
        this.f83261b = tPConstraintCardView;
        this.f83262c = editText;
        this.f83263d = materialDivider;
        this.f83264e = textView;
        this.f83265f = textView2;
        this.f83266g = textView3;
        this.f83267h = tPWheelView;
    }

    @NonNull
    public static kn a(@NonNull View view) {
        int i10 = R.id.custom_speed_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.custom_speed_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.custom_speed_limit;
            EditText editText = (EditText) d.a(view, R.id.custom_speed_limit);
            if (editText != null) {
                i10 = R.id.divider;
                MaterialDivider materialDivider = (MaterialDivider) d.a(view, R.id.divider);
                if (materialDivider != null) {
                    i10 = R.id.speed_limit_error;
                    TextView textView = (TextView) d.a(view, R.id.speed_limit_error);
                    if (textView != null) {
                        i10 = R.id.speed_limit_title;
                        TextView textView2 = (TextView) d.a(view, R.id.speed_limit_title);
                        if (textView2 != null) {
                            i10 = R.id.speed_suffix_text;
                            TextView textView3 = (TextView) d.a(view, R.id.speed_suffix_text);
                            if (textView3 != null) {
                                i10 = R.id.unit_picker;
                                TPWheelView tPWheelView = (TPWheelView) d.a(view, R.id.unit_picker);
                                if (tPWheelView != null) {
                                    return new kn((ConstraintLayout) view, tPConstraintCardView, editText, materialDivider, textView, textView2, textView3, tPWheelView);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static kn c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static kn d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_client_speed_limit_custom, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83260a;
    }
}
