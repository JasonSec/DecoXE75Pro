package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class l2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83344a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f83345b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f83346c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f83347d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f83348e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f83349f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f83350g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPListSectionView f83351h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f83352i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final g f83353j;

    private l2(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPListSectionView tPListSectionView, @NonNull TextView textView, @NonNull g gVar) {
        this.f83344a = constraintLayout;
        this.f83345b = tPConstraintCardView;
        this.f83346c = tPTwoLineItemView;
        this.f83347d = tPConstraintCardView2;
        this.f83348e = recyclerView;
        this.f83349f = tPConstraintCardView3;
        this.f83350g = tPSingleLineItemView;
        this.f83351h = tPListSectionView;
        this.f83352i = textView;
        this.f83353j = gVar;
    }

    @NonNull
    public static l2 a(@NonNull View view) {
        int i10 = R.id.current_signal_source_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.current_signal_source_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.current_signal_source_lv;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.current_signal_source_lv);
            if (tPTwoLineItemView != null) {
                i10 = R.id.devices_item_card;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.devices_item_card);
                if (tPConstraintCardView2 != null) {
                    i10 = R.id.devices_item_list;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.devices_item_list);
                    if (recyclerView != null) {
                        i10 = R.id.signal_source_enable_card;
                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view, R.id.signal_source_enable_card);
                        if (tPConstraintCardView3 != null) {
                            i10 = R.id.signal_source_enable_lv;
                            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.signal_source_enable_lv);
                            if (tPSingleLineItemView != null) {
                                i10 = R.id.signal_source_prefer_title;
                                TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.signal_source_prefer_title);
                                if (tPListSectionView != null) {
                                    i10 = R.id.signal_source_tip_tv;
                                    TextView textView = (TextView) d.a(view, R.id.signal_source_tip_tv);
                                    if (textView != null) {
                                        i10 = R.id.toolbar;
                                        View a10 = d.a(view, R.id.toolbar);
                                        if (a10 != null) {
                                            return new l2((ConstraintLayout) view, tPConstraintCardView, tPTwoLineItemView, tPConstraintCardView2, recyclerView, tPConstraintCardView3, tPSingleLineItemView, tPListSectionView, textView, g.a(a10));
                                        }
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
    public static l2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_device_signal_source, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83344a;
    }
}
