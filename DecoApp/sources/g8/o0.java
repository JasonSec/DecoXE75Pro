package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class o0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47468a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f47469b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f47470c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f47471d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ShapeableImageView f47472e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f47473f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPIndeterminateProgressButton f47474g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ConstraintLayout f47475h;

    private o0(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull ConstraintLayout constraintLayout3, @NonNull ShapeableImageView shapeableImageView, @NonNull TextView textView, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull ConstraintLayout constraintLayout4) {
        this.f47468a = constraintLayout;
        this.f47469b = constraintLayout2;
        this.f47470c = tPTwoLineItemView;
        this.f47471d = constraintLayout3;
        this.f47472e = shapeableImageView;
        this.f47473f = textView;
        this.f47474g = tPIndeterminateProgressButton;
        this.f47475h = constraintLayout4;
    }

    @NonNull
    public static o0 a(@NonNull View view) {
        int i10 = c.d.profile_cl;
        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, i10);
        if (constraintLayout != null) {
            i10 = c.d.profile_client;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
            if (tPTwoLineItemView != null) {
                i10 = c.d.profile_client_cl;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view, i10);
                if (constraintLayout2 != null) {
                    i10 = c.d.profile_iv;
                    ShapeableImageView shapeableImageView = (ShapeableImageView) d.a(view, i10);
                    if (shapeableImageView != null) {
                        i10 = c.d.profile_tv;
                        TextView textView = (TextView) d.a(view, i10);
                        if (textView != null) {
                            i10 = c.d.profile_update_btn;
                            TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, i10);
                            if (tPIndeterminateProgressButton != null) {
                                i10 = c.d.profile_update_cl;
                                ConstraintLayout constraintLayout3 = (ConstraintLayout) d.a(view, i10);
                                if (constraintLayout3 != null) {
                                    return new o0((ConstraintLayout) view, constraintLayout, tPTwoLineItemView, constraintLayout2, shapeableImageView, textView, tPIndeterminateProgressButton, constraintLayout3);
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
    public static o0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.item_profile_update, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47468a;
    }
}
