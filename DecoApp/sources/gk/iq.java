package gk;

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
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class iq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82743a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextViewDrawable f82744b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f82745c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82746d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f82747e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPUnderlineButton f82748f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f82749g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Button f82750h;

    private iq(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ImageView imageView, @NonNull Button button) {
        this.f82743a = constraintLayout;
        this.f82744b = tPTextViewDrawable;
        this.f82745c = tPTextViewDrawable2;
        this.f82746d = textView;
        this.f82747e = tPTextView;
        this.f82748f = tPUnderlineButton;
        this.f82749g = imageView;
        this.f82750h = button;
    }

    @NonNull
    public static iq a(@NonNull View view) {
        int i10 = R.id.avs_failed_content_1_tv;
        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.avs_failed_content_1_tv);
        if (tPTextViewDrawable != null) {
            i10 = R.id.avs_failed_content_2_tv;
            TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.avs_failed_content_2_tv);
            if (tPTextViewDrawable2 != null) {
                i10 = R.id.avs_failed_note_tv;
                TextView textView = (TextView) d.a(view, R.id.avs_failed_note_tv);
                if (textView != null) {
                    i10 = R.id.avs_failed_title_tv;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.avs_failed_title_tv);
                    if (tPTextView != null) {
                        i10 = R.id.avs_sign_in_later_tv;
                        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.avs_sign_in_later_tv);
                        if (tPUnderlineButton != null) {
                            i10 = R.id.avs_title_tv;
                            ImageView imageView = (ImageView) d.a(view, R.id.avs_title_tv);
                            if (imageView != null) {
                                i10 = R.id.try_again_btn;
                                Button button = (Button) d.a(view, R.id.try_again_btn);
                                if (button != null) {
                                    return new iq((ConstraintLayout) view, tPTextViewDrawable, tPTextViewDrawable2, textView, tPTextView, tPUnderlineButton, imageView, button);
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
    public static iq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static iq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_mesh_onboarding_avs_login_fail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82743a;
    }
}
