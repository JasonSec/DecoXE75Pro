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

public final class gb implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82084a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f82085b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82086c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPUnderlineButton f82087d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f82088e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f82089f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f82090g;

    private gb(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ImageView imageView, @NonNull TPTextView tPTextView, @NonNull g gVar) {
        this.f82084a = constraintLayout;
        this.f82085b = button;
        this.f82086c = textView;
        this.f82087d = tPUnderlineButton;
        this.f82088e = imageView;
        this.f82089f = tPTextView;
        this.f82090g = gVar;
    }

    @NonNull
    public static gb a(@NonNull View view) {
        int i10 = R.id.connect_btn;
        Button button = (Button) d.a(view, R.id.connect_btn);
        if (button != null) {
            i10 = R.id.guide_description;
            TextView textView = (TextView) d.a(view, R.id.guide_description);
            if (textView != null) {
                i10 = R.id.guide_description_2;
                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.guide_description_2);
                if (tPUnderlineButton != null) {
                    i10 = R.id.guide_iv;
                    ImageView imageView = (ImageView) d.a(view, R.id.guide_iv);
                    if (imageView != null) {
                        i10 = R.id.guide_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.guide_title);
                        if (tPTextView != null) {
                            i10 = R.id.toolbar;
                            View a10 = d.a(view, R.id.toolbar);
                            if (a10 != null) {
                                return new gb((ConstraintLayout) view, button, textView, tPUnderlineButton, imageView, tPTextView, g.a(a10));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static gb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static gb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_manually_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82084a;
    }
}
