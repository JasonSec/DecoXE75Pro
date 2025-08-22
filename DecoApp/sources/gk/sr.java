package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class sr implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f85339a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f85340b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f85341c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85342d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f85343e;

    private sr(@NonNull NestedScrollView nestedScrollView, @NonNull RecyclerView recyclerView, @NonNull Button button, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f85339a = nestedScrollView;
        this.f85340b = recyclerView;
        this.f85341c = button;
        this.f85342d = textView;
        this.f85343e = tPTextView;
    }

    @NonNull
    public static sr a(@NonNull View view) {
        int i10 = R.id.mode_select_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.mode_select_rv);
        if (recyclerView != null) {
            i10 = R.id.select_mode_bt;
            Button button = (Button) d.a(view, R.id.select_mode_bt);
            if (button != null) {
                i10 = R.id.select_mode_tip_tv;
                TextView textView = (TextView) d.a(view, R.id.select_mode_tip_tv);
                if (textView != null) {
                    i10 = R.id.select_mode_title;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.select_mode_title);
                    if (tPTextView != null) {
                        return new sr((NestedScrollView) view, recyclerView, button, textView, tPTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static sr c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static sr d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_qos_avira_mode, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f85339a;
    }
}
