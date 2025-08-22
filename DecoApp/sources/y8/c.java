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
import t1.d;

public final class c implements t1.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f52758a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f52759b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f52760c;

    private c(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull RecyclerView recyclerView) {
        this.f52758a = linearLayout;
        this.f52759b = textView;
        this.f52760c = recyclerView;
    }

    @NonNull
    public static c a(@NonNull View view) {
        int i10 = c.d.device_type_title;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.d.iot_device_type_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                return new c((LinearLayout) view, textView, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_iot_device_type_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f52758a;
    }
}
