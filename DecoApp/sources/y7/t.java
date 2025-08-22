package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.nat.c;
import t1.c;
import t1.d;

public final class t implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35464a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f35465b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f35466c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f35467d;

    private t(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2) {
        this.f35464a = constraintLayout;
        this.f35465b = textView;
        this.f35466c = imageView;
        this.f35467d = constraintLayout2;
    }

    @NonNull
    public static t a(@NonNull View view) {
        int i10 = c.b.ip_mac_binding_sub_title_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.b.list_collapse_iv;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                return new t(constraintLayout, textView, imageView, constraintLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static t c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_item_ip_mac_binding_sub_title, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35464a;
    }
}
