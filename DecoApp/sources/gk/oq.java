package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class oq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84259a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f84260b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f84261c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f84262d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f84263e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f84264f;

    private oq(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull Button button2) {
        this.f84259a = constraintLayout;
        this.f84260b = button;
        this.f84261c = tPUnderlineButton;
        this.f84262d = textView;
        this.f84263e = tPTextView;
        this.f84264f = button2;
    }

    @NonNull
    public static oq a(@NonNull View view) {
        int i10 = R.id.change_password_btn;
        Button button = (Button) d.a(view, R.id.change_password_btn);
        if (button != null) {
            i10 = R.id.change_password_text_btn;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.change_password_text_btn);
            if (tPUnderlineButton != null) {
                i10 = R.id.operation_description;
                TextView textView = (TextView) d.a(view, R.id.operation_description);
                if (textView != null) {
                    i10 = R.id.operation_title;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.operation_title);
                    if (tPTextView != null) {
                        i10 = R.id.untrust_device_btn;
                        Button button2 = (Button) d.a(view, R.id.untrust_device_btn);
                        if (button2 != null) {
                            return new oq((ConstraintLayout) view, button, tPUnderlineButton, textView, tPTextView, button2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static oq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static oq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_mfa_operation, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84259a;
    }
}
