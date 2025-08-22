package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.HistoryStep;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001#B\u0007¢\u0006\u0004\b \u0010!J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u001a\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/ExamHistoryModalFragment;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "Lmc/a;", "Lkotlin/d1;", "J2", "I2", "Landroidx/fragment/app/Fragment;", "targetFragment", "", "tag", "K2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "view", "L1", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/HistoryStep;", "step", "b0", "L", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/ExamHistoryListShareFragment;", "X", "Lkotlin/p;", "H2", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/ExamHistoryListShareFragment;", "historyListFragment", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/ExamHistoryDetailShareFragment;", "Y", "G2", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/ExamHistoryDetailShareFragment;", "historyDetailFragment", "<init>", "()V", "Z", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class ExamHistoryModalFragment extends TPModalBottomSheet implements mc.a {
    @NotNull
    public static final a Z = new a((u) null);
    @NotNull
    private final p X = r.a(ExamHistoryModalFragment$historyListFragment$2.f55066a);
    @NotNull
    private final p Y = r.a(ExamHistoryModalFragment$historyDetailFragment$2.f55065a);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/ExamHistoryModalFragment$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/ExamHistoryModalFragment;", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final ExamHistoryModalFragment a() {
            return new ExamHistoryModalFragment();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f55064a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.tplink.lib.networktoolsbox.ui.wireless_examine.HistoryStep[] r0 = com.tplink.lib.networktoolsbox.ui.wireless_examine.HistoryStep.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.lib.networktoolsbox.ui.wireless_examine.HistoryStep r1 = com.tplink.lib.networktoolsbox.ui.wireless_examine.HistoryStep.HISTORY_LIST     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.lib.networktoolsbox.ui.wireless_examine.HistoryStep r1 = com.tplink.lib.networktoolsbox.ui.wireless_examine.HistoryStep.HISTORY_DETAIL     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f55064a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wireless_examine.view.ExamHistoryModalFragment.b.<clinit>():void");
        }
    }

    private final ExamHistoryDetailShareFragment G2() {
        return (ExamHistoryDetailShareFragment) this.Y.getValue();
    }

    private final ExamHistoryListShareFragment H2() {
        return (ExamHistoryListShareFragment) this.X.getValue();
    }

    private final void I2() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        X1(false);
        Z1(Integer.valueOf(c.s.ThemeOverlay_NetworkTools_BottomSheetDialog));
        S1(Integer.valueOf(c.l.tools_fragment_modal_base));
    }

    private final void J2() {
        ExamHistoryListShareFragment H2 = H2();
        String name = H2().getClass().getName();
        f0.o(name, "historyListFragment.javaClass.name");
        K2(H2, name);
    }

    private final void K2(Fragment fragment, String str) {
        getChildFragmentManager().u().D(c.i.fragment_ly, fragment, str).o((String) null).r();
    }

    public void L() {
        ExamHistoryDetailShareFragment G2 = G2();
        String name = G2().getClass().getName();
        f0.o(name, "historyDetailFragment.javaClass.name");
        K2(G2, name);
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
        super.L1(view, bundle);
        J2();
    }

    public void b0(@NotNull HistoryStep historyStep) {
        f0.p(historyStep, "step");
        int i10 = b.f55064a[historyStep.ordinal()];
        if (i10 == 1) {
            dismiss();
        } else if (i10 == 2) {
            ExamHistoryListShareFragment H2 = H2();
            String name = H2().getClass().getName();
            f0.o(name, "historyListFragment.javaClass.name");
            K2(H2, name);
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        I2();
        super.onCreate(bundle);
    }
}
