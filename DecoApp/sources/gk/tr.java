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

public final class tr implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f85553a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f85554b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f85555c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f85556d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f85557e;

    private tr(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull Button button, @NonNull RecyclerView recyclerView) {
        this.f85553a = nestedScrollView;
        this.f85554b = textView;
        this.f85555c = tPTextView;
        this.f85556d = button;
        this.f85557e = recyclerView;
    }

    @NonNull
    public static tr a(@NonNull View view) {
        int i10 = R.id.select_service_tip_tv;
        TextView textView = (TextView) d.a(view, R.id.select_service_tip_tv);
        if (textView != null) {
            i10 = R.id.select_service_title;
            TPTextView tPTextView = (TPTextView) d.a(view, R.id.select_service_title);
            if (tPTextView != null) {
                i10 = R.id.service_initial_bt;
                Button button = (Button) d.a(view, R.id.service_initial_bt);
                if (button != null) {
                    i10 = R.id.service_initial_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.service_initial_rv);
                    if (recyclerView != null) {
                        return new tr((NestedScrollView) view, textView, tPTextView, button, recyclerView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static tr c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static tr d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_qos_avira_service, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f85553a;
    }
}
