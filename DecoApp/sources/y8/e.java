package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.onboarding.c;
import t1.c;
import t1.d;

public final class e implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f52831a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f52832b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52833c;

    private e(@NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView, @NonNull TextView textView) {
        this.f52831a = linearLayout;
        this.f52832b = recyclerView;
        this.f52833c = textView;
    }

    @NonNull
    public static e a(@NonNull View view) {
        int i10 = c.d.iot_profile_product_list;
        RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
        if (recyclerView != null) {
            i10 = c.d.iot_profile_product_title;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                return new e((LinearLayout) view, recyclerView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_iot_product_brand_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f52831a;
    }
}
