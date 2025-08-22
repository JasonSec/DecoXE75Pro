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

public final class op implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84255a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f84256b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f84257c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f84258d;

    private op(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull Button button, @NonNull TPTextView tPTextView) {
        this.f84255a = constraintLayout;
        this.f84256b = textView;
        this.f84257c = button;
        this.f84258d = tPTextView;
    }

    @NonNull
    public static op a(@NonNull View view) {
        int i10 = R.id.account_existed_tip;
        TextView textView = (TextView) d.a(view, R.id.account_existed_tip);
        if (textView != null) {
            i10 = R.id.btn_bottom;
            Button button = (Button) d.a(view, R.id.btn_bottom);
            if (button != null) {
                i10 = R.id.title;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.title);
                if (tPTextView != null) {
                    return new op((ConstraintLayout) view, textView, button, tPTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static op c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static op d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_login_account_existed, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84255a;
    }
}
