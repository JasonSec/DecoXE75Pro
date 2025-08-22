package com.tplink.tpm5.component.more.vpn.view.client.detail;

import android.view.GestureDetector;
import android.view.MotionEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/view/GestureDetector;", "a", "()Landroid/view/GestureDetector;"}, k = 3, mv = {1, 7, 1})
final class VPNScanActivity$singleTapDetector$2 extends Lambda implements gm.a<GestureDetector> {
    final /* synthetic */ VPNScanActivity this$0;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/detail/VPNScanActivity$singleTapDetector$2$a", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Landroid/view/MotionEvent;", "e", "", "onSingleTapConfirmed", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ VPNScanActivity f69639a;

        a(VPNScanActivity vPNScanActivity) {
            this.f69639a = vPNScanActivity;
        }

        public boolean onSingleTapConfirmed(@NotNull MotionEvent motionEvent) {
            f0.p(motionEvent, "e");
            this.f69639a.B2(motionEvent.getX(), motionEvent.getY(), true);
            return super.onSingleTapConfirmed(motionEvent);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VPNScanActivity$singleTapDetector$2(VPNScanActivity vPNScanActivity) {
        super(0);
        this.this$0 = vPNScanActivity;
    }

    @NotNull
    /* renamed from: a */
    public final GestureDetector invoke() {
        return new GestureDetector(this.this$0, new a(this.this$0));
    }
}
