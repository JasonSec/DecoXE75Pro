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

public final class fd implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81882a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageButton f81883b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f81884c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81885d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f81886e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f81887f;

    private fd(@NonNull ConstraintLayout constraintLayout, @NonNull ImageButton imageButton, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull g gVar) {
        this.f81882a = constraintLayout;
        this.f81883b = imageButton;
        this.f81884c = imageView;
        this.f81885d = textView;
        this.f81886e = tPTextView;
        this.f81887f = gVar;
    }

    @NonNull
    public static fd a(@NonNull View view) {
        int i10 = R.id.next_btn;
        ImageButton imageButton = (ImageButton) d.a(view, R.id.next_btn);
        if (imageButton != null) {
            i10 = R.id.port_introduce;
            ImageView imageView = (ImageView) d.a(view, R.id.port_introduce);
            if (imageView != null) {
                i10 = R.id.quicksetup_combo_tips;
                TextView textView = (TextView) d.a(view, R.id.quicksetup_combo_tips);
                if (textView != null) {
                    i10 = R.id.quicksetup_combo_title;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.quicksetup_combo_title);
                    if (tPTextView != null) {
                        i10 = R.id.toolbar;
                        View a10 = d.a(view, R.id.toolbar);
                        if (a10 != null) {
                            return new fd((ConstraintLayout) view, imageButton, imageView, textView, tPTextView, g.a(a10));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static fd c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static fd d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_onboarding_combo_reminding, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81882a;
    }
}
