package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.button.TPUnderlineButton;
import t1.c;
import t1.d;

public final class h0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47293a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f47294b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f47295c;

    private h0(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPUnderlineButton tPUnderlineButton) {
        this.f47293a = constraintLayout;
        this.f47294b = textView;
        this.f47295c = tPUnderlineButton;
    }

    @NonNull
    public static h0 a(@NonNull View view) {
        int i10 = c.d.profile_name_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.d.select_tv;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
            if (tPUnderlineButton != null) {
                return new h0((ConstraintLayout) view, textView, tPUnderlineButton);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.item_parent_control_family_title, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47293a;
    }
}
