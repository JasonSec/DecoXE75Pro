package com.tplink.apps.feature.security.norton.viewmodel;

import com.tplink.apps.data.security.norton.model.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/security/norton/model/a;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/security/norton/model/a;)V"}, k = 3, mv = {1, 7, 1})
final class PublicIpLookupViewModel$getIPLocation$1 extends Lambda implements l<a, d1> {
    final /* synthetic */ String $ip;
    final /* synthetic */ String $unknown;
    final /* synthetic */ PublicIpLookupViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PublicIpLookupViewModel$getIPLocation$1(String str, String str2, PublicIpLookupViewModel publicIpLookupViewModel) {
        super(1);
        this.$ip = str;
        this.$unknown = str2;
        this.this$0 = publicIpLookupViewModel;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004e, code lost:
        if ((r2.length() == 0) == true) goto L_0x0052;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0055  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.tplink.apps.data.security.norton.model.a r7) {
        /*
            r6 = this;
            com.tplink.apps.data.security.norton.model.l r0 = new com.tplink.apps.data.security.norton.model.l
            java.lang.String r1 = r6.$ip
            java.lang.String r2 = r6.$unknown
            r0.<init>(r1, r2, r2)
            if (r7 == 0) goto L_0x0060
            java.lang.String r0 = r6.$unknown
            java.lang.String r1 = r6.$ip
            java.lang.String r2 = r7.i()
            java.lang.String r3 = r7.g()
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L_0x0028
            int r3 = r3.length()
            if (r3 <= 0) goto L_0x0023
            r3 = r4
            goto L_0x0024
        L_0x0023:
            r3 = r5
        L_0x0024:
            if (r3 != r4) goto L_0x0028
            r3 = r4
            goto L_0x0029
        L_0x0028:
            r3 = r5
        L_0x0029:
            if (r3 == 0) goto L_0x0043
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = ", "
            r3.append(r2)
            java.lang.String r2 = r7.g()
            r3.append(r2)
            java.lang.String r2 = r3.toString()
        L_0x0043:
            if (r2 == 0) goto L_0x0051
            int r3 = r2.length()
            if (r3 != 0) goto L_0x004d
            r3 = r4
            goto L_0x004e
        L_0x004d:
            r3 = r5
        L_0x004e:
            if (r3 != r4) goto L_0x0051
            goto L_0x0052
        L_0x0051:
            r4 = r5
        L_0x0052:
            if (r4 == 0) goto L_0x0055
            goto L_0x0056
        L_0x0055:
            r0 = r2
        L_0x0056:
            java.lang.String r7 = r7.j()
            com.tplink.apps.data.security.norton.model.l r2 = new com.tplink.apps.data.security.norton.model.l
            r2.<init>(r1, r0, r7)
            r0 = r2
        L_0x0060:
            com.tplink.apps.feature.security.norton.viewmodel.PublicIpLookupViewModel r7 = r6.this$0
            r7.q(r0)
            com.tplink.apps.feature.security.norton.viewmodel.PublicIpLookupViewModel r7 = r6.this$0
            androidx.lifecycle.f0 r7 = r7.getResult()
            r7.n(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.viewmodel.PublicIpLookupViewModel$getIPLocation$1.a(com.tplink.apps.data.security.norton.model.a):void");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((a) obj);
        return d1.f92397a;
    }
}
