package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class l4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f83392a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f83393b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f83394c;

    private l4(@NonNull NestedScrollView nestedScrollView, @NonNull RecyclerView recyclerView, @NonNull TPTextView tPTextView) {
        this.f83392a = nestedScrollView;
        this.f83393b = recyclerView;
        this.f83394c = tPTextView;
    }

    @NonNull
    public static l4 a(@NonNull View view) {
        int i10 = R.id.mounting_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.mounting_rv);
        if (recyclerView != null) {
            i10 = R.id.title_tv;
            TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
            if (tPTextView != null) {
                return new l4((NestedScrollView) view, recyclerView, tPTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_multii_mount_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f83392a;
    }
}
