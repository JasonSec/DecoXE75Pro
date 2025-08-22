package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.layout.TPContrastLayout;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class c1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPContrastLayout f47188a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextView f47189b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f47190c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPContrastLayout f47191d;

    private c1(@NonNull TPContrastLayout tPContrastLayout, @NonNull TPTextView tPTextView, @NonNull TPTextView tPTextView2, @NonNull TPContrastLayout tPContrastLayout2) {
        this.f47188a = tPContrastLayout;
        this.f47189b = tPTextView;
        this.f47190c = tPTextView2;
        this.f47191d = tPContrastLayout2;
    }

    @NonNull
    public static c1 a(@NonNull View view) {
        int i10 = c.d.date_tv;
        TPTextView tPTextView = (TPTextView) d.a(view, i10);
        if (tPTextView != null) {
            i10 = c.d.detail_tv;
            TPTextView tPTextView2 = (TPTextView) d.a(view, i10);
            if (tPTextView2 != null) {
                TPContrastLayout tPContrastLayout = (TPContrastLayout) view;
                return new c1(tPContrastLayout, tPTextView, tPTextView2, tPContrastLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.layout_parent_control_mark_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPContrastLayout getRoot() {
        return this.f47188a;
    }
}
