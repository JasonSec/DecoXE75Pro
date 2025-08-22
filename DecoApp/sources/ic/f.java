package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class f implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66390a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ScrollView f66391b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialToolbar f66392c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f66393d;

    private f(@NonNull ConstraintLayout constraintLayout, @NonNull ScrollView scrollView, @NonNull MaterialToolbar materialToolbar, @NonNull TextView textView) {
        this.f66390a = constraintLayout;
        this.f66391b = scrollView;
        this.f66392c = materialToolbar;
        this.f66393d = textView;
    }

    @NonNull
    public static f a(@NonNull View view) {
        int i10 = c.i.scroll_view;
        ScrollView scrollView = (ScrollView) d.a(view, i10);
        if (scrollView != null) {
            i10 = c.i.toolbar;
            MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view, i10);
            if (materialToolbar != null) {
                i10 = c.i.tv_content;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    return new f((ConstraintLayout) view, scrollView, materialToolbar, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_activity_license_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66390a;
    }
}
