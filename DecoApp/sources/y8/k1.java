package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.text.TPTextViewDrawable;
import t1.c;
import t1.d;

public final class k1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53006a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f53007b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f53008c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f53009d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f53010e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f53011f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextViewDrawable f53012g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextViewDrawable f53013h;

    private k1(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TextView textView2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTextViewDrawable tPTextViewDrawable4) {
        this.f53006a = constraintLayout;
        this.f53007b = imageView;
        this.f53008c = textView;
        this.f53009d = tPTextViewDrawable;
        this.f53010e = tPTextViewDrawable2;
        this.f53011f = textView2;
        this.f53012g = tPTextViewDrawable3;
        this.f53013h = tPTextViewDrawable4;
    }

    @NonNull
    public static k1 a(@NonNull View view) {
        int i10 = c.d.content_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.d.description_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.d.first_tip_tv;
                TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, i10);
                if (tPTextViewDrawable != null) {
                    i10 = c.d.fourth_tip_tv;
                    TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, i10);
                    if (tPTextViewDrawable2 != null) {
                        i10 = c.d.note_tv;
                        TextView textView2 = (TextView) d.a(view, i10);
                        if (textView2 != null) {
                            i10 = c.d.second_tip_tv;
                            TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, i10);
                            if (tPTextViewDrawable3 != null) {
                                i10 = c.d.third_tip_tv;
                                TPTextViewDrawable tPTextViewDrawable4 = (TPTextViewDrawable) d.a(view, i10);
                                if (tPTextViewDrawable4 != null) {
                                    return new k1((ConstraintLayout) view, imageView, textView, tPTextViewDrawable, tPTextViewDrawable2, textView2, tPTextViewDrawable3, tPTextViewDrawable4);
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
    public static k1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_iot_onboarding_reset_tips, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53006a;
    }
}
