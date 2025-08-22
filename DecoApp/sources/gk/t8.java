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

public final class t8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85453a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f85454b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f85455c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f85456d;

    private t8(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f85453a = constraintLayout;
        this.f85454b = button;
        this.f85455c = textView;
        this.f85456d = tPTextView;
    }

    @NonNull
    public static t8 a(@NonNull View view) {
        int i10 = R.id.btn_done;
        Button button = (Button) d.a(view, R.id.btn_done);
        if (button != null) {
            i10 = R.id.content;
            TextView textView = (TextView) d.a(view, R.id.content);
            if (textView != null) {
                i10 = R.id.title;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.title);
                if (tPTextView != null) {
                    return new t8((ConstraintLayout) view, button, textView, tPTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static t8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_client_connect_unknown, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85453a;
    }
}
