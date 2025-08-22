package wc;

import android.text.TextUtils;
import androidx.core.view.s1;
import com.google.gson.Gson;
import com.tplink.libtpanalytics.bean.EncryptedEventParam;
import com.tplink.libtpanalytics.bean.PlaintextEventParam;
import com.tplink.libtpanalytics.bean.ScreenViewParams;
import com.tplink.libtpanalytics.utils.c;
import qc.f;
import vc.b;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final Gson f68244a = new Gson();

    public static b a(b<ScreenViewParams> bVar) {
        b bVar2 = new b();
        bVar2.u(bVar.a());
        bVar2.w(s1.f9990w);
        String c10 = bVar.c().e().c();
        c.b(bVar2, bVar.c());
        ScreenViewParams b10 = bVar.b();
        String lastScreenClass = b10.getLastScreenClass();
        String lastScreenName = b10.getLastScreenName();
        EncryptedEventParam encryptedEventParam = new EncryptedEventParam();
        encryptedEventParam.setNetWorkType(bVar.c().e().j());
        encryptedEventParam.setScreenClass(b10.getScreenClass());
        encryptedEventParam.setScreenName(b10.getScreenName());
        if (!TextUtils.isEmpty(lastScreenClass)) {
            encryptedEventParam.setLastScreenClass(lastScreenClass);
        }
        if (!TextUtils.isEmpty(lastScreenName)) {
            encryptedEventParam.setLastScreenName(lastScreenName);
        }
        if (!TextUtils.isEmpty(c10)) {
            encryptedEventParam.setAccountId(c10);
        }
        PlaintextEventParam plaintextEventParam = new PlaintextEventParam();
        plaintextEventParam.setSessionId(f.a().b());
        plaintextEventParam.setScreenClass(com.tplink.libtpanalytics.utils.encrypt.c.g(b10.getScreenClass()));
        plaintextEventParam.setScreenName(com.tplink.libtpanalytics.utils.encrypt.c.g(b10.getScreenName()));
        if (!TextUtils.isEmpty(lastScreenClass)) {
            plaintextEventParam.setLastScreenClass(com.tplink.libtpanalytics.utils.encrypt.c.g(lastScreenClass));
        }
        if (!TextUtils.isEmpty(lastScreenName)) {
            plaintextEventParam.setLastScreenName(com.tplink.libtpanalytics.utils.encrypt.c.g(lastScreenName));
        }
        Gson gson = f68244a;
        bVar2.s(gson.z(encryptedEventParam));
        bVar2.y(gson.z(plaintextEventParam));
        return bVar2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0197, code lost:
        r7.setSessionId(qc.f.a().b());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x01d1, code lost:
        r1 = f68244a;
        r2 = r1.z(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x030a, code lost:
        r1 = f68244a;
        r2 = r1.z(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0310, code lost:
        r0.s(r2);
        r0.y(r1.z(r7));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x031a, code lost:
        return r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static <T> vc.b b(wc.b<T> r7) {
        /*
            vc.b r0 = new vc.b
            r0.<init>()
            java.lang.String r1 = r7.a()
            r0.u(r1)
            r1 = 1021(0x3fd, float:1.431E-42)
            r0.w(r1)
            qc.e r1 = r7.c()
            com.tplink.libtpanalytics.utils.c.b(r0, r1)
            qc.e r1 = r7.c()
            qc.c r1 = r1.e()
            java.lang.String r1 = r1.c()
            java.lang.String r2 = r7.a()
            r2.hashCode()
            int r3 = r2.hashCode()
            r4 = -1
            switch(r3) {
                case -520302671: goto L_0x009e;
                case -229571277: goto L_0x0093;
                case -43018600: goto L_0x0088;
                case 200597881: goto L_0x007d;
                case 826769674: goto L_0x0072;
                case 1066479505: goto L_0x0067;
                case 1337476263: goto L_0x005c;
                case 1665367940: goto L_0x0051;
                case 1805085941: goto L_0x0043;
                case 2126010101: goto L_0x0035;
                default: goto L_0x0033;
            }
        L_0x0033:
            goto L_0x00a8
        L_0x0035:
            java.lang.String r3 = "ga_event"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x003f
            goto L_0x00a8
        L_0x003f:
            r4 = 9
            goto L_0x00a8
        L_0x0043:
            java.lang.String r3 = "enter_background"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x004d
            goto L_0x00a8
        L_0x004d:
            r4 = 8
            goto L_0x00a8
        L_0x0051:
            java.lang.String r3 = "os_update"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x005a
            goto L_0x00a8
        L_0x005a:
            r4 = 7
            goto L_0x00a8
        L_0x005c:
            java.lang.String r3 = "app_update"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0065
            goto L_0x00a8
        L_0x0065:
            r4 = 6
            goto L_0x00a8
        L_0x0067:
            java.lang.String r3 = "app_launch"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0070
            goto L_0x00a8
        L_0x0070:
            r4 = 5
            goto L_0x00a8
        L_0x0072:
            java.lang.String r3 = "enter_foreground"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x007b
            goto L_0x00a8
        L_0x007b:
            r4 = 4
            goto L_0x00a8
        L_0x007d:
            java.lang.String r3 = "session_start"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0086
            goto L_0x00a8
        L_0x0086:
            r4 = 3
            goto L_0x00a8
        L_0x0088:
            java.lang.String r3 = "screen_view"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0091
            goto L_0x00a8
        L_0x0091:
            r4 = 2
            goto L_0x00a8
        L_0x0093:
            java.lang.String r3 = "user_engagement"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x009c
            goto L_0x00a8
        L_0x009c:
            r4 = 1
            goto L_0x00a8
        L_0x009e:
            java.lang.String r3 = "app_exception"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x00a7
            goto L_0x00a8
        L_0x00a7:
            r4 = 0
        L_0x00a8:
            switch(r4) {
                case 0: goto L_0x02af;
                case 1: goto L_0x0266;
                case 2: goto L_0x01d9;
                case 3: goto L_0x0266;
                case 4: goto L_0x0266;
                case 5: goto L_0x01a4;
                case 6: goto L_0x0168;
                case 7: goto L_0x0138;
                case 8: goto L_0x0266;
                case 9: goto L_0x00ad;
                default: goto L_0x00ab;
            }
        L_0x00ab:
            r7 = 0
            return r7
        L_0x00ad:
            java.lang.Object r2 = r7.b()
            com.tplink.libtpanalytics.bean.GAParams r2 = (com.tplink.libtpanalytics.bean.GAParams) r2
            java.lang.String r3 = r2.getCategory()
            java.lang.String r4 = r2.getAction()
            java.lang.String r5 = r2.getLabel()
            java.lang.String r2 = r2.getValue()
            com.tplink.libtpanalytics.bean.EncryptedEventParam r6 = new com.tplink.libtpanalytics.bean.EncryptedEventParam
            r6.<init>()
            qc.e r7 = r7.c()
            qc.c r7 = r7.e()
            java.lang.String r7 = r7.j()
            r6.setNetWorkType(r7)
            com.tplink.libtpanalytics.utils.a r7 = com.tplink.libtpanalytics.utils.a.g()
            java.lang.String r7 = r7.h()
            r6.setScreenClass(r7)
            r6.setCategory(r3)
            r6.setAction(r4)
            boolean r7 = android.text.TextUtils.isEmpty(r5)
            if (r7 != 0) goto L_0x00f1
            r6.setLabel(r5)
        L_0x00f1:
            boolean r7 = android.text.TextUtils.isEmpty(r2)
            if (r7 != 0) goto L_0x00fa
            r6.setValue(r2)
        L_0x00fa:
            boolean r7 = android.text.TextUtils.isEmpty(r1)
            if (r7 != 0) goto L_0x0103
            r6.setAccountId(r1)
        L_0x0103:
            com.tplink.libtpanalytics.bean.PlaintextEventParam r7 = new com.tplink.libtpanalytics.bean.PlaintextEventParam
            r7.<init>()
            qc.f r1 = qc.f.a()
            int r1 = r1.b()
            r7.setSessionId(r1)
            com.tplink.libtpanalytics.utils.a r1 = com.tplink.libtpanalytics.utils.a.g()
            java.lang.String r1 = r1.h()
            java.lang.String r1 = com.tplink.libtpanalytics.utils.encrypt.c.g(r1)
            r7.setScreenClass(r1)
            java.lang.String r1 = com.tplink.libtpanalytics.utils.encrypt.c.g(r3)
            r7.setCategory(r1)
            java.lang.String r1 = com.tplink.libtpanalytics.utils.encrypt.c.g(r4)
            r7.setAction(r1)
            com.google.gson.Gson r1 = f68244a
            java.lang.String r2 = r1.z(r6)
            goto L_0x0310
        L_0x0138:
            java.lang.Object r2 = r7.b()
            com.tplink.libtpanalytics.bean.OSUpdateParams r2 = (com.tplink.libtpanalytics.bean.OSUpdateParams) r2
            com.tplink.libtpanalytics.bean.EncryptedEventParam r3 = new com.tplink.libtpanalytics.bean.EncryptedEventParam
            r3.<init>()
            qc.e r7 = r7.c()
            qc.c r7 = r7.e()
            java.lang.String r7 = r7.j()
            r3.setNetWorkType(r7)
            java.lang.String r7 = r2.getLastVersion()
            r3.setLastVersion(r7)
            boolean r7 = android.text.TextUtils.isEmpty(r1)
            if (r7 != 0) goto L_0x0162
            r3.setAccountId(r1)
        L_0x0162:
            com.tplink.libtpanalytics.bean.PlaintextEventParam r7 = new com.tplink.libtpanalytics.bean.PlaintextEventParam
            r7.<init>()
            goto L_0x0197
        L_0x0168:
            java.lang.Object r2 = r7.b()
            com.tplink.libtpanalytics.bean.AppUpdateParams r2 = (com.tplink.libtpanalytics.bean.AppUpdateParams) r2
            com.tplink.libtpanalytics.bean.EncryptedEventParam r3 = new com.tplink.libtpanalytics.bean.EncryptedEventParam
            r3.<init>()
            qc.e r7 = r7.c()
            qc.c r7 = r7.e()
            java.lang.String r7 = r7.j()
            r3.setNetWorkType(r7)
            java.lang.String r7 = r2.getLastVersion()
            r3.setLastVersion(r7)
            boolean r7 = android.text.TextUtils.isEmpty(r1)
            if (r7 != 0) goto L_0x0192
            r3.setAccountId(r1)
        L_0x0192:
            com.tplink.libtpanalytics.bean.PlaintextEventParam r7 = new com.tplink.libtpanalytics.bean.PlaintextEventParam
            r7.<init>()
        L_0x0197:
            qc.f r1 = qc.f.a()
            int r1 = r1.b()
            r7.setSessionId(r1)
            goto L_0x030a
        L_0x01a4:
            com.tplink.libtpanalytics.bean.EncryptedEventParam r2 = new com.tplink.libtpanalytics.bean.EncryptedEventParam
            r2.<init>()
            qc.e r7 = r7.c()
            qc.c r7 = r7.e()
            java.lang.String r7 = r7.j()
            r2.setNetWorkType(r7)
            boolean r7 = android.text.TextUtils.isEmpty(r1)
            if (r7 != 0) goto L_0x01c1
            r2.setAccountId(r1)
        L_0x01c1:
            com.tplink.libtpanalytics.bean.PlaintextEventParam r7 = new com.tplink.libtpanalytics.bean.PlaintextEventParam
            r7.<init>()
            qc.f r1 = qc.f.a()
            int r1 = r1.b()
            r7.setSessionId(r1)
        L_0x01d1:
            com.google.gson.Gson r1 = f68244a
            java.lang.String r2 = r1.z(r2)
            goto L_0x0310
        L_0x01d9:
            java.lang.Object r2 = r7.b()
            com.tplink.libtpanalytics.bean.ScreenViewParams r2 = (com.tplink.libtpanalytics.bean.ScreenViewParams) r2
            java.lang.String r3 = r2.getLastScreenClass()
            com.tplink.libtpanalytics.bean.EncryptedEventParam r4 = new com.tplink.libtpanalytics.bean.EncryptedEventParam
            r4.<init>()
            qc.e r7 = r7.c()
            qc.c r7 = r7.e()
            java.lang.String r7 = r7.j()
            r4.setNetWorkType(r7)
            java.lang.String r7 = r2.getScreenClass()
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 == 0) goto L_0x020a
            com.tplink.libtpanalytics.utils.a r7 = com.tplink.libtpanalytics.utils.a.g()
            java.lang.String r7 = r7.h()
            goto L_0x020e
        L_0x020a:
            java.lang.String r7 = r2.getScreenClass()
        L_0x020e:
            r4.setScreenClass(r7)
            boolean r7 = android.text.TextUtils.isEmpty(r3)
            if (r7 != 0) goto L_0x021a
            r4.setLastScreenClass(r3)
        L_0x021a:
            boolean r7 = android.text.TextUtils.isEmpty(r1)
            if (r7 != 0) goto L_0x0223
            r4.setAccountId(r1)
        L_0x0223:
            com.tplink.libtpanalytics.bean.PlaintextEventParam r7 = new com.tplink.libtpanalytics.bean.PlaintextEventParam
            r7.<init>()
            qc.f r1 = qc.f.a()
            int r1 = r1.b()
            r7.setSessionId(r1)
            java.lang.String r1 = r2.getScreenClass()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L_0x0246
            com.tplink.libtpanalytics.utils.a r1 = com.tplink.libtpanalytics.utils.a.g()
            java.lang.String r1 = r1.h()
            goto L_0x024a
        L_0x0246:
            java.lang.String r1 = r2.getScreenClass()
        L_0x024a:
            java.lang.String r1 = com.tplink.libtpanalytics.utils.encrypt.c.g(r1)
            r7.setScreenClass(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r1 != 0) goto L_0x025e
            java.lang.String r1 = com.tplink.libtpanalytics.utils.encrypt.c.g(r3)
            r7.setLastScreenClass(r1)
        L_0x025e:
            com.google.gson.Gson r1 = f68244a
            java.lang.String r2 = r1.z(r4)
            goto L_0x0310
        L_0x0266:
            com.tplink.libtpanalytics.bean.EncryptedEventParam r2 = new com.tplink.libtpanalytics.bean.EncryptedEventParam
            r2.<init>()
            qc.e r7 = r7.c()
            qc.c r7 = r7.e()
            java.lang.String r7 = r7.j()
            r2.setNetWorkType(r7)
            com.tplink.libtpanalytics.utils.a r7 = com.tplink.libtpanalytics.utils.a.g()
            java.lang.String r7 = r7.h()
            r2.setScreenClass(r7)
            boolean r7 = android.text.TextUtils.isEmpty(r1)
            if (r7 != 0) goto L_0x028e
            r2.setAccountId(r1)
        L_0x028e:
            com.tplink.libtpanalytics.bean.PlaintextEventParam r7 = new com.tplink.libtpanalytics.bean.PlaintextEventParam
            r7.<init>()
            qc.f r1 = qc.f.a()
            int r1 = r1.b()
            r7.setSessionId(r1)
            com.tplink.libtpanalytics.utils.a r1 = com.tplink.libtpanalytics.utils.a.g()
            java.lang.String r1 = r1.h()
            java.lang.String r1 = com.tplink.libtpanalytics.utils.encrypt.c.g(r1)
            r7.setScreenClass(r1)
            goto L_0x01d1
        L_0x02af:
            java.lang.Object r2 = r7.b()
            com.tplink.libtpanalytics.bean.ExceptionParams r2 = (com.tplink.libtpanalytics.bean.ExceptionParams) r2
            com.tplink.libtpanalytics.bean.EncryptedEventParam r3 = new com.tplink.libtpanalytics.bean.EncryptedEventParam
            r3.<init>()
            qc.e r7 = r7.c()
            qc.c r7 = r7.e()
            java.lang.String r7 = r7.j()
            r3.setNetWorkType(r7)
            boolean r7 = android.text.TextUtils.isEmpty(r1)
            if (r7 != 0) goto L_0x02d2
            r3.setAccountId(r1)
        L_0x02d2:
            com.tplink.libtpanalytics.utils.a r7 = com.tplink.libtpanalytics.utils.a.g()
            java.lang.String r7 = r7.h()
            r3.setScreenClass(r7)
            java.lang.String r7 = r2.getContent()
            r3.setContent(r7)
            com.tplink.libtpanalytics.bean.PlaintextEventParam r7 = new com.tplink.libtpanalytics.bean.PlaintextEventParam
            r7.<init>()
            qc.f r1 = qc.f.a()
            int r1 = r1.b()
            r7.setSessionId(r1)
            com.tplink.libtpanalytics.utils.a r1 = com.tplink.libtpanalytics.utils.a.g()
            java.lang.String r1 = r1.h()
            java.lang.String r1 = com.tplink.libtpanalytics.utils.encrypt.c.g(r1)
            r7.setScreenClass(r1)
            java.lang.String r1 = r2.getExceptionTime()
            r7.setExceptionTimeStamp(r1)
        L_0x030a:
            com.google.gson.Gson r1 = f68244a
            java.lang.String r2 = r1.z(r3)
        L_0x0310:
            r0.s(r2)
            java.lang.String r7 = r1.z(r7)
            r0.y(r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: wc.a.b(wc.b):vc.b");
    }
}
