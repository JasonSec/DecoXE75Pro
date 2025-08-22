package com.tplink.lib.networktoolsbox.common.utils;

import android.content.Context;
import androidx.annotation.ColorRes;
import com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 $2\u00060\u0001j\u0002`\u0002:\u0001%B{\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a\u0012\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\u0005\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0005\u001a\u0004\b\u0010\u0010\u0007R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0005\u001a\u0004\b\u0012\u0010\u0007R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001f\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001f¨\u0006&"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/TpToolsErrMsg;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "errMsg", "getErrMsg", "Lcom/tplink/lib/networktoolsbox/common/model/TpToolsErrorCode;", "code", "Lcom/tplink/lib/networktoolsbox/common/model/TpToolsErrorCode;", "getCode", "()Lcom/tplink/lib/networktoolsbox/common/model/TpToolsErrorCode;", "positiveStr", "getPositiveStr", "negtiveStr", "getNegtiveStr", "", "posBtnColor", "Ljava/lang/Integer;", "getPosBtnColor", "()Ljava/lang/Integer;", "negBtnColor", "getNegBtnColor", "Lkotlin/Function0;", "Lkotlin/d1;", "positiveAction", "Lgm/a;", "getPositiveAction", "()Lgm/a;", "negtiveAction", "getNegtiveAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/tplink/lib/networktoolsbox/common/model/TpToolsErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lgm/a;Lgm/a;)V", "Companion", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class TpToolsErrMsg extends Exception {
    @NotNull
    public static final a Companion = new a((u) null);
    @NotNull
    private final TpToolsErrorCode code;
    @Nullable
    private final String errMsg;
    @Nullable
    private final Integer negBtnColor;
    @Nullable
    private final gm.a<d1> negtiveAction;
    @Nullable
    private final String negtiveStr;
    @Nullable
    private final Integer posBtnColor;
    @Nullable
    private final gm.a<d1> positiveAction;
    @Nullable
    private final String positiveStr;
    @Nullable
    private final String title;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ:\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¨\u0006\u000e"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/TpToolsErrMsg$a;", "", "Landroid/content/Context;", "context", "Lcom/tplink/lib/networktoolsbox/common/model/TpToolsErrorCode;", "code", "Lkotlin/Function0;", "Lkotlin/d1;", "positiveAction", "negtiveAction", "Lcom/tplink/lib/networktoolsbox/common/utils/TpToolsErrMsg;", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        /* renamed from: com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg$a$a  reason: collision with other inner class name */
        public /* synthetic */ class C0434a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f54045a;

            /* JADX WARNING: Can't wrap try/catch for region: R(28:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|(2:25|26)|27|29) */
            /* JADX WARNING: Can't wrap try/catch for region: R(29:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|29) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
            /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0046 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0050 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x005a */
            /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0064 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x006e */
            /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0078 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
            static {
                /*
                    com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode[] r0 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r1 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.OK     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r1 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.ERROR_CODE_SDK_21     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r1 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.ERROR_CODE_SDK_23     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r1 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.ERROR_CODE_EXAMINE_QUIT     // Catch:{ NoSuchFieldError -> 0x002b }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                    r2 = 4
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
                L_0x002b:
                    com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r1 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.ERROR_CODE_CLEAR_HISTORY     // Catch:{ NoSuchFieldError -> 0x0034 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                    r2 = 5
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
                L_0x0034:
                    com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r1 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.ERROR_CODE_INTERFER_NO_FREQUENCY_INFO     // Catch:{ NoSuchFieldError -> 0x003d }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                    r2 = 6
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
                L_0x003d:
                    com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r1 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.ERROR_CODE_INTERFERENCE_TEST_ERROR     // Catch:{ NoSuchFieldError -> 0x0046 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                    r2 = 7
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
                L_0x0046:
                    com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r1 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.ERROR_CODE_SPEED_TEST_QUIT     // Catch:{ NoSuchFieldError -> 0x0050 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                    r2 = 8
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0050 }
                L_0x0050:
                    com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r1 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.ERROR_CODE_DEVICE_SCAN_QUIT     // Catch:{ NoSuchFieldError -> 0x005a }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x005a }
                    r2 = 9
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x005a }
                L_0x005a:
                    com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r1 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.ERROR_CODE_CAMERA_DETECT_QUIT     // Catch:{ NoSuchFieldError -> 0x0064 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                    r2 = 10
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0064 }
                L_0x0064:
                    com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r1 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.ERROR_CODE_PING_TEST_QUIT     // Catch:{ NoSuchFieldError -> 0x006e }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006e }
                    r2 = 11
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006e }
                L_0x006e:
                    com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r1 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.ERROR_CODE_PORT_CHECK_QUIT     // Catch:{ NoSuchFieldError -> 0x0078 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                    r2 = 12
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
                L_0x0078:
                    com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r1 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.ERROR_CODE_WIFI_INTERFERE_TEST_QUIT     // Catch:{ NoSuchFieldError -> 0x0082 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0082 }
                    r2 = 13
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0082 }
                L_0x0082:
                    f54045a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg.a.C0434a.<clinit>():void");
            }
        }

        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public static /* synthetic */ TpToolsErrMsg b(a aVar, Context context, TpToolsErrorCode tpToolsErrorCode, gm.a aVar2, gm.a aVar3, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                aVar2 = null;
            }
            if ((i10 & 8) != 0) {
                aVar3 = null;
            }
            return aVar.a(context, tpToolsErrorCode, aVar2, aVar3);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0112, code lost:
            kotlin.jvm.internal.f0.o(r1, r2);
            r0 = r13.getString(com.tplink.lib.networktoolsbox.c.r.tools_common_quit);
            kotlin.jvm.internal.f0.o(r0, "context.getString(R.string.tools_common_quit)");
            r6 = r0;
            r4 = r1;
            r3 = r7;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0125, code lost:
            r9 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0130, code lost:
            return new com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg(r3, r4, r14, r6, r7, r8, r9, r15, r16);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0088, code lost:
            kotlin.jvm.internal.f0.o(r1, r2);
            r2 = r13.getString(com.tplink.lib.networktoolsbox.c.r.tools_common_cancel);
            kotlin.jvm.internal.f0.o(r2, "context.getString(R.string.tools_common_cancel)");
            r0 = r13.getString(com.tplink.lib.networktoolsbox.c.r.tools_common_stop);
            kotlin.jvm.internal.f0.o(r0, "context.getString(R.string.tools_common_stop)");
            r6 = r0;
            r4 = r1;
            r3 = r7;
            r9 = null;
            r7 = r2;
         */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg a(@org.jetbrains.annotations.NotNull android.content.Context r13, @org.jetbrains.annotations.NotNull com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r14, @org.jetbrains.annotations.Nullable gm.a<kotlin.d1> r15, @org.jetbrains.annotations.Nullable gm.a<kotlin.d1> r16) {
            /*
                r12 = this;
                r0 = r13
                java.lang.String r1 = "context"
                kotlin.jvm.internal.f0.p(r13, r1)
                java.lang.String r1 = "code"
                r5 = r14
                kotlin.jvm.internal.f0.p(r14, r1)
                int[] r1 = com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg.a.C0434a.f54045a
                int r2 = r14.ordinal()
                r1 = r1[r2]
                java.lang.String r2 = "context.getString(R.string.tools_require_sdk_23)"
                java.lang.String r3 = "context.getString(R.string.tools_common_quit)"
                java.lang.String r4 = "context.getString(R.string.tools_common_stop)"
                java.lang.String r6 = "context.getString(R.string.tools_common_cancel)"
                java.lang.String r7 = ""
                r8 = 0
                switch(r1) {
                    case 1: goto L_0x0122;
                    case 2: goto L_0x010a;
                    case 3: goto L_0x0103;
                    case 4: goto L_0x00e0;
                    case 5: goto L_0x00ae;
                    case 6: goto L_0x0103;
                    case 7: goto L_0x00a4;
                    case 8: goto L_0x0080;
                    case 9: goto L_0x0077;
                    case 10: goto L_0x006e;
                    case 11: goto L_0x0065;
                    case 12: goto L_0x005c;
                    case 13: goto L_0x0053;
                    default: goto L_0x0022;
                }
            L_0x0022:
                int r1 = com.tplink.lib.networktoolsbox.c.r.tools_network_operation_failed_title
                java.lang.String r1 = r13.getString(r1)
                java.lang.String r2 = "context.getString(R.stri…k_operation_failed_title)"
                kotlin.jvm.internal.f0.o(r1, r2)
                int r2 = com.tplink.lib.networktoolsbox.c.r.tools_network_operation_failed_detail
                java.lang.String r2 = r13.getString(r2)
                java.lang.String r3 = "context.getString(R.stri…_operation_failed_detail)"
                kotlin.jvm.internal.f0.o(r2, r3)
                int r3 = com.tplink.lib.networktoolsbox.c.r.tools_common_ok
                java.lang.String r3 = r13.getString(r3)
                java.lang.String r4 = "context.getString(R.string.tools_common_ok)"
                kotlin.jvm.internal.f0.o(r3, r4)
                int r4 = com.tplink.lib.networktoolsbox.c.r.tools_common_cancel
                java.lang.String r0 = r13.getString(r4)
                kotlin.jvm.internal.f0.o(r0, r6)
                r7 = r0
                r4 = r2
                r6 = r3
                r9 = r8
                r3 = r1
                goto L_0x0126
            L_0x0053:
                int r1 = com.tplink.lib.networktoolsbox.c.r.tools_stop_wifi_interference_test
                java.lang.String r1 = r13.getString(r1)
                java.lang.String r2 = "context.getString(R.stri…p_wifi_interference_test)"
                goto L_0x0088
            L_0x005c:
                int r1 = com.tplink.lib.networktoolsbox.c.r.tools_port_checker_quit
                java.lang.String r1 = r13.getString(r1)
                java.lang.String r2 = "context.getString(R.stri….tools_port_checker_quit)"
                goto L_0x0088
            L_0x0065:
                int r1 = com.tplink.lib.networktoolsbox.c.r.tools_ping_test_quit
                java.lang.String r1 = r13.getString(r1)
                java.lang.String r2 = "context.getString(R.string.tools_ping_test_quit)"
                goto L_0x0088
            L_0x006e:
                int r1 = com.tplink.lib.networktoolsbox.c.r.tools_network_scanner_camera_quit
                java.lang.String r1 = r13.getString(r1)
                java.lang.String r2 = "context.getString(R.stri…work_scanner_camera_quit)"
                goto L_0x0088
            L_0x0077:
                int r1 = com.tplink.lib.networktoolsbox.c.r.tools_network_scanner_quit
                java.lang.String r1 = r13.getString(r1)
                java.lang.String r2 = "context.getString(R.stri…ols_network_scanner_quit)"
                goto L_0x0088
            L_0x0080:
                int r1 = com.tplink.lib.networktoolsbox.c.r.tools_speed_test_stop_speed_test
                java.lang.String r1 = r13.getString(r1)
                java.lang.String r2 = "context.getString(R.stri…eed_test_stop_speed_test)"
            L_0x0088:
                kotlin.jvm.internal.f0.o(r1, r2)
                int r2 = com.tplink.lib.networktoolsbox.c.r.tools_common_cancel
                java.lang.String r2 = r13.getString(r2)
                kotlin.jvm.internal.f0.o(r2, r6)
                int r3 = com.tplink.lib.networktoolsbox.c.r.tools_common_stop
                java.lang.String r0 = r13.getString(r3)
                kotlin.jvm.internal.f0.o(r0, r4)
                r6 = r0
                r4 = r1
                r3 = r7
                r9 = r8
                r7 = r2
                goto L_0x0126
            L_0x00a4:
                int r1 = com.tplink.lib.networktoolsbox.c.r.tools_error_interfer_error
                java.lang.String r1 = r13.getString(r1)
                java.lang.String r2 = "context.getString(R.stri…ols_error_interfer_error)"
                goto L_0x0112
            L_0x00ae:
                int r1 = com.tplink.lib.networktoolsbox.c.r.tools_common_clear_history_tips
                java.lang.String r1 = r13.getString(r1)
                java.lang.String r2 = "context.getString(R.stri…ommon_clear_history_tips)"
                kotlin.jvm.internal.f0.o(r1, r2)
                int r2 = com.tplink.lib.networktoolsbox.c.r.tools_action_clear
                java.lang.String r2 = r13.getString(r2)
                java.lang.String r3 = "context.getString(R.string.tools_action_clear)"
                kotlin.jvm.internal.f0.o(r2, r3)
                int r3 = com.tplink.lib.networktoolsbox.c.r.tools_common_cancel
                java.lang.String r0 = r13.getString(r3)
                kotlin.jvm.internal.f0.o(r0, r6)
                int r3 = com.tplink.lib.networktoolsbox.c.f.tools_common_tplink_magenta
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                int r4 = com.tplink.lib.networktoolsbox.c.f.tools_common_tplink_teal
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r6 = r2
                r8 = r3
                r9 = r4
                r3 = r7
                r7 = r0
                r4 = r1
                goto L_0x0126
            L_0x00e0:
                int r1 = com.tplink.lib.networktoolsbox.c.r.tools_quite_examine
                java.lang.String r1 = r13.getString(r1)
                java.lang.String r2 = "context.getString(R.string.tools_quite_examine)"
                kotlin.jvm.internal.f0.o(r1, r2)
                int r2 = com.tplink.lib.networktoolsbox.c.r.tools_common_quit
                java.lang.String r2 = r13.getString(r2)
                kotlin.jvm.internal.f0.o(r2, r3)
                int r3 = com.tplink.lib.networktoolsbox.c.r.tools_common_cancel
                java.lang.String r0 = r13.getString(r3)
                kotlin.jvm.internal.f0.o(r0, r6)
                r4 = r1
                r6 = r2
                r3 = r7
                r9 = r8
                r7 = r0
                goto L_0x0126
            L_0x0103:
                int r1 = com.tplink.lib.networktoolsbox.c.r.tools_require_sdk_23
                java.lang.String r1 = r13.getString(r1)
                goto L_0x0112
            L_0x010a:
                int r1 = com.tplink.lib.networktoolsbox.c.r.tools_feature_require_sdk_21
                java.lang.String r1 = r13.getString(r1)
                java.lang.String r2 = "context.getString(R.stri…s_feature_require_sdk_21)"
            L_0x0112:
                kotlin.jvm.internal.f0.o(r1, r2)
                int r2 = com.tplink.lib.networktoolsbox.c.r.tools_common_quit
                java.lang.String r0 = r13.getString(r2)
                kotlin.jvm.internal.f0.o(r0, r3)
                r6 = r0
                r4 = r1
                r3 = r7
                goto L_0x0125
            L_0x0122:
                r3 = r7
                r4 = r3
                r6 = r4
            L_0x0125:
                r9 = r8
            L_0x0126:
                com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg r0 = new com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg
                r2 = r0
                r5 = r14
                r10 = r15
                r11 = r16
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg.a.a(android.content.Context, com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode, gm.a, gm.a):com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg");
        }
    }

    public TpToolsErrMsg(@Nullable String str, @Nullable String str2, @NotNull TpToolsErrorCode tpToolsErrorCode, @Nullable String str3, @Nullable String str4, @Nullable @ColorRes Integer num, @Nullable @ColorRes Integer num2, @Nullable gm.a<d1> aVar, @Nullable gm.a<d1> aVar2) {
        f0.p(tpToolsErrorCode, e.f17505f);
        this.title = str;
        this.errMsg = str2;
        this.code = tpToolsErrorCode;
        this.positiveStr = str3;
        this.negtiveStr = str4;
        this.posBtnColor = num;
        this.negBtnColor = num2;
        this.positiveAction = aVar;
        this.negtiveAction = aVar2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TpToolsErrMsg(java.lang.String r14, java.lang.String r15, com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r16, java.lang.String r17, java.lang.String r18, java.lang.Integer r19, java.lang.Integer r20, gm.a r21, gm.a r22, int r23, kotlin.jvm.internal.u r24) {
        /*
            r13 = this;
            r0 = r23
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r4 = r2
            goto L_0x000a
        L_0x0009:
            r4 = r14
        L_0x000a:
            r1 = r0 & 2
            if (r1 == 0) goto L_0x0010
            r5 = r2
            goto L_0x0011
        L_0x0010:
            r5 = r15
        L_0x0011:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x0017
            r7 = r2
            goto L_0x0019
        L_0x0017:
            r7 = r17
        L_0x0019:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x001f
            r8 = r2
            goto L_0x0021
        L_0x001f:
            r8 = r18
        L_0x0021:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0027
            r9 = r2
            goto L_0x0029
        L_0x0027:
            r9 = r19
        L_0x0029:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x002f
            r10 = r2
            goto L_0x0031
        L_0x002f:
            r10 = r20
        L_0x0031:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x0037
            r11 = r2
            goto L_0x0039
        L_0x0037:
            r11 = r21
        L_0x0039:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x003f
            r12 = r2
            goto L_0x0041
        L_0x003f:
            r12 = r22
        L_0x0041:
            r3 = r13
            r6 = r16
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg.<init>(java.lang.String, java.lang.String, com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, gm.a, gm.a, int, kotlin.jvm.internal.u):void");
    }

    @NotNull
    public final TpToolsErrorCode getCode() {
        return this.code;
    }

    @Nullable
    public final String getErrMsg() {
        return this.errMsg;
    }

    @Nullable
    public final Integer getNegBtnColor() {
        return this.negBtnColor;
    }

    @Nullable
    public final gm.a<d1> getNegtiveAction() {
        return this.negtiveAction;
    }

    @Nullable
    public final String getNegtiveStr() {
        return this.negtiveStr;
    }

    @Nullable
    public final Integer getPosBtnColor() {
        return this.posBtnColor;
    }

    @Nullable
    public final gm.a<d1> getPositiveAction() {
        return this.positiveAction;
    }

    @Nullable
    public final String getPositiveStr() {
        return this.positiveStr;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }
}
