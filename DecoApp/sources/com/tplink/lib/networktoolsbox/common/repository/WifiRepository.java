package com.tplink.lib.networktoolsbox.common.repository;

import android.content.Context;
import cb.f;
import com.google.gson.Gson;
import com.tplink.base.constant.PingUrl;
import com.tplink.base.entity.storage.StorageRecordMessage;
import com.tplink.base.entity.wireless.wirelessdata.WiFiData;
import com.tplink.base.module.n;
import com.tplink.base.util.q;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.f0;
import kotlin.p;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b/\u0010(J\b\u0010\u0003\u001a\u00020\u0002H\u0016J!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\tJ#\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0013\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f0\u0011j\b\u0012\u0004\u0012\u00020\f`\u00120\u00062\u0006\u0010\u0005\u001a\u00020\u0004H@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\tJ\u001b\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\tJ\u0016\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\fJ\u000e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017R$\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u000b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR(\u0010!\u001a\u00020 8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b!\u0010\"\u0012\u0004\b'\u0010(\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001b\u0010.\u001a\u00020)8FX\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\u0002\u0004\n\u0002\b\u0019¨\u00060"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/repository/WifiRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/Repository;", "Lkotlin/d1;", "clear", "Landroid/content/Context;", "context", "Lcom/tplink/lib/networktoolsbox/common/model/GeneralResponse;", "Lcom/tplink/base/entity/wireless/wirelessdata/NetworkData;", "getNetworkData", "(Landroid/content/Context;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplink/base/entity/wireless/wirelessdata/WiFiData;", "getWifiData", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ExamineResult;", "result", "", "saveExamineHistory", "(Landroid/content/Context;Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ExamineResult;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getExamineHistory", "clearExamineHistory", "item", "deleteOneItem", "", "examineResult", "", "getStarRate", "wifiData", "Lcom/tplink/base/entity/wireless/wirelessdata/WiFiData;", "()Lcom/tplink/base/entity/wireless/wirelessdata/WiFiData;", "setWifiData", "(Lcom/tplink/base/entity/wireless/wirelessdata/WiFiData;)V", "", "pingUrl", "Ljava/lang/String;", "getPingUrl", "()Ljava/lang/String;", "setPingUrl", "(Ljava/lang/String;)V", "getPingUrl$annotations", "()V", "Lcom/google/gson/Gson;", "gson$delegate", "Lkotlin/p;", "getGson", "()Lcom/google/gson/Gson;", "gson", "<init>", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class WifiRepository implements Repository {
    @NotNull
    private final p gson$delegate = r.a(WifiRepository$gson$2.INSTANCE);
    @NotNull
    private String pingUrl = PingUrl.PING_URL.PING_BING;
    @Nullable
    private WiFiData wifiData;

    public static /* synthetic */ void getPingUrl$annotations() {
    }

    public void clear() {
        this.wifiData = null;
    }

    @Nullable
    public final Object clearExamineHistory(@NotNull Context context, @NotNull c<? super Boolean> cVar) {
        return BuildersKt.withContext(Dispatchers.getIO(), new WifiRepository$clearExamineHistory$2(context, (c<? super WifiRepository$clearExamineHistory$2>) null), cVar);
    }

    public final boolean deleteOneItem(@NotNull Context context, @NotNull ExamineResult examineResult) {
        f0.p(context, "context");
        f0.p(examineResult, "item");
        Long id2 = examineResult.getId();
        if (id2 == null) {
            return false;
        }
        return new n(context).f(q.b(new StorageRecordMessage(Long.valueOf(id2.longValue()), f.f35649d, "Examine", f.f35658m, "")));
    }

    @Nullable
    public final Object getExamineHistory(@NotNull Context context, @NotNull c<? super GeneralResponse<ArrayList<ExamineResult>>> cVar) {
        return BuildersKt.withContext(Dispatchers.getIO(), new WifiRepository$getExamineHistory$2(context, this, (c<? super WifiRepository$getExamineHistory$2>) null), cVar);
    }

    @NotNull
    public final Gson getGson() {
        Object value = this.gson$delegate.getValue();
        f0.o(value, "<get-gson>(...)");
        return (Gson) value;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object getNetworkData(@org.jetbrains.annotations.NotNull android.content.Context r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.c<? super com.tplink.lib.networktoolsbox.common.model.GeneralResponse<com.tplink.base.entity.wireless.wirelessdata.NetworkData>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.tplink.lib.networktoolsbox.common.repository.WifiRepository$getNetworkData$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.tplink.lib.networktoolsbox.common.repository.WifiRepository$getNetworkData$1 r0 = (com.tplink.lib.networktoolsbox.common.repository.WifiRepository$getNetworkData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.tplink.lib.networktoolsbox.common.repository.WifiRepository$getNetworkData$1 r0 = new com.tplink.lib.networktoolsbox.common.repository.WifiRepository$getNetworkData$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.d0.n(r7)
            goto L_0x0047
        L_0x0029:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0031:
            kotlin.d0.n(r7)
            kotlinx.coroutines.CoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getIO()
            com.tplink.lib.networktoolsbox.common.repository.WifiRepository$getNetworkData$data$1 r2 = new com.tplink.lib.networktoolsbox.common.repository.WifiRepository$getNetworkData$data$1
            r4 = 0
            r2.<init>(r6, r4)
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L_0x0047
            return r1
        L_0x0047:
            com.tplink.base.entity.wireless.wirelessdata.NetworkData r7 = (com.tplink.base.entity.wireless.wirelessdata.NetworkData) r7
            com.tplink.lib.networktoolsbox.common.model.GeneralResponse r6 = new com.tplink.lib.networktoolsbox.common.model.GeneralResponse
            r6.<init>()
            java.lang.String r0 = "data"
            kotlin.jvm.internal.f0.o(r7, r0)
            com.tplink.lib.networktoolsbox.common.model.GeneralResponse r6 = r6.getDefaultSuccessResponse(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.repository.WifiRepository.getNetworkData(android.content.Context, kotlin.coroutines.c):java.lang.Object");
    }

    @NotNull
    public final String getPingUrl() {
        return this.pingUrl;
    }

    public final float getStarRate(int i10) {
        if (i10 == 0) {
            return 0.0f;
        }
        boolean z10 = true;
        if (!(1 <= i10 && i10 < 21)) {
            if (21 <= i10 && i10 < 41) {
                return 2.0f;
            }
            if (41 <= i10 && i10 < 61) {
                return 3.0f;
            }
            if (61 <= i10 && i10 < 81) {
                return 4.0f;
            }
            if (81 > i10 || i10 >= 101) {
                z10 = false;
            }
            if (z10) {
                return 5.0f;
            }
        }
        return 1.5f;
    }

    @Nullable
    public final WiFiData getWifiData() {
        return this.wifiData;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    @org.jetbrains.annotations.Nullable
    @android.annotation.SuppressLint({"NewApi"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object getWifiData(@org.jetbrains.annotations.NotNull android.content.Context r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.c<? super com.tplink.lib.networktoolsbox.common.model.GeneralResponse<com.tplink.base.entity.wireless.wirelessdata.WiFiData>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.tplink.lib.networktoolsbox.common.repository.WifiRepository$getWifiData$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.tplink.lib.networktoolsbox.common.repository.WifiRepository$getWifiData$1 r0 = (com.tplink.lib.networktoolsbox.common.repository.WifiRepository$getWifiData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.tplink.lib.networktoolsbox.common.repository.WifiRepository$getWifiData$1 r0 = new com.tplink.lib.networktoolsbox.common.repository.WifiRepository$getWifiData$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 != r4) goto L_0x0032
            java.lang.Object r6 = r0.L$1
            android.content.Context r6 = (android.content.Context) r6
            java.lang.Object r0 = r0.L$0
            com.tplink.lib.networktoolsbox.common.repository.WifiRepository r0 = (com.tplink.lib.networktoolsbox.common.repository.WifiRepository) r0
            kotlin.d0.n(r7)
            goto L_0x0054
        L_0x0032:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x003a:
            kotlin.d0.n(r7)
            kotlinx.coroutines.CoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getIO()
            com.tplink.lib.networktoolsbox.common.repository.WifiRepository$getWifiData$data$1 r2 = new com.tplink.lib.networktoolsbox.common.repository.WifiRepository$getWifiData$data$1
            r2.<init>(r6, r3)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L_0x0053
            return r1
        L_0x0053:
            r0 = r5
        L_0x0054:
            com.tplink.base.entity.wireless.wirelessdata.WiFiData r7 = (com.tplink.base.entity.wireless.wirelessdata.WiFiData) r7
            r0.wifiData = r7
            if (r7 == 0) goto L_0x005e
            java.lang.String r3 = r7.getSsid()
        L_0x005e:
            java.lang.String r1 = "<unknown ssid>"
            boolean r1 = kotlin.jvm.internal.f0.g(r3, r1)
            if (r1 == 0) goto L_0x0074
            com.tplink.base.entity.wireless.wirelessdata.WiFiData r0 = r0.wifiData
            if (r0 != 0) goto L_0x006b
            goto L_0x0074
        L_0x006b:
            int r1 = com.tplink.lib.networktoolsbox.c.r.tools_network_scanner_current_wifi
            java.lang.String r6 = r6.getString(r1)
            r0.setSsid(r6)
        L_0x0074:
            com.tplink.lib.networktoolsbox.common.model.GeneralResponse r6 = new com.tplink.lib.networktoolsbox.common.model.GeneralResponse
            r6.<init>()
            com.tplink.lib.networktoolsbox.common.model.GeneralResponse r6 = r6.getDefaultNullableResponse(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.repository.WifiRepository.getWifiData(android.content.Context, kotlin.coroutines.c):java.lang.Object");
    }

    @Nullable
    public final Object saveExamineHistory(@NotNull Context context, @NotNull ExamineResult examineResult, @NotNull c<? super Boolean> cVar) {
        return BuildersKt.withContext(Dispatchers.getIO(), new WifiRepository$saveExamineHistory$2(context, this, examineResult, (c<? super WifiRepository$saveExamineHistory$2>) null), cVar);
    }

    public final void setPingUrl(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.pingUrl = str;
    }

    public final void setWifiData(@Nullable WiFiData wiFiData) {
        this.wifiData = wiFiData;
    }
}
