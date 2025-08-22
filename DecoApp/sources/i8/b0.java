package i8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class b0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48001a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f48002b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPIndeterminateProgressButton f48003c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f48004d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f48005e;

    private b0(@NonNull ConstraintLayout constraintLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton2, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f48001a = constraintLayout;
        this.f48002b = tPIndeterminateProgressButton;
        this.f48003c = tPIndeterminateProgressButton2;
        this.f48004d = textView;
        this.f48005e = tPTextView;
    }

    @NonNull
    public static b0 a(@NonNull View view) {
        int i10 = c.C0331c.btn_approve;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, i10);
        if (tPIndeterminateProgressButton != null) {
            i10 = c.C0331c.btn_reject;
            TPIndeterminateProgressButton tPIndeterminateProgressButton2 = (TPIndeterminateProgressButton) d.a(view, i10);
            if (tPIndeterminateProgressButton2 != null) {
                i10 = c.C0331c.tv_content;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.C0331c.tv_subtitle;
                    TPTextView tPTextView = (TPTextView) d.a(view, i10);
                    if (tPTextView != null) {
                        return new b0((ConstraintLayout) view, tPIndeterminateProgressButton, tPIndeterminateProgressButton2, textView, tPTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.sheet_profile_request, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48001a;
    }
}
