package com.tplink.lib.networktoolsbox.ui.speedTest.view;

import android.view.Window;
import android.view.WindowManager;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.speedTest.view.u;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/u;", "a", "()Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/u;"}, k = 3, mv = {1, 7, 1})
final class SpeedTestActivity$resultDialog$2 extends Lambda implements gm.a<u> {
    final /* synthetic */ SpeedTestActivity this$0;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/lib/networktoolsbox/ui/speedTest/view/SpeedTestActivity$resultDialog$2$a", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/u$a;", "Lkotlin/d1;", "b", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements u.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u f54667a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SpeedTestActivity f54668b;

        a(u uVar, SpeedTestActivity speedTestActivity) {
            this.f54667a = uVar;
            this.f54668b = speedTestActivity;
        }

        public void a() {
            this.f54668b.onBackPressed();
        }

        public void b() {
            this.f54667a.dismiss();
            this.f54668b.M3(true);
            this.f54668b.L3();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestActivity$resultDialog$2(SpeedTestActivity speedTestActivity) {
        super(0);
        this.this$0 = speedTestActivity;
    }

    @NotNull
    /* renamed from: a */
    public final u invoke() {
        u uVar = new u(this.this$0);
        Window window = uVar.getWindow();
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        if (attributes != null) {
            attributes.y = this.this$0.getResources().getDimensionPixelSize(c.g.tools_toolbar_height);
        }
        Window window2 = uVar.getWindow();
        if (window2 != null) {
            window2.setAttributes(attributes);
        }
        Window window3 = uVar.getWindow();
        if (window3 != null) {
            window3.setWindowAnimations(c.s.Widget_NetworkTools_SpeedTestResultDialogAnim);
        }
        uVar.g(new a(uVar, this.this$0));
        uVar.setCancelable(false);
        uVar.setCanceledOnTouchOutside(false);
        return uVar;
    }
}
