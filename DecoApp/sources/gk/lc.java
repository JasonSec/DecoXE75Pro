package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class lc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83475a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f83476b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f83477c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f83478d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageButton f83479e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f83480f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f83481g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f83482h;

    private lc(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageButton imageButton, @NonNull g gVar, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f83475a = constraintLayout;
        this.f83476b = imageView;
        this.f83477c = imageView2;
        this.f83478d = imageView3;
        this.f83479e = imageButton;
        this.f83480f = gVar;
        this.f83481g = textView;
        this.f83482h = tPTextView;
    }

    @NonNull
    public static lc a(@NonNull View view) {
        int i10 = R.id.device_bg;
        ImageView imageView = (ImageView) d.a(view, R.id.device_bg);
        if (imageView != null) {
            i10 = R.id.device_connection_iv;
            ImageView imageView2 = (ImageView) d.a(view, R.id.device_connection_iv);
            if (imageView2 != null) {
                i10 = R.id.device_iv;
                ImageView imageView3 = (ImageView) d.a(view, R.id.device_iv);
                if (imageView3 != null) {
                    i10 = R.id.next_btn;
                    ImageButton imageButton = (ImageButton) d.a(view, R.id.next_btn);
                    if (imageButton != null) {
                        i10 = R.id.toolbar;
                        View a10 = d.a(view, R.id.toolbar);
                        if (a10 != null) {
                            g a11 = g.a(a10);
                            i10 = R.id.tss_ap_guide_content;
                            TextView textView = (TextView) d.a(view, R.id.tss_ap_guide_content);
                            if (textView != null) {
                                i10 = R.id.tss_ap_guide_title;
                                TPTextView tPTextView = (TPTextView) d.a(view, R.id.tss_ap_guide_title);
                                if (tPTextView != null) {
                                    return new lc((ConstraintLayout) view, imageView, imageView2, imageView3, imageButton, a11, textView, tPTextView);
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
    public static lc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static lc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_tss_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83475a;
    }
}
