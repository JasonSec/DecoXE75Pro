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
import com.tplink.design.text.TPTextView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class am implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80561a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextView f80562b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f80563c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f80564d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f80565e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f80566f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextViewDrawable f80567g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextViewDrawable f80568h;

    private am(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextView tPTextView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3) {
        this.f80561a = constraintLayout;
        this.f80562b = tPTextView;
        this.f80563c = tPTwoLineItemView;
        this.f80564d = tPConstraintCardView;
        this.f80565e = textView;
        this.f80566f = tPTextViewDrawable;
        this.f80567g = tPTextViewDrawable2;
        this.f80568h = tPTextViewDrawable3;
    }

    @NonNull
    public static am a(@NonNull View view) {
        int i10 = R.id.add_dect_title;
        TPTextView tPTextView = (TPTextView) d.a(view, R.id.add_dect_title);
        if (tPTextView != null) {
            i10 = R.id.pin;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.pin);
            if (tPTwoLineItemView != null) {
                i10 = R.id.pin_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.pin_card);
                if (tPConstraintCardView != null) {
                    i10 = R.id.register_1_tv;
                    TextView textView = (TextView) d.a(view, R.id.register_1_tv);
                    if (textView != null) {
                        i10 = R.id.register_2_tv;
                        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.register_2_tv);
                        if (tPTextViewDrawable != null) {
                            i10 = R.id.register_3_tv;
                            TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.register_3_tv);
                            if (tPTextViewDrawable2 != null) {
                                i10 = R.id.register_4_tv;
                                TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, R.id.register_4_tv);
                                if (tPTextViewDrawable3 != null) {
                                    return new am((ConstraintLayout) view, tPTextView, tPTwoLineItemView, tPConstraintCardView, textView, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3);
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
    public static am c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static am d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_add_dect, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80561a;
    }
}
