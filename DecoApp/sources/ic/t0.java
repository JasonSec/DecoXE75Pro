package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class t0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f66821a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f66822b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f66823c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialToolbar f66824d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f66825e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f66826f;

    private t0(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull RecyclerView recyclerView, @NonNull MaterialToolbar materialToolbar, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f66821a = linearLayout;
        this.f66822b = imageView;
        this.f66823c = recyclerView;
        this.f66824d = materialToolbar;
        this.f66825e = textView;
        this.f66826f = textView2;
    }

    @NonNull
    public static t0 a(@NonNull View view) {
        int i10 = c.i.iv_next;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.i.recyclerView;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                i10 = c.i.toolbar;
                MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view, i10);
                if (materialToolbar != null) {
                    i10 = c.i.tv_description;
                    TextView textView = (TextView) d.a(view, i10);
                    if (textView != null) {
                        i10 = c.i.tv_title;
                        TextView textView2 = (TextView) d.a(view, i10);
                        if (textView2 != null) {
                            return new t0((LinearLayout) view, imageView, recyclerView, materialToolbar, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static t0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_guide_permission, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f66821a;
    }
}
