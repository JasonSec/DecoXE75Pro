package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ep implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81702a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f81703b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f81704c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f81705d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f81706e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f81707f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f81708g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f81709h;

    private ep(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTextField tPTextField2, @NonNull TPConstraintCardView tPConstraintCardView3) {
        this.f81702a = constraintLayout;
        this.f81703b = textView;
        this.f81704c = tPConstraintCardView;
        this.f81705d = tPTextField;
        this.f81706e = tPConstraintCardView2;
        this.f81707f = tPTwoLineItemView;
        this.f81708g = tPTextField2;
        this.f81709h = tPConstraintCardView3;
    }

    @NonNull
    public static ep a(@NonNull View view) {
        int i10 = R.id.non_encrypted_tip;
        TextView textView = (TextView) d.a(view, R.id.non_encrypted_tip);
        if (textView != null) {
            i10 = R.id.password_cv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.password_cv);
            if (tPConstraintCardView != null) {
                i10 = R.id.password_tf;
                TPTextField tPTextField = (TPTextField) d.a(view, R.id.password_tf);
                if (tPTextField != null) {
                    i10 = R.id.ssid_cv;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.ssid_cv);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.ssid_item;
                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.ssid_item);
                        if (tPTwoLineItemView != null) {
                            i10 = R.id.ssid_tf;
                            TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.ssid_tf);
                            if (tPTextField2 != null) {
                                i10 = R.id.ssid_tf_cv;
                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view, R.id.ssid_tf_cv);
                                if (tPConstraintCardView3 != null) {
                                    return new ep((ConstraintLayout) view, textView, tPConstraintCardView, tPTextField, tPConstraintCardView2, tPTwoLineItemView, tPTextField2, tPConstraintCardView3);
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
    public static ep c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ep d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_hotspot_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81702a;
    }
}
