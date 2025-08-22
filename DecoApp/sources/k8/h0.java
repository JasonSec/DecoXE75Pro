package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.layout.TPContrastLayout;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class h0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPContrastLayout f48455a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f48456b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f48457c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f48458d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f48459e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f48460f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f48461g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f48462h;

    private h0(@NonNull TPContrastLayout tPContrastLayout, @NonNull RecyclerView recyclerView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull TPTextView tPTextView, @NonNull ImageView imageView3, @NonNull TextView textView2) {
        this.f48455a = tPContrastLayout;
        this.f48456b = recyclerView;
        this.f48457c = imageView;
        this.f48458d = textView;
        this.f48459e = imageView2;
        this.f48460f = tPTextView;
        this.f48461g = imageView3;
        this.f48462h = textView2;
    }

    @NonNull
    public static h0 a(@NonNull View view) {
        int i10 = c.C0337c.app_icon_rv_horizontal;
        RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
        if (recyclerView != null) {
            i10 = c.C0337c.arrow_iv;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.C0337c.omit_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.C0337c.rocket_iv;
                    ImageView imageView2 = (ImageView) d.a(view, i10);
                    if (imageView2 != null) {
                        i10 = c.C0337c.scene_app_count_tv;
                        TPTextView tPTextView = (TPTextView) d.a(view, i10);
                        if (tPTextView != null) {
                            i10 = c.C0337c.scene_icon_iv;
                            ImageView imageView3 = (ImageView) d.a(view, i10);
                            if (imageView3 != null) {
                                i10 = c.C0337c.scene_name_tv;
                                TextView textView2 = (TextView) d.a(view, i10);
                                if (textView2 != null) {
                                    return new h0((TPContrastLayout) view, recyclerView, imageView, textView, imageView2, tPTextView, imageView3, textView2);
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
    public static h0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.item_scene_acceleration, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPContrastLayout getRoot() {
        return this.f48455a;
    }
}
