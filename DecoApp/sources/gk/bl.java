package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class bl implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f80792a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f80793b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f80794c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPUnderlineButton f80795d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f80796e;

    private bl(@NonNull NestedScrollView nestedScrollView, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPTextView tPTextView) {
        this.f80792a = nestedScrollView;
        this.f80793b = recyclerView;
        this.f80794c = textView;
        this.f80795d = tPUnderlineButton;
        this.f80796e = tPTextView;
    }

    @NonNull
    public static bl a(@NonNull View view) {
        int i10 = R.id.mounting_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.mounting_rv);
        if (recyclerView != null) {
            i10 = R.id.tip1_tv;
            TextView textView = (TextView) d.a(view, R.id.tip1_tv);
            if (textView != null) {
                i10 = R.id.tip2_tv;
                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.tip2_tv);
                if (tPUnderlineButton != null) {
                    i10 = R.id.title_tv;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
                    if (tPTextView != null) {
                        return new bl((NestedScrollView) view, recyclerView, textView, tPUnderlineButton, tPTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static bl c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static bl d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_poe_mounting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f80792a;
    }
}
