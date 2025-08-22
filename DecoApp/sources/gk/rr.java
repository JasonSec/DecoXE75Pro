package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class rr implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f85084a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f85085b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f85086c;

    private rr(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f85084a = nestedScrollView;
        this.f85085b = textView;
        this.f85086c = tPTextView;
    }

    @NonNull
    public static rr a(@NonNull View view) {
        int i10 = R.id.content_tv;
        TextView textView = (TextView) d.a(view, R.id.content_tv);
        if (textView != null) {
            i10 = R.id.title_tv;
            TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
            if (tPTextView != null) {
                return new rr((NestedScrollView) view, textView, tPTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static rr c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static rr d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_qos_avira_help, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f85084a;
    }
}
