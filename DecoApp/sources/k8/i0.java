package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.qos.dpi.c;
import t1.c;
import t1.d;

public final class i0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48475a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f48476b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f48477c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f48478d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f48479e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f48480f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f48481g;

    private i0(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull TextView textView4) {
        this.f48475a = constraintLayout;
        this.f48476b = recyclerView;
        this.f48477c = textView;
        this.f48478d = textView2;
        this.f48479e = textView3;
        this.f48480f = imageView;
        this.f48481g = textView4;
    }

    @NonNull
    public static i0 a(@NonNull View view) {
        int i10 = c.C0337c.app_icon_rv_horizontal;
        RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
        if (recyclerView != null) {
            i10 = c.C0337c.content_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0337c.omit_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.C0337c.scene_app_count_tv;
                    TextView textView3 = (TextView) d.a(view, i10);
                    if (textView3 != null) {
                        i10 = c.C0337c.scene_icon;
                        ImageView imageView = (ImageView) d.a(view, i10);
                        if (imageView != null) {
                            i10 = c.C0337c.scene_name_tv;
                            TextView textView4 = (TextView) d.a(view, i10);
                            if (textView4 != null) {
                                return new i0((ConstraintLayout) view, recyclerView, textView, textView2, textView3, imageView, textView4);
                            }
                        }
                    }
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
        View inflate = layoutInflater.inflate(c.d.item_scene_custom, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48475a;
    }
}
