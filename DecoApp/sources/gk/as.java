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
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class as implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80592a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f80593b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f80594c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f80595d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f80596e;

    private as(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull Button button, @NonNull ImageView imageView, @NonNull TPTextView tPTextView) {
        this.f80592a = constraintLayout;
        this.f80593b = textView;
        this.f80594c = button;
        this.f80595d = imageView;
        this.f80596e = tPTextView;
    }

    @NonNull
    public static as a(@NonNull View view) {
        int i10 = R.id.sheet_receive_code_description_tv;
        TextView textView = (TextView) d.a(view, R.id.sheet_receive_code_description_tv);
        if (textView != null) {
            i10 = R.id.sheet_receive_code_got_it_btn;
            Button button = (Button) d.a(view, R.id.sheet_receive_code_got_it_btn);
            if (button != null) {
                i10 = R.id.sheet_receive_code_iv;
                ImageView imageView = (ImageView) d.a(view, R.id.sheet_receive_code_iv);
                if (imageView != null) {
                    i10 = R.id.sheet_receive_code_title_tv;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.sheet_receive_code_title_tv);
                    if (tPTextView != null) {
                        return new as((ConstraintLayout) view, textView, button, imageView, tPTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static as c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static as d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_receive_code, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80592a;
    }
}
