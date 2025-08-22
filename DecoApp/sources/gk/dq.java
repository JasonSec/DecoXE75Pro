package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class dq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81401a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final CoordinatorLayout f81402b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPIndeterminateProgressButton f81403c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81404d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f81405e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f81406f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f81407g;

    private dq(@NonNull ConstraintLayout constraintLayout, @NonNull CoordinatorLayout coordinatorLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull TPTextView tPTextView) {
        this.f81401a = constraintLayout;
        this.f81402b = coordinatorLayout;
        this.f81403c = tPIndeterminateProgressButton;
        this.f81404d = textView;
        this.f81405e = imageView;
        this.f81406f = textView2;
        this.f81407g = tPTextView;
    }

    @NonNull
    public static dq a(@NonNull View view) {
        int i10 = R.id.snackbar_layout;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) d.a(view, R.id.snackbar_layout);
        if (coordinatorLayout != null) {
            i10 = R.id.update_btn;
            TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.update_btn);
            if (tPIndeterminateProgressButton != null) {
                i10 = R.id.update_content_tv;
                TextView textView = (TextView) d.a(view, R.id.update_content_tv);
                if (textView != null) {
                    i10 = R.id.update_iv;
                    ImageView imageView = (ImageView) d.a(view, R.id.update_iv);
                    if (imageView != null) {
                        i10 = R.id.update_tips_tv;
                        TextView textView2 = (TextView) d.a(view, R.id.update_tips_tv);
                        if (textView2 != null) {
                            i10 = R.id.update_title_tv;
                            TPTextView tPTextView = (TPTextView) d.a(view, R.id.update_title_tv);
                            if (tPTextView != null) {
                                return new dq((ConstraintLayout) view, coordinatorLayout, tPIndeterminateProgressButton, textView, imageView, textView2, tPTextView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static dq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static dq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_mesh_ap_onboarding_isp_profile_update, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81401a;
    }
}
