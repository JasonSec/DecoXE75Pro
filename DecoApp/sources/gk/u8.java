package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class u8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85651a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f85652b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f85653c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPBlankView f85654d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Group f85655e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f85656f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPListSectionView f85657g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Group f85658h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RecyclerView f85659i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPListSectionView f85660j;

    private u8(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPBlankView tPBlankView, @NonNull Group group, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView, @NonNull Group group2, @NonNull RecyclerView recyclerView2, @NonNull TPListSectionView tPListSectionView2) {
        this.f85651a = constraintLayout;
        this.f85652b = tPConstraintCardView;
        this.f85653c = tPConstraintCardView2;
        this.f85654d = tPBlankView;
        this.f85655e = group;
        this.f85656f = recyclerView;
        this.f85657g = tPListSectionView;
        this.f85658h = group2;
        this.f85659i = recyclerView2;
        this.f85660j = tPListSectionView2;
    }

    @NonNull
    public static u8 a(@NonNull View view) {
        int i10 = R.id.client_item_card_iot;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.client_item_card_iot);
        if (tPConstraintCardView != null) {
            i10 = R.id.client_item_card_main;
            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.client_item_card_main);
            if (tPConstraintCardView2 != null) {
                i10 = R.id.empty_tv;
                TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.empty_tv);
                if (tPBlankView != null) {
                    i10 = R.id.iot_network_group;
                    Group group = (Group) d.a(view, R.id.iot_network_group);
                    if (group != null) {
                        i10 = R.id.iot_network_rv;
                        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.iot_network_rv);
                        if (recyclerView != null) {
                            i10 = R.id.iot_network_section_view;
                            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.iot_network_section_view);
                            if (tPListSectionView != null) {
                                i10 = R.id.main_network_group;
                                Group group2 = (Group) d.a(view, R.id.main_network_group);
                                if (group2 != null) {
                                    i10 = R.id.main_network_rv;
                                    RecyclerView recyclerView2 = (RecyclerView) d.a(view, R.id.main_network_rv);
                                    if (recyclerView2 != null) {
                                        i10 = R.id.main_network_section_view;
                                        TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view, R.id.main_network_section_view);
                                        if (tPListSectionView2 != null) {
                                            return new u8((ConstraintLayout) view, tPConstraintCardView, tPConstraintCardView2, tPBlankView, group, recyclerView, tPListSectionView, group2, recyclerView2, tPListSectionView2);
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
    public static u8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_client_isolation_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85651a;
    }
}
