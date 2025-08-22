package qj;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.manager.context.NetworkManageMode;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.notification.f;
import com.tplink.apps.network.notification.h;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.tpm5.base.lifecycle.e;
import com.tplink.tpm5.component.account.iac.g;
import com.tplink.tpm5.component.account.login.view.LoginActivity;
import com.tplink.tpm5.component.account.welcome.view.WelcomeActivity;
import com.tplink.tpm5.component.appwidget.i;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.more.firmware.view.FirmwareActivity;
import com.tplink.tpm5.component.more.workingmode.view.WorkingModeActivity;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0002J\u001c\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0002J\u001a\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u001c\u0010\u0010\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u000f\u001a\u00020\u0006H\u0002J\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u000f\u001a\u00020\u0006H\u0002J\u001e\u0010\u0015\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u001e\u0010\u0016\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u0014\u0010\u0017\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0010\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lqj/b;", "Lcom/tplink/apps/architecture/lifecycle/a$a;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "activity", "Lkotlin/d1;", "p", "Lcom/tplink/apps/network/notification/model/CloudMessageBean;", "cloudMessageBean", "m", "Lcom/tplink/libtpnetwork/mesh/global/MeshNetworkManager;", "manager", "", "targetDeviceId", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "k", "bean", "q", "Landroid/content/Intent;", "d", "Landroid/os/Bundle;", "savedInstanceState", "h", "b", "f", "intent", "o", "Lcom/tplink/apps/network/notification/f;", "a", "Lcom/tplink/apps/network/notification/f;", "notificationGenericManager", "<init>", "(Lcom/tplink/apps/network/notification/f;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class b implements a.C0285a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final f f87313a;

    @Inject
    public b(@NotNull f fVar) {
        f0.p(fVar, "notificationGenericManager");
        this.f87313a = fVar;
    }

    private final Intent d(BaseMvvmActivity<?> baseMvvmActivity, CloudMessageBean cloudMessageBean) {
        Intent intent = null;
        for (h next : this.f87313a.b()) {
            List<String> f10 = next.f();
            boolean z10 = false;
            if (f10 != null && f10.contains(cloudMessageBean.getMessageType())) {
                z10 = true;
            }
            if (z10 && (intent = next.d(baseMvvmActivity, cloudMessageBean, true)) != null) {
                break;
            }
        }
        return intent;
    }

    private final GenericNetwork k(MeshNetworkManager meshNetworkManager, String str) {
        for (GenericNetwork next : meshNetworkManager.b3()) {
            if (next != null && f0.g(str, next.u())) {
                return next;
            }
        }
        return null;
    }

    private final void m(CloudMessageBean cloudMessageBean, BaseMvvmActivity<?> baseMvvmActivity) {
        MeshNetworkManager meshNetworkManager = (MeshNetworkManager) c.a(AppCloudNetworkService.o(), MeshNetworkManager.class);
        if (!f0.g(cloudMessageBean.getDeviceId(), meshNetworkManager.U2().B())) {
            String deviceId = cloudMessageBean.getDeviceId();
            f0.m(deviceId);
            GenericNetwork k10 = k(meshNetworkManager, deviceId);
            if (!meshNetworkManager.r3() && k10 != null) {
                meshNetworkManager.W3(k10);
                meshNetworkManager.Z3().L(new a(this, baseMvvmActivity, cloudMessageBean)).J0();
            }
        } else if (!f0.g(EnumMsgSubscribeType.SECURITY_EVENTS.getName(), cloudMessageBean.getMessageType()) && !f0.g(EnumMsgSubscribeType.PARENTAL_INSIGHT_WEBSITE.getName(), cloudMessageBean.getMessageType())) {
            MainActivity mainActivity = baseMvvmActivity instanceof MainActivity ? (MainActivity) baseMvvmActivity : null;
            if (mainActivity != null) {
                q(mainActivity, cloudMessageBean);
            }
            baseMvvmActivity.getIntent().removeExtra(h.f44658b);
        }
    }

    /* access modifiers changed from: private */
    public static final void n(b bVar, BaseMvvmActivity baseMvvmActivity, CloudMessageBean cloudMessageBean) {
        f0.p(bVar, "this$0");
        f0.p(baseMvvmActivity, "$activity");
        f0.p(cloudMessageBean, "$cloudMessageBean");
        bVar.q(baseMvvmActivity, cloudMessageBean);
    }

    private final void p(BaseMvvmActivity<?> baseMvvmActivity) {
        Bundle extras = baseMvvmActivity.getIntent().getExtras();
        if (extras != null && extras.containsKey(h.f44658b)) {
            CloudMessageBean cloudMessageBean = (CloudMessageBean) extras.getSerializable(h.f44658b);
            MeshNetworkManager meshNetworkManager = (MeshNetworkManager) c.a(AppCloudNetworkService.o(), MeshNetworkManager.class);
            if ((cloudMessageBean != null ? cloudMessageBean.getDeviceId() : null) != null && meshNetworkManager.U2() != null) {
                m(cloudMessageBean, baseMvvmActivity);
            }
        }
    }

    private final void q(BaseMvvmActivity<?> baseMvvmActivity, CloudMessageBean cloudMessageBean) {
        Intent intent;
        if (baseMvvmActivity instanceof MainActivity) {
            intent = d(baseMvvmActivity, cloudMessageBean);
        } else {
            Intent intent2 = new Intent(baseMvvmActivity, MainActivity.class);
            intent2.putExtra(h.f44658b, cloudMessageBean);
            intent2.addFlags(67108864);
            intent = intent2;
        }
        if (intent != null) {
            try {
                baseMvvmActivity.startActivity(intent);
            } catch (ActivityNotFoundException e10) {
                td.a.f(e10.toString());
            }
        }
    }

    public void b(@NotNull BaseMvvmActivity<?> baseMvvmActivity, @Nullable Bundle bundle) {
        f0.p(baseMvvmActivity, "activity");
        Intent intent = baseMvvmActivity.getIntent();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            if (extras.containsKey(h.f44658b) || (intent.hasCategory("android.intent.category.LAUNCHER") && f0.g("android.intent.action.MAIN", intent.getAction()))) {
                o(intent);
            }
        }
    }

    public void f(@NotNull BaseMvvmActivity<?> baseMvvmActivity) {
        f0.p(baseMvvmActivity, "activity");
        boolean z10 = baseMvvmActivity instanceof LoginActivity;
        if (z10 || (baseMvvmActivity instanceof MainActivity)) {
            i.d(baseMvvmActivity);
            if (baseMvvmActivity instanceof MainActivity) {
                g.E();
            }
        }
        if (!z10 && !(baseMvvmActivity instanceof WelcomeActivity)) {
            p(baseMvvmActivity);
        }
    }

    public void h(@NotNull BaseMvvmActivity<?> baseMvvmActivity, @Nullable Bundle bundle) {
        f0.p(baseMvvmActivity, "activity");
        if (!(baseMvvmActivity instanceof WelcomeActivity) || !e7.c.m(baseMvvmActivity, MainActivity.class)) {
            Activity p10 = e.p();
            if (p10 == null) {
                return;
            }
            if (baseMvvmActivity.getIntent() != null && baseMvvmActivity.getIntent().getSerializableExtra(h.f44658b) == null) {
                return;
            }
            if ((p10 instanceof MeshOnboardingActivity) || (p10 instanceof WorkingModeActivity) || (p10 instanceof FirmwareActivity)) {
                baseMvvmActivity.finish();
                return;
            }
            return;
        }
        MeshNetworkManager meshNetworkManager = (MeshNetworkManager) c.a(AppCloudNetworkService.o(), MeshNetworkManager.class);
        if (meshNetworkManager.U2() != null && NetworkManageMode.NONE != meshNetworkManager.U2().A()) {
            i.q(baseMvvmActivity, baseMvvmActivity.getIntent(), true);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x000d A[LOOP:0: B:3:0x000d->B:6:0x001d, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o(@org.jetbrains.annotations.Nullable android.content.Intent r3) {
        /*
            r2 = this;
            if (r3 != 0) goto L_0x0003
            return
        L_0x0003:
            com.tplink.apps.network.notification.f r0 = r2.f87313a
            java.util.List r0 = r0.b()
            java.util.Iterator r0 = r0.iterator()
        L_0x000d:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x001f
            java.lang.Object r1 = r0.next()
            com.tplink.apps.network.notification.h r1 = (com.tplink.apps.network.notification.h) r1
            boolean r1 = r1.h(r3)
            if (r1 == 0) goto L_0x000d
        L_0x001f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qj.b.o(android.content.Intent):void");
    }
}
