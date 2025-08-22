package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ij implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82706a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f82707b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPIndeterminateProgressButton f82708c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f82709d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPUnderlineButton f82710e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPUnderlineButton f82711f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f82712g;

    private ij(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull ImageView imageView2, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPUnderlineButton tPUnderlineButton2, @NonNull TextView textView) {
        this.f82706a = constraintLayout;
        this.f82707b = imageView;
        this.f82708c = tPIndeterminateProgressButton;
        this.f82709d = imageView2;
        this.f82710e = tPUnderlineButton;
        this.f82711f = tPUnderlineButton2;
        this.f82712g = textView;
    }

    @NonNull
    public static ij a(@NonNull View view) {
        int i10 = R.id.close_btn;
        ImageView imageView = (ImageView) d.a(view, R.id.close_btn);
        if (imageView != null) {
            i10 = R.id.fingerprint_login_btn;
            TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.fingerprint_login_btn);
            if (tPIndeterminateProgressButton != null) {
                i10 = R.id.ic_deco;
                ImageView imageView2 = (ImageView) d.a(view, R.id.ic_deco);
                if (imageView2 != null) {
                    i10 = R.id.no_account_btn;
                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.no_account_btn);
                    if (tPUnderlineButton != null) {
                        i10 = R.id.password_login_btn;
                        TPUnderlineButton tPUnderlineButton2 = (TPUnderlineButton) d.a(view, R.id.password_login_btn);
                        if (tPUnderlineButton2 != null) {
                            i10 = R.id.username_tv;
                            TextView textView = (TextView) d.a(view, R.id.username_tv);
                            if (textView != null) {
                                return new ij((ConstraintLayout) view, imageView, tPIndeterminateProgressButton, imageView2, tPUnderlineButton, tPUnderlineButton2, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ij c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ij d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_fingerprint_login, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82706a;
    }
}
