package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class a implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66222a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f66223b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f66224c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialToolbar f66225d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f66226e;

    private a(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull RecyclerView recyclerView, @NonNull MaterialToolbar materialToolbar, @NonNull TextView textView) {
        this.f66222a = constraintLayout;
        this.f66223b = imageView;
        this.f66224c = recyclerView;
        this.f66225d = materialToolbar;
        this.f66226e = textView;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i10 = c.i.iv_icon;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.i.recyclerView;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                i10 = c.i.toolbar;
                MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view, i10);
                if (materialToolbar != null) {
                    i10 = c.i.tv_version;
                    TextView textView = (TextView) d.a(view, i10);
                    if (textView != null) {
                        return new a((ConstraintLayout) view, imageView, recyclerView, materialToolbar, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_activity_about, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66222a;
    }
}
