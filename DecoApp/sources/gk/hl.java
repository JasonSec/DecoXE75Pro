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
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class hl implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82466a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f82467b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f82468c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f82469d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f82470e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f82471f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPUnderlineButton f82472g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Button f82473h;

    private hl(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull ImageView imageView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull Button button) {
        this.f82466a = constraintLayout;
        this.f82467b = textView;
        this.f82468c = tPTextViewDrawable;
        this.f82469d = tPTextViewDrawable2;
        this.f82470e = tPTextViewDrawable3;
        this.f82471f = imageView;
        this.f82472g = tPUnderlineButton;
        this.f82473h = button;
    }

    @NonNull
    public static hl a(@NonNull View view) {
        int i10 = R.id.error_subtitle;
        TextView textView = (TextView) d.a(view, R.id.error_subtitle);
        if (textView != null) {
            i10 = R.id.error_tip_1;
            TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.error_tip_1);
            if (tPTextViewDrawable != null) {
                i10 = R.id.error_tip_2;
                TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.error_tip_2);
                if (tPTextViewDrawable2 != null) {
                    i10 = R.id.error_title;
                    TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, R.id.error_title);
                    if (tPTextViewDrawable3 != null) {
                        i10 = R.id.guide_iv;
                        ImageView imageView = (ImageView) d.a(view, R.id.guide_iv);
                        if (imageView != null) {
                            i10 = R.id.other_button;
                            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.other_button);
                            if (tPUnderlineButton != null) {
                                i10 = R.id.retry_button;
                                Button button = (Button) d.a(view, R.id.retry_button);
                                if (button != null) {
                                    return new hl((ConstraintLayout) view, textView, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, imageView, tPUnderlineButton, button);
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
    public static hl c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static hl d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_sync_setting_error, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82466a;
    }
}
