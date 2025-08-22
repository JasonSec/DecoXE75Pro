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

public final class l1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53032a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextViewDrawable f53033b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f53034c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f53035d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f53036e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f53037f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f53038g;

    private l1(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTextViewDrawable tPTextViewDrawable4, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.f53032a = constraintLayout;
        this.f53033b = tPTextViewDrawable;
        this.f53034c = tPTextViewDrawable2;
        this.f53035d = tPTextViewDrawable3;
        this.f53036e = tPTextViewDrawable4;
        this.f53037f = imageView;
        this.f53038g = textView;
    }

    @NonNull
    public static l1 a(@NonNull View view) {
        int i10 = c.d.first_tip_tv;
        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, i10);
        if (tPTextViewDrawable != null) {
            i10 = c.d.fourth_tip_tv;
            TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, i10);
            if (tPTextViewDrawable2 != null) {
                i10 = c.d.second_tip_tv;
                TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, i10);
                if (tPTextViewDrawable3 != null) {
                    i10 = c.d.third_tip_tv;
                    TPTextViewDrawable tPTextViewDrawable4 = (TPTextViewDrawable) d.a(view, i10);
                    if (tPTextViewDrawable4 != null) {
                        i10 = c.d.unconnect_content_iv;
                        ImageView imageView = (ImageView) d.a(view, i10);
                        if (imageView != null) {
                            i10 = c.d.unconnect_description_tv;
                            TextView textView = (TextView) d.a(view, i10);
                            if (textView != null) {
                                return new l1((ConstraintLayout) view, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPTextViewDrawable4, imageView, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_iot_onboarding_unconnect_wifi_tips, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53032a;
    }
}
