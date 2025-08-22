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
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class kp implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f83273a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f83274b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f83275c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83276d;

    private kp(@NonNull NestedScrollView nestedScrollView, @NonNull RecyclerView recyclerView, @NonNull Button button, @NonNull TextView textView) {
        this.f83273a = nestedScrollView;
        this.f83274b = recyclerView;
        this.f83275c = button;
        this.f83276d = textView;
    }

    @NonNull
    public static kp a(@NonNull View view) {
        int i10 = R.id.device_list_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.device_list_rv);
        if (recyclerView != null) {
            i10 = R.id.got_it_btn;
            Button button = (Button) d.a(view, R.id.got_it_btn);
            if (button != null) {
                i10 = R.id.request_tip_tv;
                TextView textView = (TextView) d.a(view, R.id.request_tip_tv);
                if (textView != null) {
                    return new kp((NestedScrollView) view, recyclerView, button, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static kp c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static kp d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_join_block_mode, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f83273a;
    }
}
