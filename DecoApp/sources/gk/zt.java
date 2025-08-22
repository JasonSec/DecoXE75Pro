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

public final class zt implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86975a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f86976b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f86977c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f86978d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86979e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f86980f;

    private zt(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull Button button2, @NonNull Button button3, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f86975a = constraintLayout;
        this.f86976b = button;
        this.f86977c = button2;
        this.f86978d = button3;
        this.f86979e = textView;
        this.f86980f = tPTextView;
    }

    @NonNull
    public static zt a(@NonNull View view) {
        int i10 = R.id.btn_add_website;
        Button button = (Button) d.a(view, R.id.btn_add_website);
        if (button != null) {
            i10 = R.id.btn_got_it;
            Button button2 = (Button) d.a(view, R.id.btn_got_it);
            if (button2 != null) {
                i10 = R.id.btn_reject;
                Button button3 = (Button) d.a(view, R.id.btn_reject);
                if (button3 != null) {
                    i10 = R.id.web_access_link;
                    TextView textView = (TextView) d.a(view, R.id.web_access_link);
                    if (textView != null) {
                        i10 = R.id.web_access_tip;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.web_access_tip);
                        if (tPTextView != null) {
                            return new zt((ConstraintLayout) view, button, button2, button3, textView, tPTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static zt c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static zt d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_web_access, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86975a;
    }
}
