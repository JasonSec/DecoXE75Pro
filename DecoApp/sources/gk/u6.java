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
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class u6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85633a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Group f85634b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ek f85635c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f85636d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f85637e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f85638f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f85639g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPBlankView f85640h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RecyclerView f85641i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPListSectionView f85642j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f85643k;

    private u6(@NonNull ConstraintLayout constraintLayout, @NonNull Group group, @NonNull ek ekVar, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView, @NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f85633a = constraintLayout;
        this.f85634b = group;
        this.f85635c = ekVar;
        this.f85636d = tPConstraintCardView;
        this.f85637e = tPSingleLineItemView;
        this.f85638f = tPSingleLineItemView2;
        this.f85639g = tPConstraintCardView2;
        this.f85640h = tPBlankView;
        this.f85641i = recyclerView;
        this.f85642j = tPListSectionView;
        this.f85643k = tPTwoLineItemView;
    }

    @NonNull
    public static u6 a(@NonNull View view) {
        int i10 = R.id.device_group;
        Group group = (Group) d.a(view, R.id.device_group);
        if (group != null) {
            i10 = R.id.manager_tip_layout;
            View a10 = d.a(view, R.id.manager_tip_layout);
            if (a10 != null) {
                ek a11 = ek.a(a10);
                i10 = R.id.scan_btn;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.scan_btn);
                if (tPConstraintCardView != null) {
                    i10 = R.id.scan_device_btn;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.scan_device_btn);
                    if (tPSingleLineItemView != null) {
                        i10 = R.id.usb_authentication;
                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.usb_authentication);
                        if (tPSingleLineItemView2 != null) {
                            i10 = R.id.usb_card;
                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.usb_card);
                            if (tPConstraintCardView2 != null) {
                                i10 = R.id.usb_device_empty_tv;
                                TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.usb_device_empty_tv);
                                if (tPBlankView != null) {
                                    i10 = R.id.usb_device_rv;
                                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.usb_device_rv);
                                    if (recyclerView != null) {
                                        i10 = R.id.usb_devices_text;
                                        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.usb_devices_text);
                                        if (tPListSectionView != null) {
                                            i10 = R.id.usb_time_machine;
                                            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.usb_time_machine);
                                            if (tPTwoLineItemView != null) {
                                                return new u6((ConstraintLayout) view, group, a11, tPConstraintCardView, tPSingleLineItemView, tPSingleLineItemView2, tPConstraintCardView2, tPBlankView, recyclerView, tPListSectionView, tPTwoLineItemView);
                                            }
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
    public static u6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_usb_sharing, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85633a;
    }
}
