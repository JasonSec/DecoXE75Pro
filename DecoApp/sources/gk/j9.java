package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class j9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82882a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f82883b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f82884c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f82885d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82886e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f82887f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f82888g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Button f82889h;

    private j9(@NonNull ConstraintLayout constraintLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull ConstraintLayout constraintLayout2, @NonNull Button button, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull TextView textView2, @NonNull Button button2) {
        this.f82882a = constraintLayout;
        this.f82883b = tPIndeterminateProgressButton;
        this.f82884c = constraintLayout2;
        this.f82885d = button;
        this.f82886e = textView;
        this.f82887f = recyclerView;
        this.f82888g = textView2;
        this.f82889h = button2;
    }

    @NonNull
    public static j9 a(@NonNull View view) {
        int i10 = R.id.check_again_btn;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.check_again_btn);
        if (tPIndeterminateProgressButton != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = R.id.more_help_btn;
            Button button = (Button) d.a(view, R.id.more_help_btn);
            if (button != null) {
                i10 = R.id.status_comment;
                TextView textView = (TextView) d.a(view, R.id.status_comment);
                if (textView != null) {
                    i10 = R.id.status_message_list;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.status_message_list);
                    if (recyclerView != null) {
                        i10 = R.id.status_title;
                        TextView textView2 = (TextView) d.a(view, R.id.status_title);
                        if (textView2 != null) {
                            i10 = R.id.wifi_schedule_turnoff_btn;
                            Button button2 = (Button) d.a(view, R.id.wifi_schedule_turnoff_btn);
                            if (button2 != null) {
                                return new j9(constraintLayout, tPIndeterminateProgressButton, constraintLayout, button, textView, recyclerView, textView2, button2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_device_status, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82882a;
    }
}
