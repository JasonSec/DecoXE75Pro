package com.tplink.lib.networktoolsbox.ui.port_checker;

import android.content.Context;
import com.tplink.base.entity.operator.PortScanResult;
import com.tplink.lib.networktoolsbox.ui.port_checker.model.PortInfoItem;
import com.tplink.lib.networktoolsbox.ui.port_checker.model.PortItemViewType;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0004H\u0002J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00038\u0002XD¢\u0006\u0006\n\u0004\b\t\u0010\u000eR7\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u00048BX\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortsDescUtils;", "", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "c", "Lcom/tplink/base/entity/operator/PortScanResult;", "scanResult", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/model/PortInfoItem;", "b", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Ljava/lang/String;", "PORTS_DESC_XML", "Lkotlin/p;", "d", "()Ljava/util/HashMap;", "portsDescMap", "<init>", "(Landroid/content/Context;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PortsDescUtils {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f54565a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f54566b = "ports_desc.xml";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p f54567c = r.a(new PortsDescUtils$portsDescMap$2(this));

    public PortsDescUtils(@NotNull Context context) {
        f0.p(context, "context");
        this.f54565a = context;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004c A[Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x008f A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.HashMap<java.lang.String, java.lang.String> c() {
        /*
            r10 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            android.content.Context r1 = r10.f54565a     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            android.content.res.AssetManager r1 = r1.getAssets()     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            java.lang.String r2 = r10.f54566b     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            java.io.InputStream r1 = r1.open(r2)     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            java.lang.String r2 = "context.assets.open(PORTS_DESC_XML)"
            kotlin.jvm.internal.f0.o(r1, r2)     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            org.xmlpull.v1.XmlPullParser r2 = android.util.Xml.newPullParser()     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            java.lang.String r3 = "UTF-8"
            r2.setInput(r1, r3)     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            int r1 = r2.getEventType()     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            r3 = 0
            r4 = r3
            r5 = r4
        L_0x0026:
            r6 = 1
            if (r1 == r6) goto L_0x009d
            r7 = 2
            java.lang.String r8 = "port"
            r9 = 0
            if (r1 == r7) goto L_0x005c
            r7 = 3
            if (r1 == r7) goto L_0x0034
            goto L_0x008f
        L_0x0034:
            java.lang.String r1 = r2.getName()     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r8)     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            if (r1 == 0) goto L_0x008f
            if (r4 == 0) goto L_0x0049
            int r1 = r4.length()     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            if (r1 != 0) goto L_0x0047
            goto L_0x0049
        L_0x0047:
            r1 = r9
            goto L_0x004a
        L_0x0049:
            r1 = r6
        L_0x004a:
            if (r1 != 0) goto L_0x008f
            if (r5 == 0) goto L_0x0056
            int r1 = r5.length()     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            if (r1 != 0) goto L_0x0055
            goto L_0x0056
        L_0x0055:
            r6 = r9
        L_0x0056:
            if (r6 != 0) goto L_0x008f
            r0.put(r4, r5)     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            goto L_0x008f
        L_0x005c:
            java.lang.String r1 = r2.getName()     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r8)     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            if (r1 == 0) goto L_0x008f
            int r1 = r2.getAttributeCount()     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            int r1 = r1 - r6
            r4 = r3
            r5 = r4
            if (r1 < 0) goto L_0x008f
        L_0x006f:
            java.lang.String r6 = r2.getAttributeName(r9)     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            java.lang.String r7 = r2.getAttributeValue(r9)     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            java.lang.String r8 = "name"
            boolean r8 = kotlin.jvm.internal.f0.g(r6, r8)     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            if (r8 == 0) goto L_0x0081
            r4 = r7
            goto L_0x008a
        L_0x0081:
            java.lang.String r8 = "desc"
            boolean r6 = kotlin.jvm.internal.f0.g(r6, r8)     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            if (r6 == 0) goto L_0x008a
            r5 = r7
        L_0x008a:
            if (r9 == r1) goto L_0x008f
            int r9 = r9 + 1
            goto L_0x006f
        L_0x008f:
            int r1 = r2.next()     // Catch:{ XmlPullParserException -> 0x0099, IOException -> 0x0094 }
            goto L_0x0026
        L_0x0094:
            r1 = move-exception
            r1.printStackTrace()
            goto L_0x009d
        L_0x0099:
            r1 = move-exception
            r1.printStackTrace()
        L_0x009d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.port_checker.PortsDescUtils.c():java.util.HashMap");
    }

    private final HashMap<String, String> d() {
        return (HashMap) this.f54567c.getValue();
    }

    @NotNull
    public final PortInfoItem b(@NotNull PortScanResult portScanResult) {
        f0.p(portScanResult, "scanResult");
        String valueOf = String.valueOf(portScanResult.getPortNumber());
        String str = d().get(valueOf);
        if (str == null || str.length() == 0) {
            str = "--";
        }
        return new PortInfoItem(PortItemViewType.NORMAL, valueOf, str);
    }
}
