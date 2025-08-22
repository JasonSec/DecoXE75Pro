package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPIndicatorInnerErrorTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class cp implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81109a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f81110b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81111c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPIndicatorInnerErrorTextField f81112d;

    private cp(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField) {
        this.f81109a = constraintLayout;
        this.f81110b = tPConstraintCardView;
        this.f81111c = textView;
        this.f81112d = tPIndicatorInnerErrorTextField;
    }

    @NonNull
    public static cp a(@NonNull View view) {
        int i10 = R.id.guest_password_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.guest_password_cv);
        if (tPConstraintCardView != null) {
            i10 = R.id.guest_password_first_set_help;
            TextView textView = (TextView) d.a(view, R.id.guest_password_first_set_help);
            if (textView != null) {
                i10 = R.id.wireless_guest_password_first_set_et;
                TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField = (TPIndicatorInnerErrorTextField) d.a(view, R.id.wireless_guest_password_first_set_et);
                if (tPIndicatorInnerErrorTextField != null) {
                    return new cp((ConstraintLayout) view, tPConstraintCardView, textView, tPIndicatorInnerErrorTextField);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static cp c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static cp d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_guest_network_turn_on, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81109a;
    }
}
