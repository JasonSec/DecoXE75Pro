package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ht implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82526a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f82527b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPListSectionView f82528c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f82529d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f82530e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f82531f;

    private ht(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextField tPTextField, @NonNull TPListSectionView tPListSectionView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView) {
        this.f82526a = constraintLayout;
        this.f82527b = tPTextField;
        this.f82528c = tPListSectionView;
        this.f82529d = tPSingleLineItemView;
        this.f82530e = tPConstraintCardView;
        this.f82531f = textView;
    }

    @NonNull
    public static ht a(@NonNull View view) {
        int i10 = R.id.voice_remote_access_edit;
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.voice_remote_access_edit);
        if (tPTextField != null) {
            i10 = R.id.voice_remote_access_illusion_tv;
            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.voice_remote_access_illusion_tv);
            if (tPListSectionView != null) {
                i10 = R.id.voice_remote_access_switch;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.voice_remote_access_switch);
                if (tPSingleLineItemView != null) {
                    i10 = R.id.voice_remote_access_switch_card;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.voice_remote_access_switch_card);
                    if (tPConstraintCardView != null) {
                        i10 = R.id.voice_remote_access_switch_tip;
                        TextView textView = (TextView) d.a(view, R.id.voice_remote_access_switch_tip);
                        if (textView != null) {
                            return new ht((ConstraintLayout) view, tPTextField, tPListSectionView, tPSingleLineItemView, tPConstraintCardView, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ht c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ht d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_voice_remote_access, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82526a;
    }
}
