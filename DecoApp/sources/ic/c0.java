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

public final class c0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66306a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f66307b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialToolbar f66308c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f66309d;

    private c0(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull MaterialToolbar materialToolbar, @NonNull TextView textView) {
        this.f66306a = constraintLayout;
        this.f66307b = recyclerView;
        this.f66308c = materialToolbar;
        this.f66309d = textView;
    }

    @NonNull
    public static c0 a(@NonNull View view) {
        int i10 = c.i.recyclerView;
        RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
        if (recyclerView != null) {
            i10 = c.i.toolbar;
            MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view, i10);
            if (materialToolbar != null) {
                i10 = c.i.tv_title;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    return new c0((ConstraintLayout) view, recyclerView, materialToolbar, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_fragment_discover, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66306a;
    }
}
