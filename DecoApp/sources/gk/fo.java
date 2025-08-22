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
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class fo implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81926a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f81927b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f81928c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81929d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f81930e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPUnderlineButton f81931f;

    private fo(@NonNull ConstraintLayout constraintLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull TPUnderlineButton tPUnderlineButton) {
        this.f81926a = constraintLayout;
        this.f81927b = tPIndeterminateProgressButton;
        this.f81928c = imageView;
        this.f81929d = textView;
        this.f81930e = tPTextView;
        this.f81931f = tPUnderlineButton;
    }

    @NonNull
    public static fo a(@NonNull View view) {
        int i10 = R.id.backup_btn;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.backup_btn);
        if (tPIndeterminateProgressButton != null) {
            i10 = R.id.backup_description_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.backup_description_iv);
            if (imageView != null) {
                i10 = R.id.backup_description_tv;
                TextView textView = (TextView) d.a(view, R.id.backup_description_tv);
                if (textView != null) {
                    i10 = R.id.backup_title_tv;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.backup_title_tv);
                    if (tPTextView != null) {
                        i10 = R.id.not_backup_btn;
                        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.not_backup_btn);
                        if (tPUnderlineButton != null) {
                            return new fo((ConstraintLayout) view, tPIndeterminateProgressButton, imageView, textView, tPTextView, tPUnderlineButton);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static fo c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static fo d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_delete_config_backup, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81926a;
    }
}
