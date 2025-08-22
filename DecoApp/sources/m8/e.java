package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.report.c;
import t1.c;
import t1.d;

public final class e implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f48695a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final s f48696b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final t f48697c;

    private e(@NonNull NestedScrollView nestedScrollView, @NonNull s sVar, @NonNull t tVar) {
        this.f48695a = nestedScrollView;
        this.f48696b = sVar;
        this.f48697c = tVar;
    }

    @NonNull
    public static e a(@NonNull View view) {
        int i10 = c.e.layout_owner;
        View a10 = d.a(view, i10);
        if (a10 != null) {
            s a11 = s.a(a10);
            int i11 = c.e.layout_rank;
            View a12 = d.a(view, i11);
            if (a12 != null) {
                return new e((NestedScrollView) view, a11, t.a(a12));
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.fragment_home_care_report_parent_controls, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f48695a;
    }
}
