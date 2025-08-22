package k7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class u implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f33787a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f33788b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f33789c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f33790d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f33791e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Group f33792f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f33793g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f33794h;

    private u(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Group group, @NonNull RecyclerView recyclerView, @NonNull TPTextView tPTextView) {
        this.f33787a = nestedScrollView;
        this.f33788b = tPConstraintCardView;
        this.f33789c = tPSingleLineItemView;
        this.f33790d = textView;
        this.f33791e = textView2;
        this.f33792f = group;
        this.f33793g = recyclerView;
        this.f33794h = tPTextView;
    }

    @NonNull
    public static u a(@NonNull View view) {
        int i10 = c.C0293c.channel_auto_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.C0293c.channel_auto_sw;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
            if (tPSingleLineItemView != null) {
                i10 = c.C0293c.channel_auto_tip;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.C0293c.channel_manually_tip;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.C0293c.channel_select_group;
                        Group group = (Group) d.a(view, i10);
                        if (group != null) {
                            i10 = c.C0293c.channel_select_rv;
                            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                            if (recyclerView != null) {
                                i10 = c.C0293c.channel_select_subtitle;
                                TPTextView tPTextView = (TPTextView) d.a(view, i10);
                                if (tPTextView != null) {
                                    return new u((NestedScrollView) view, tPConstraintCardView, tPSingleLineItemView, textView, textView2, group, recyclerView, tPTextView);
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
    public static u c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_ad_sheet_channel_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f33787a;
    }
}
