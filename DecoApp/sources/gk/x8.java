package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class x8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86382a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86383b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f86384c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f86385d;

    private x8(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Button button) {
        this.f86382a = constraintLayout;
        this.f86383b = textView;
        this.f86384c = textView2;
        this.f86385d = button;
    }

    @NonNull
    public static x8 a(@NonNull View view) {
        int i10 = R.id.content1_tv;
        TextView textView = (TextView) d.a(view, R.id.content1_tv);
        if (textView != null) {
            i10 = R.id.content2_tv;
            TextView textView2 = (TextView) d.a(view, R.id.content2_tv);
            if (textView2 != null) {
                i10 = R.id.ok_btn;
                Button button = (Button) d.a(view, R.id.ok_btn);
                if (button != null) {
                    return new x8((ConstraintLayout) view, textView, textView2, button);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static x8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_contact_us_tips, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86382a;
    }
}
