package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class v7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85864a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f85865b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f85866c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85867d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85868e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f85869f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Group f85870g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f85871h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f85872i;

    private v7(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull Group group, @NonNull RecyclerView recyclerView, @NonNull TextView textView3) {
        this.f85864a = constraintLayout;
        this.f85865b = tPConstraintCardView;
        this.f85866c = tPSingleLineItemView;
        this.f85867d = textView;
        this.f85868e = textView2;
        this.f85869f = tPConstraintCardView2;
        this.f85870g = group;
        this.f85871h = recyclerView;
        this.f85872i = textView3;
    }

    @NonNull
    public static v7 a(@NonNull View view) {
        int i10 = R.id.channel_auto_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.channel_auto_cv);
        if (tPConstraintCardView != null) {
            i10 = R.id.channel_auto_sw;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.channel_auto_sw);
            if (tPSingleLineItemView != null) {
                i10 = R.id.channel_auto_tip;
                TextView textView = (TextView) d.a(view, R.id.channel_auto_tip);
                if (textView != null) {
                    i10 = R.id.channel_manually_tip;
                    TextView textView2 = (TextView) d.a(view, R.id.channel_manually_tip);
                    if (textView2 != null) {
                        i10 = R.id.channel_select_ccv;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.channel_select_ccv);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.channel_select_group;
                            Group group = (Group) d.a(view, R.id.channel_select_group);
                            if (group != null) {
                                i10 = R.id.channel_select_rv;
                                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.channel_select_rv);
                                if (recyclerView != null) {
                                    i10 = R.id.channel_select_subtitle;
                                    TextView textView3 = (TextView) d.a(view, R.id.channel_select_subtitle);
                                    if (textView3 != null) {
                                        return new v7((ConstraintLayout) view, tPConstraintCardView, tPSingleLineItemView, textView, textView2, tPConstraintCardView2, group, recyclerView, textView3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static v7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_wireless_channel_switch, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85864a;
    }
}
