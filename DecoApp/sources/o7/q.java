package o7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.internet.c;
import t1.c;
import t1.d;

public final class q implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33977a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f33978b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f33979c;

    private q(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f33977a = constraintLayout;
        this.f33978b = textView;
        this.f33979c = textView2;
    }

    @NonNull
    public static q a(@NonNull View view) {
        int i10 = c.b.mp_wl_add_profile_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.b.mp_wl_profile_title_tv;
            TextView textView2 = (TextView) d.a(view, i10);
            if (textView2 != null) {
                return new q((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0296c.mp_wl_item_internet_profile_title, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33977a;
    }
}
