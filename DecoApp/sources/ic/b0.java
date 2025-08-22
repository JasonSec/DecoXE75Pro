package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.button.MaterialButton;
import com.tplink.design.text.TPTextView;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class b0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66255a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialButton f66256b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f66257c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f66258d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final NestedScrollView f66259e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f66260f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f66261g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f66262h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f66263i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextView f66264j;

    private b0(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialButton materialButton, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPTextView tPTextView) {
        this.f66255a = constraintLayout;
        this.f66256b = materialButton;
        this.f66257c = imageView;
        this.f66258d = imageView2;
        this.f66259e = nestedScrollView;
        this.f66260f = textView;
        this.f66261g = textView2;
        this.f66262h = textView3;
        this.f66263i = textView4;
        this.f66264j = tPTextView;
    }

    @NonNull
    public static b0 a(@NonNull View view) {
        int i10 = c.i.btn_got_it;
        MaterialButton materialButton = (MaterialButton) d.a(view, i10);
        if (materialButton != null) {
            i10 = c.i.iv_tips1;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.i.iv_tips2;
                ImageView imageView2 = (ImageView) d.a(view, i10);
                if (imageView2 != null) {
                    i10 = c.i.nsv_tips;
                    NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, i10);
                    if (nestedScrollView != null) {
                        i10 = c.i.tv_num_1;
                        TextView textView = (TextView) d.a(view, i10);
                        if (textView != null) {
                            i10 = c.i.tv_num_2;
                            TextView textView2 = (TextView) d.a(view, i10);
                            if (textView2 != null) {
                                i10 = c.i.tv_tips1;
                                TextView textView3 = (TextView) d.a(view, i10);
                                if (textView3 != null) {
                                    i10 = c.i.tv_tips2;
                                    TextView textView4 = (TextView) d.a(view, i10);
                                    if (textView4 != null) {
                                        i10 = c.i.tv_title;
                                        TPTextView tPTextView = (TPTextView) d.a(view, i10);
                                        if (tPTextView != null) {
                                            return new b0((ConstraintLayout) view, materialButton, imageView, imageView2, nestedScrollView, textView, textView2, textView3, textView4, tPTextView);
                                        }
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
    public static b0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_fragment_detect_camera_manually_tip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66255a;
    }
}
