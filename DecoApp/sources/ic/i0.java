package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class i0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66459a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f66460b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialToolbar f66461c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f66462d;

    private i0(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull MaterialToolbar materialToolbar, @NonNull TextView textView) {
        this.f66459a = constraintLayout;
        this.f66460b = recyclerView;
        this.f66461c = materialToolbar;
        this.f66462d = textView;
    }

    @NonNull
    public static i0 a(@NonNull View view) {
        int i10 = c.i.recyclerView;
        RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
        if (recyclerView != null) {
            i10 = c.i.toolbar;
            MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view, i10);
            if (materialToolbar != null) {
                i10 = c.i.tv_title;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    return new i0((ConstraintLayout) view, recyclerView, materialToolbar, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static i0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_fragment_monitor_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66459a;
    }
}
