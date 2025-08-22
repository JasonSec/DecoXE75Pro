package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class vp implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86012a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86013b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f86014c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f86015d;

    private vp(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull Button button) {
        this.f86012a = constraintLayout;
        this.f86013b = textView;
        this.f86014c = tPTextView;
        this.f86015d = button;
    }

    @NonNull
    public static vp a(@NonNull View view) {
        int i10 = R.id.content1;
        TextView textView = (TextView) d.a(view, R.id.content1);
        if (textView != null) {
            i10 = R.id.title;
            TPTextView tPTextView = (TPTextView) d.a(view, R.id.title);
            if (tPTextView != null) {
                i10 = R.id.tv_ok;
                Button button = (Button) d.a(view, R.id.tv_ok);
                if (button != null) {
                    return new vp((ConstraintLayout) view, textView, tPTextView, button);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static vp c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static vp d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_managers_helper, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86012a;
    }
}
