package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ps implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f84527a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f84528b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f84529c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f84530d;

    private ps(@NonNull NestedScrollView nestedScrollView, @NonNull Button button, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f84527a = nestedScrollView;
        this.f84528b = button;
        this.f84529c = textView;
        this.f84530d = tPTextView;
    }

    @NonNull
    public static ps a(@NonNull View view) {
        int i10 = R.id.got_it_btn;
        Button button = (Button) d.a(view, R.id.got_it_btn);
        if (button != null) {
            i10 = R.id.tip_tv;
            TextView textView = (TextView) d.a(view, R.id.tip_tv);
            if (textView != null) {
                i10 = R.id.title_tv;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
                if (tPTextView != null) {
                    return new ps((NestedScrollView) view, button, textView, tPTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ps c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ps d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_speed_test_multi_server_help, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f84527a;
    }
}
