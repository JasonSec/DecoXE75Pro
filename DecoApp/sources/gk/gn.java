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

public final class gn implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82198a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f82199b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82200c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f82201d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f82202e;

    private gn(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Button button, @NonNull Button button2) {
        this.f82198a = constraintLayout;
        this.f82199b = textView;
        this.f82200c = textView2;
        this.f82201d = button;
        this.f82202e = button2;
    }

    @NonNull
    public static gn a(@NonNull View view) {
        int i10 = R.id.avoid_client_list_failed_description;
        TextView textView = (TextView) d.a(view, R.id.avoid_client_list_failed_description);
        if (textView != null) {
            i10 = R.id.avoid_client_list_failed_title;
            TextView textView2 = (TextView) d.a(view, R.id.avoid_client_list_failed_title);
            if (textView2 != null) {
                i10 = R.id.later_btn;
                Button button = (Button) d.a(view, R.id.later_btn);
                if (button != null) {
                    i10 = R.id.setting_btn;
                    Button button2 = (Button) d.a(view, R.id.setting_btn);
                    if (button2 != null) {
                        return new gn((ConstraintLayout) view, textView, textView2, button, button2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static gn c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static gn d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_client_list_failed_tip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82198a;
    }
}
