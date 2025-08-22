package com.tplink.lib.networktoolsbox.common.repository;

import android.content.Context;
import cb.f;
import com.google.gson.Gson;
import com.tplink.base.entity.storage.StorageRecordMessage;
import com.tplink.base.module.g;
import com.tplink.base.module.n;
import com.tplink.base.util.q;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApInterferSettingParam;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestResult;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ChannelTestResult;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.InterferResult;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.WifiInterferModelKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.a;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b!\u0010\"J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0016\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J#\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0012\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0006\b\u0001\u0012\u00020\n0\u0010j\n\u0012\u0006\b\u0001\u0012\u00020\n`\u00110\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\nR\u0014\u0010\u0018\u001a\u00020\u00178\u0002XD¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R#\u0010 \u001a\n \u001b*\u0004\u0018\u00010\u001a0\u001a8FX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\u0002\u0004\n\u0002\b\u0019¨\u0006#"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/repository/WifiInterferRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/Repository;", "Lkotlin/d1;", "clear", "Landroid/content/Context;", "context", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ApInterferSettingParam;", "params", "saveSettingParams", "getSettingParams", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/InterferResult;", "result", "", "saveInterferHistory", "(Landroid/content/Context;Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/InterferResult;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplink/lib/networktoolsbox/common/model/GeneralResponse;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getInterferHistory", "(Landroid/content/Context;Lkotlin/coroutines/c;)Ljava/lang/Object;", "clearHistory", "item", "deleteOneHistory", "", "WIFI_INTER_AP_PARAM", "Ljava/lang/String;", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "gson$delegate", "Lkotlin/p;", "getGson", "()Lcom/google/gson/Gson;", "gson", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class WifiInterferRepository implements Repository {
    @NotNull
    private final String WIFI_INTER_AP_PARAM = "wifi_interfer_ap_param";
    @NotNull
    private final p gson$delegate = r.a(WifiInterferRepository$gson$2.INSTANCE);

    public void clear() {
    }

    public final boolean clearHistory(@NotNull Context context) {
        f0.p(context, "context");
        return new n(context).c(q.b(new StorageRecordMessage(0L, f.f35649d, "InterferenceTest", f.f35658m, "")));
    }

    public final boolean deleteOneHistory(@NotNull Context context, @NotNull InterferResult interferResult) {
        f0.p(context, "context");
        f0.p(interferResult, "item");
        Long id2 = interferResult.getId();
        if (id2 == null) {
            return false;
        }
        return new n(context).f(q.b(new StorageRecordMessage(Long.valueOf(id2.longValue()), f.f35649d, "InterferenceTest", f.f35658m, "")));
    }

    public final Gson getGson() {
        return (Gson) this.gson$delegate.getValue();
    }

    @Nullable
    public final Object getInterferHistory(@NotNull Context context, @NotNull c<? super GeneralResponse<ArrayList<? extends InterferResult>>> cVar) {
        Object copy$default;
        List<StorageRecordMessage> m10 = new n(context).m(new StorageRecordMessage(a.g(0), f.f35649d, "InterferenceTest", f.f35658m, ""));
        ArrayList arrayList = new ArrayList();
        for (StorageRecordMessage next : m10) {
            try {
                String string = new JSONObject(next.record).getString("testType");
                new InterferResult((Long) null, WifiInterferModelKt.INTERFER_TEST_CHANNEL, a.g(System.currentTimeMillis()), (String) null, 9, (u) null);
                if (f0.g(string, WifiInterferModelKt.INTERFER_TEST_CHANNEL)) {
                    Object n10 = getGson().n(next.record, ChannelTestResult.class);
                    f0.o(n10, "gson.fromJson(item.recor…elTestResult::class.java)");
                    copy$default = ChannelTestResult.copy$default((ChannelTestResult) ((InterferResult) n10), (ArrayList) null, (String) null, (Map) null, 0, 0, 0, next.f45012id, (String) null, (Long) null, 447, (Object) null);
                } else {
                    Object n11 = getGson().n(next.record, ApTestResult.class);
                    f0.o(n11, "gson.fromJson(item.recor…ApTestResult::class.java)");
                    copy$default = ApTestResult.copy$default((ApTestResult) ((InterferResult) n11), 0, 0, 0, (ArrayList) null, 0, (String) null, (String) null, (Integer) null, (String) null, 0.0f, 0, 0, false, false, (String) null, (Map) null, 0, next.f45012id, (String) null, (ArrayList) null, (Long) null, 1966079, (Object) null);
                }
                arrayList.add(copy$default);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return new GeneralResponse().getDefaultSuccessResponse(arrayList);
    }

    @NotNull
    public final ApInterferSettingParam getSettingParams(@NotNull Context context) {
        f0.p(context, "context");
        String r10 = g.i().r(this.WIFI_INTER_AP_PARAM, "");
        if (r10 == null || r10.length() == 0) {
            return new ApInterferSettingParam(0, false, 0, 0, false, 0, 0, 127, (u) null);
        }
        Object n10 = getGson().n(r10, ApInterferSettingParam.class);
        f0.o(n10, "{\n            gson.fromJ…am::class.java)\n        }");
        return (ApInterferSettingParam) n10;
    }

    @Nullable
    public final Object saveInterferHistory(@NotNull Context context, @NotNull InterferResult interferResult, @NotNull c<? super Boolean> cVar) {
        return BuildersKt.withContext(Dispatchers.getIO(), new WifiInterferRepository$saveInterferHistory$2(context, this, interferResult, (c<? super WifiInterferRepository$saveInterferHistory$2>) null), cVar);
    }

    public final void saveSettingParams(@NotNull Context context, @NotNull ApInterferSettingParam apInterferSettingParam) {
        f0.p(context, "context");
        f0.p(apInterferSettingParam, "params");
        g.i().B(this.WIFI_INTER_AP_PARAM, getGson().z(apInterferSettingParam));
    }
}
