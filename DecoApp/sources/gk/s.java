package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class s implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f85147a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f85148b;

    private s(@NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView) {
        this.f85147a = linearLayout;
        this.f85148b = recyclerView;
    }

    @NonNull
    public static s a(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.advanced_feature_list);
        if (recyclerView != null) {
            return new s((LinearLayout) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.advanced_feature_list)));
    }

    @NonNull
    public static s c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_advanced_setting_v2, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f85147a;
    }
}
