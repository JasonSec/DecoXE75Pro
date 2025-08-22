package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class x6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86367a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ek f86368b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f86369c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f86370d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86371e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPBlankView f86372f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f86373g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPListSectionView f86374h;

    private x6(@NonNull ConstraintLayout constraintLayout, @NonNull ek ekVar, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView) {
        this.f86367a = constraintLayout;
        this.f86368b = ekVar;
        this.f86369c = tPTwoLineItemView;
        this.f86370d = tPConstraintCardView;
        this.f86371e = textView;
        this.f86372f = tPBlankView;
        this.f86373g = recyclerView;
        this.f86374h = tPListSectionView;
    }

    @NonNull
    public static x6 a(@NonNull View view) {
        int i10 = R.id.manager_tip_layout;
        View a10 = d.a(view, R.id.manager_tip_layout);
        if (a10 != null) {
            ek a11 = ek.a(a10);
            i10 = R.id.voice_mail_entry;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.voice_mail_entry);
            if (tPTwoLineItemView != null) {
                i10 = R.id.voice_mail_entry_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.voice_mail_entry_card);
                if (tPConstraintCardView != null) {
                    i10 = R.id.voice_mail_illusion_tv;
                    TextView textView = (TextView) d.a(view, R.id.voice_mail_illusion_tv);
                    if (textView != null) {
                        i10 = R.id.voice_mail_list_empty_tv;
                        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.voice_mail_list_empty_tv);
                        if (tPBlankView != null) {
                            i10 = R.id.voice_mail_list_rv;
                            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.voice_mail_list_rv);
                            if (recyclerView != null) {
                                i10 = R.id.voice_mail_list_title;
                                TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.voice_mail_list_title);
                                if (tPListSectionView != null) {
                                    return new x6((ConstraintLayout) view, a11, tPTwoLineItemView, tPConstraintCardView, textView, tPBlankView, recyclerView, tPListSectionView);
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
    public static x6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_voice_mail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86367a;
    }
}
