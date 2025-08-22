package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class i0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f33376a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f33377b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f33378c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f33379d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f33380e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f33381f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f33382g;

    private i0(@NonNull NestedScrollView nestedScrollView, @NonNull ImageView imageView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPTextView tPTextView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f33376a = nestedScrollView;
        this.f33377b = imageView;
        this.f33378c = tPUnderlineButton;
        this.f33379d = tPTextView;
        this.f33380e = textView;
        this.f33381f = textView2;
        this.f33382g = textView3;
    }

    @NonNull
    public static i0 a(@NonNull View view) {
        int i10 = c.e.eco_v2_help_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.e.eco_v2_help_learn_about_manual_mode_tv;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
            if (tPUnderlineButton != null) {
                i10 = c.e.eco_v2_help_tv1;
                TPTextView tPTextView = (TPTextView) d.a(view, i10);
                if (tPTextView != null) {
                    i10 = c.e.eco_v2_help_tv2;
                    TextView textView = (TextView) d.a(view, i10);
                    if (textView != null) {
                        i10 = c.e.eco_v2_help_tv3;
                        TextView textView2 = (TextView) d.a(view, i10);
                        if (textView2 != null) {
                            i10 = c.e.eco_v2_help_tv4;
                            TextView textView3 = (TextView) d.a(view, i10);
                            if (textView3 != null) {
                                return new i0((NestedScrollView) view, imageView, tPUnderlineButton, tPTextView, textView, textView2, textView3);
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
        View inflate = layoutInflater.inflate(c.f.mp_ad_sheet_eco_mode_advanced_help_smart, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f33376a;
    }
}
