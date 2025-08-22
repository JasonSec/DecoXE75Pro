package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class u0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f66834a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialButton f66835b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f66836c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f66837d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f66838e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f66839f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f66840g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f66841h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f66842i;

    private u0(@NonNull CoordinatorLayout coordinatorLayout, @NonNull MaterialButton materialButton, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull RecyclerView recyclerView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5) {
        this.f66834a = coordinatorLayout;
        this.f66835b = materialButton;
        this.f66836c = textView;
        this.f66837d = imageView;
        this.f66838e = recyclerView;
        this.f66839f = textView2;
        this.f66840g = textView3;
        this.f66841h = textView4;
        this.f66842i = textView5;
    }

    @NonNull
    public static u0 a(@NonNull View view) {
        int i10 = c.i.btn_agree;
        MaterialButton materialButton = (MaterialButton) d.a(view, i10);
        if (materialButton != null) {
            i10 = c.i.btn_review_policy;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.i.iv_app_icon;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.i.recyclerView;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                    if (recyclerView != null) {
                        i10 = c.i.tv_app_name;
                        TextView textView2 = (TextView) d.a(view, i10);
                        if (textView2 != null) {
                            i10 = c.i.tv_content;
                            TextView textView3 = (TextView) d.a(view, i10);
                            if (textView3 != null) {
                                i10 = c.i.tv_tips;
                                TextView textView4 = (TextView) d.a(view, i10);
                                if (textView4 != null) {
                                    i10 = c.i.tv_title;
                                    TextView textView5 = (TextView) d.a(view, i10);
                                    if (textView5 != null) {
                                        return new u0((CoordinatorLayout) view, materialButton, textView, imageView, recyclerView, textView2, textView3, textView4, textView5);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static u0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_guide_privacy, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f66834a;
    }
}
