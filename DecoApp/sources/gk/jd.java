package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class jd implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82926a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f82927b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f82928c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82929d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f82930e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f82931f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f82932g;

    private jd(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TPTextView tPTextView, @NonNull g gVar) {
        this.f82926a = constraintLayout;
        this.f82927b = button;
        this.f82928c = tPUnderlineButton;
        this.f82929d = textView;
        this.f82930e = imageView;
        this.f82931f = tPTextView;
        this.f82932g = gVar;
    }

    @NonNull
    public static jd a(@NonNull View view) {
        int i10 = R.id.btn_next;
        Button button = (Button) d.a(view, R.id.btn_next);
        if (button != null) {
            i10 = R.id.btn_wireless;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.btn_wireless);
            if (tPUnderlineButton != null) {
                i10 = R.id.content_tv;
                TextView textView = (TextView) d.a(view, R.id.content_tv);
                if (textView != null) {
                    i10 = R.id.image_guide;
                    ImageView imageView = (ImageView) d.a(view, R.id.image_guide);
                    if (imageView != null) {
                        i10 = R.id.title_tv;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
                        if (tPTextView != null) {
                            i10 = R.id.toolbar;
                            View a10 = d.a(view, R.id.toolbar);
                            if (a10 != null) {
                                return new jd((ConstraintLayout) view, button, tPUnderlineButton, textView, imageView, tPTextView, g.a(a10));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static jd c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static jd d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_outdoor_wired_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82926a;
    }
}
