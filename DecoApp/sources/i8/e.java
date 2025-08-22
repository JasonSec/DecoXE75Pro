package i8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.text.TPTextView;
import com.tplink.design.text.TPTextViewDrawable;
import t1.c;
import t1.d;

public final class e implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f48014a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f48015b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f48016c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f48017d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f48018e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f48019f;

    private e(@NonNull FrameLayout frameLayout, @NonNull ImageView imageView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTextView tPTextView) {
        this.f48014a = frameLayout;
        this.f48015b = imageView;
        this.f48016c = tPTextViewDrawable;
        this.f48017d = tPTextViewDrawable2;
        this.f48018e = tPTextViewDrawable3;
        this.f48019f = tPTextView;
    }

    @NonNull
    public static e a(@NonNull View view) {
        int i10 = c.C0331c.image_view;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.C0331c.tip_tv_1;
            TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, i10);
            if (tPTextViewDrawable != null) {
                i10 = c.C0331c.tip_tv_2;
                TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, i10);
                if (tPTextViewDrawable2 != null) {
                    i10 = c.C0331c.tip_tv_3;
                    TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, i10);
                    if (tPTextViewDrawable3 != null) {
                        i10 = c.C0331c.title_tv;
                        TPTextView tPTextView = (TPTextView) d.a(view, i10);
                        if (tPTextView != null) {
                            return new e((FrameLayout) view, imageView, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_kid_advanced_featrure_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FrameLayout getRoot() {
        return this.f48014a;
    }
}
