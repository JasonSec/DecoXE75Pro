package com.tplink.tpm5.component.antivirus.avira.reposity;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.r0;
import com.tplink.apps.data.security.homeshield.model.o;
import com.tplink.tpm5.component.network.scan.repository.bo.AviraScanResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/data/security/homeshield/model/o;", "a", "()Landroidx/lifecycle/LiveData;"}, k = 3, mv = {1, 7, 1})
final class TopoScanRepository$securityScanData$2 extends Lambda implements gm.a<LiveData<o>> {
    final /* synthetic */ TopoScanRepository this$0;

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<I, O> implements m.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TopoScanRepository f59726a;

        public a(TopoScanRepository topoScanRepository) {
            this.f59726a = topoScanRepository;
        }

        public final o apply(AviraScanResult aviraScanResult) {
            AviraScanResult o10 = this.f59726a.u(aviraScanResult);
            if (o10 != null) {
                return w0.f(o10);
            }
            return null;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoScanRepository$securityScanData$2(TopoScanRepository topoScanRepository) {
        super(0);
        this.this$0 = topoScanRepository;
    }

    @NotNull
    /* renamed from: a */
    public final LiveData<o> invoke() {
        LiveData<AviraScanResult> z10 = this.this$0.q().z();
        f0.o(z10, "meshScanRepository.aviraScanData");
        LiveData<o> b10 = r0.b(z10, new a(this.this$0));
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }
}
