package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.text.TPTextViewDrawable;
import t1.c;
import t1.d;

public final class m0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47413a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f47414b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f47415c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPBlankView f47416d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f47417e;

    private m0(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCardView materialCardView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPBlankView tPBlankView, @NonNull Button button) {
        this.f47413a = constraintLayout;
        this.f47414b = materialCardView;
        this.f47415c = tPTextViewDrawable;
        this.f47416d = tPBlankView;
        this.f47417e = button;
    }

    @NonNull
    public static m0 a(@NonNull View view) {
        int i10 = c.d.beta_limit_cv;
        MaterialCardView materialCardView = (MaterialCardView) d.a(view, i10);
        if (materialCardView != null) {
            i10 = c.d.beta_limit_tv;
            TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, i10);
            if (tPTextViewDrawable != null) {
                i10 = c.d.blank_view;
                TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
                if (tPBlankView != null) {
                    i10 = c.d.start_btn;
                    Button button = (Button) d.a(view, i10);
                    if (button != null) {
                        return new m0((ConstraintLayout) view, materialCardView, tPTextViewDrawable, tPBlankView, button);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static m0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.item_parental_control_avira_empty, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47413a;
    }
}
