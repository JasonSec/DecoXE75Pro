package com.tplink.lib.networktoolsbox.common.base;

import com.tplink.lib.networktoolsbox.c;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import kotlin.j0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 \n2\u00020\u0001:\u0003\b\u0011\nB\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0004\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R0\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/base/ClientTypeIconUtils;", "", "", "type", "c", "(Ljava/lang/Integer;)I", "", "", "a", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "d", "(Ljava/util/Map;)V", "clientIconMap", "<init>", "()V", "DeviceScanType", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class ClientTypeIconUtils {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f53952b = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final ClientTypeIconUtils f53953c = b.f53981a.a();
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Map<String, Integer> f53954a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003B\u0000¨\u0006\u0004"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/base/ClientTypeIconUtils$DeviceScanType;", "", "Companion", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    @Retention(AnnotationRetention.SOURCE)
    @java.lang.annotation.Retention(RetentionPolicy.SOURCE)
    public @interface DeviceScanType {
        @NotNull
        public static final String AUDIO_VIDEO = "Audio & Video";
        @NotNull
        public static final String COMPUTER = "Computer";
        @NotNull
        public static final a Companion = a.f53955a;
        @NotNull
        public static final String DOORBELL = "Doorbell";
        @NotNull
        public static final String ENGINEERING = "Engineering";
        @NotNull
        public static final String GAME_CONSOLE = "Game Console";
        @NotNull
        public static final String GENERIC = "Generic";
        @NotNull
        public static final String HOME_OFFICE = "Home & Office";
        @NotNull
        public static final String LAPTOP = "Laptop";
        @NotNull
        public static final String MOBILE = "Mobile";
        @NotNull
        public static final String MP3_PLAYER = "MP3 Player";
        @NotNull
        public static final String NETWORK = "Network";
        @NotNull
        public static final String PRINTER = "Printer";
        @NotNull
        public static final String ROUTER = "Router";
        @NotNull
        public static final String SCANNER = "Scanner";
        @NotNull
        public static final String SCAN_DESKTOP = "Desktop";
        @NotNull
        public static final String SCAN_IP_CAMERA = "IP Camera";
        @NotNull
        public static final String SCAN_LIGHT = "Light";
        @NotNull
        public static final String SCAN_SMART_PLUG = "Smart Plug";
        @NotNull
        public static final String SCAN_WIFI_EXTENDER = "Wi-Fi Extender";
        @NotNull
        public static final String SERVER = "Server";
        @NotNull
        public static final String SMART_FRIDGE = "Smart Fridge";
        @NotNull
        public static final String SMART_HOME = "Smart Home";
        @NotNull
        public static final String SMART_WATCH = "Smart Watch";
        @NotNull
        public static final String TABLET = "Tablet";
        @NotNull
        public static final String TELEVISION = "Television";
        @NotNull
        public static final String THERMOSTAT = "Thermostat";
        @NotNull
        public static final String UNKNOWN = "Unknown";
        @NotNull
        public static final String VOICE_CONTROL = "Voice Control";

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b<\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b<\u0010=R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004R\u0014\u0010\u001b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001a\u0010\u0004R\u0014\u0010\u001d\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001c\u0010\u0004R\u0014\u0010\u001f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001e\u0010\u0004R\u0014\u0010!\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b \u0010\u0004R\u0014\u0010#\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\"\u0010\u0004R\u0014\u0010%\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b$\u0010\u0004R\u0014\u0010'\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b&\u0010\u0004R\u0014\u0010)\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b(\u0010\u0004R\u0014\u0010+\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b*\u0010\u0004R\u0014\u0010-\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b,\u0010\u0004R\u0014\u0010/\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b.\u0010\u0004R\u0014\u00101\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b0\u0010\u0004R\u0014\u00103\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b2\u0010\u0004R\u0014\u00105\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b4\u0010\u0004R\u0014\u00107\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b6\u0010\u0004R\u0014\u00109\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b8\u0010\u0004R\u0014\u0010;\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b:\u0010\u0004¨\u0006>"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/base/ClientTypeIconUtils$DeviceScanType$a;", "", "", "b", "Ljava/lang/String;", "SCAN_IP_CAMERA", "c", "SCAN_SMART_PLUG", "d", "SCAN_LIGHT", "e", "SCAN_WIFI_EXTENDER", "f", "TELEVISION", "g", "GAME_CONSOLE", "h", "COMPUTER", "i", "SCAN_DESKTOP", "j", "SCANNER", "k", "MOBILE", "l", "SMART_WATCH", "m", "VOICE_CONTROL", "n", "THERMOSTAT", "o", "SMART_FRIDGE", "p", "DOORBELL", "q", "UNKNOWN", "r", "AUDIO_VIDEO", "s", "ENGINEERING", "t", "HOME_OFFICE", "u", "NETWORK", "v", "SERVER", "w", "SMART_HOME", "x", "ROUTER", "y", "LAPTOP", "z", "PRINTER", "A", "TABLET", "B", "GENERIC", "C", "MP3_PLAYER", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
        public static final class a {
            @NotNull
            public static final String A = "Tablet";
            @NotNull
            public static final String B = "Generic";
            @NotNull
            public static final String C = "MP3 Player";

            /* renamed from: a  reason: collision with root package name */
            static final /* synthetic */ a f53955a = new a();
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            public static final String f53956b = "IP Camera";
            @NotNull

            /* renamed from: c  reason: collision with root package name */
            public static final String f53957c = "Smart Plug";
            @NotNull

            /* renamed from: d  reason: collision with root package name */
            public static final String f53958d = "Light";
            @NotNull

            /* renamed from: e  reason: collision with root package name */
            public static final String f53959e = "Wi-Fi Extender";
            @NotNull

            /* renamed from: f  reason: collision with root package name */
            public static final String f53960f = "Television";
            @NotNull

            /* renamed from: g  reason: collision with root package name */
            public static final String f53961g = "Game Console";
            @NotNull

            /* renamed from: h  reason: collision with root package name */
            public static final String f53962h = "Computer";
            @NotNull

            /* renamed from: i  reason: collision with root package name */
            public static final String f53963i = "Desktop";
            @NotNull

            /* renamed from: j  reason: collision with root package name */
            public static final String f53964j = "Scanner";
            @NotNull

            /* renamed from: k  reason: collision with root package name */
            public static final String f53965k = "Mobile";
            @NotNull

            /* renamed from: l  reason: collision with root package name */
            public static final String f53966l = "Smart Watch";
            @NotNull

            /* renamed from: m  reason: collision with root package name */
            public static final String f53967m = "Voice Control";
            @NotNull

            /* renamed from: n  reason: collision with root package name */
            public static final String f53968n = "Thermostat";
            @NotNull

            /* renamed from: o  reason: collision with root package name */
            public static final String f53969o = "Smart Fridge";
            @NotNull

            /* renamed from: p  reason: collision with root package name */
            public static final String f53970p = "Doorbell";
            @NotNull

            /* renamed from: q  reason: collision with root package name */
            public static final String f53971q = "Unknown";
            @NotNull

            /* renamed from: r  reason: collision with root package name */
            public static final String f53972r = "Audio & Video";
            @NotNull

            /* renamed from: s  reason: collision with root package name */
            public static final String f53973s = "Engineering";
            @NotNull

            /* renamed from: t  reason: collision with root package name */
            public static final String f53974t = "Home & Office";
            @NotNull

            /* renamed from: u  reason: collision with root package name */
            public static final String f53975u = "Network";
            @NotNull

            /* renamed from: v  reason: collision with root package name */
            public static final String f53976v = "Server";
            @NotNull

            /* renamed from: w  reason: collision with root package name */
            public static final String f53977w = "Smart Home";
            @NotNull

            /* renamed from: x  reason: collision with root package name */
            public static final String f53978x = "Router";
            @NotNull

            /* renamed from: y  reason: collision with root package name */
            public static final String f53979y = "Laptop";
            @NotNull

            /* renamed from: z  reason: collision with root package name */
            public static final String f53980z = "Printer";

            private a() {
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/base/ClientTypeIconUtils$a;", "", "Lcom/tplink/lib/networktoolsbox/common/base/ClientTypeIconUtils;", "instance", "Lcom/tplink/lib/networktoolsbox/common/base/ClientTypeIconUtils;", "a", "()Lcom/tplink/lib/networktoolsbox/common/base/ClientTypeIconUtils;", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final ClientTypeIconUtils a() {
            return ClientTypeIconUtils.f53953c;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/base/ClientTypeIconUtils$b;", "", "Lcom/tplink/lib/networktoolsbox/common/base/ClientTypeIconUtils;", "b", "Lcom/tplink/lib/networktoolsbox/common/base/ClientTypeIconUtils;", "a", "()Lcom/tplink/lib/networktoolsbox/common/base/ClientTypeIconUtils;", "holder", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    private static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final b f53981a = new b();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private static final ClientTypeIconUtils f53982b = new ClientTypeIconUtils((u) null);

        private b() {
        }

        @NotNull
        public final ClientTypeIconUtils a() {
            return f53982b;
        }
    }

    private ClientTypeIconUtils() {
        int i10 = c.h.tools_device_audio_video;
        int i11 = c.h.tools_device_computer;
        this.f53954a = u0.j0(j0.a("Audio & Video", Integer.valueOf(i10)), j0.a("Light", Integer.valueOf(c.h.tools_device_bulb)), j0.a("IP Camera", Integer.valueOf(c.h.tools_device_camera)), j0.a("Doorbell", Integer.valueOf(c.h.tools_device_doorbell)), j0.a("Engineering", Integer.valueOf(c.h.tools_device_engineering)), j0.a("Game Console", Integer.valueOf(c.h.tools_device_game_console)), j0.a("Home & Office", Integer.valueOf(c.h.tools_device_home_office)), j0.a("Laptop", Integer.valueOf(c.h.tools_device_laptop)), j0.a("Mobile", Integer.valueOf(c.h.tools_device_mobile)), j0.a("Network", Integer.valueOf(c.h.tools_device_network)), j0.a("Unknown", Integer.valueOf(c.h.tools_device_other)), j0.a("Computer", Integer.valueOf(i11)), j0.a("Printer", Integer.valueOf(c.h.tools_device_printer)), j0.a("Router", Integer.valueOf(c.h.tools_device_router)), j0.a("Scanner", Integer.valueOf(c.h.tools_device_scanner)), j0.a("Server", Integer.valueOf(c.h.tools_device_server)), j0.a("Smart Fridge", Integer.valueOf(c.h.tools_device_fridge)), j0.a("Smart Home", Integer.valueOf(c.h.tools_device_smart_home)), j0.a("Smart Plug", Integer.valueOf(c.h.tools_device_plug)), j0.a("Smart Watch", Integer.valueOf(c.h.tools_device_smart_watch)), j0.a("Tablet", Integer.valueOf(c.h.tools_device_tablet)), j0.a("Television", Integer.valueOf(c.h.tools_device_television)), j0.a("Thermostat", Integer.valueOf(c.h.tools_device_thermostat)), j0.a("Voice Control", Integer.valueOf(c.h.tools_device_voice_control)), j0.a("Wi-Fi Extender", Integer.valueOf(c.h.tools_device_wifi_extender)), j0.a("Desktop", Integer.valueOf(i11)), j0.a("MP3 Player", Integer.valueOf(i10)));
    }

    public /* synthetic */ ClientTypeIconUtils(u uVar) {
        this();
    }

    @Nullable
    public final Map<String, Integer> b() {
        return this.f53954a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0122, code lost:
        if (r8.intValue() != 31) goto L_0x0126;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x012a, code lost:
        r8 = r8.get(r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int c(@org.jetbrains.annotations.Nullable java.lang.Integer r8) {
        /*
            r7 = this;
            java.lang.String r0 = "Unknown"
            if (r8 != 0) goto L_0x0005
            goto L_0x000d
        L_0x0005:
            int r1 = r8.intValue()
            if (r1 != 0) goto L_0x000d
            goto L_0x0126
        L_0x000d:
            java.lang.String r1 = "Router"
            if (r8 != 0) goto L_0x0012
            goto L_0x001c
        L_0x0012:
            int r2 = r8.intValue()
            r3 = 1
            if (r2 != r3) goto L_0x001c
        L_0x0019:
            r0 = r1
            goto L_0x0126
        L_0x001c:
            if (r8 != 0) goto L_0x001f
            goto L_0x0027
        L_0x001f:
            int r2 = r8.intValue()
            r3 = 2
            if (r2 != r3) goto L_0x0027
            goto L_0x0019
        L_0x0027:
            if (r8 != 0) goto L_0x002a
            goto L_0x0032
        L_0x002a:
            int r2 = r8.intValue()
            r3 = 3
            if (r2 != r3) goto L_0x0032
            goto L_0x0019
        L_0x0032:
            java.lang.String r2 = "Wi-Fi Extender"
            if (r8 != 0) goto L_0x0037
            goto L_0x0042
        L_0x0037:
            int r3 = r8.intValue()
            r4 = 10
            if (r3 != r4) goto L_0x0042
        L_0x003f:
            r0 = r2
            goto L_0x0126
        L_0x0042:
            if (r8 != 0) goto L_0x0045
            goto L_0x004d
        L_0x0045:
            int r3 = r8.intValue()
            r4 = 4
            if (r3 != r4) goto L_0x004d
            goto L_0x0019
        L_0x004d:
            java.lang.String r3 = "IP Camera"
            if (r8 != 0) goto L_0x0052
            goto L_0x005c
        L_0x0052:
            int r4 = r8.intValue()
            r5 = 5
            if (r4 != r5) goto L_0x005c
        L_0x0059:
            r0 = r3
            goto L_0x0126
        L_0x005c:
            if (r8 != 0) goto L_0x005f
            goto L_0x006a
        L_0x005f:
            int r4 = r8.intValue()
            r5 = 6
            if (r4 != r5) goto L_0x006a
            java.lang.String r0 = "Audio & Video"
            goto L_0x0126
        L_0x006a:
            if (r8 != 0) goto L_0x006d
            goto L_0x0076
        L_0x006d:
            int r4 = r8.intValue()
            r5 = 7
            if (r4 != r5) goto L_0x0076
            goto L_0x0126
        L_0x0076:
            if (r8 != 0) goto L_0x0079
            goto L_0x0083
        L_0x0079:
            int r4 = r8.intValue()
            r5 = 8
            if (r4 != r5) goto L_0x0083
            goto L_0x0126
        L_0x0083:
            if (r8 != 0) goto L_0x0086
            goto L_0x0092
        L_0x0086:
            int r4 = r8.intValue()
            r5 = 9
            if (r4 != r5) goto L_0x0092
            java.lang.String r0 = "Mobile"
            goto L_0x0126
        L_0x0092:
            if (r8 != 0) goto L_0x0095
            goto L_0x00a1
        L_0x0095:
            int r4 = r8.intValue()
            r5 = 11
            if (r4 != r5) goto L_0x00a1
            java.lang.String r0 = "Computer"
            goto L_0x0126
        L_0x00a1:
            if (r8 != 0) goto L_0x00a4
            goto L_0x00b0
        L_0x00a4:
            int r4 = r8.intValue()
            r5 = 26
            if (r4 != r5) goto L_0x00b0
            java.lang.String r0 = "Doorbell"
            goto L_0x0126
        L_0x00b0:
            if (r8 != 0) goto L_0x00b3
            goto L_0x00bc
        L_0x00b3:
            int r4 = r8.intValue()
            r5 = 24
            if (r4 != r5) goto L_0x00bc
        L_0x00bb:
            goto L_0x0059
        L_0x00bc:
            java.lang.String r4 = "Smart Plug"
            if (r8 != 0) goto L_0x00c1
            goto L_0x00cc
        L_0x00c1:
            int r5 = r8.intValue()
            r6 = 25
            if (r5 != r6) goto L_0x00cc
        L_0x00c9:
            r0 = r4
            goto L_0x0126
        L_0x00cc:
            if (r8 != 0) goto L_0x00cf
            goto L_0x00d9
        L_0x00cf:
            int r5 = r8.intValue()
            r6 = 23
            if (r5 != r6) goto L_0x00d9
            goto L_0x0019
        L_0x00d9:
            java.lang.String r1 = "Light"
            if (r8 != 0) goto L_0x00de
            goto L_0x00e8
        L_0x00de:
            int r5 = r8.intValue()
            r6 = 22
            if (r5 != r6) goto L_0x00e8
            goto L_0x0019
        L_0x00e8:
            if (r8 != 0) goto L_0x00eb
            goto L_0x00f5
        L_0x00eb:
            int r5 = r8.intValue()
            r6 = 21
            if (r5 != r6) goto L_0x00f5
            goto L_0x003f
        L_0x00f5:
            if (r8 != 0) goto L_0x00f8
            goto L_0x0101
        L_0x00f8:
            int r2 = r8.intValue()
            r5 = 20
            if (r2 != r5) goto L_0x0101
            goto L_0x00c9
        L_0x0101:
            if (r8 != 0) goto L_0x0104
            goto L_0x010d
        L_0x0104:
            int r2 = r8.intValue()
            r5 = 32
            if (r2 != r5) goto L_0x010d
            goto L_0x00bb
        L_0x010d:
            if (r8 != 0) goto L_0x0110
            goto L_0x0119
        L_0x0110:
            int r2 = r8.intValue()
            r3 = 30
            if (r2 != r3) goto L_0x0119
            goto L_0x00c9
        L_0x0119:
            if (r8 != 0) goto L_0x011c
            goto L_0x0126
        L_0x011c:
            int r8 = r8.intValue()
            r2 = 31
            if (r8 != r2) goto L_0x0126
            goto L_0x0019
        L_0x0126:
            java.util.Map<java.lang.String, java.lang.Integer> r8 = r7.f53954a
            if (r8 == 0) goto L_0x0137
            java.lang.Object r8 = r8.get(r0)
            java.lang.Integer r8 = (java.lang.Integer) r8
            if (r8 == 0) goto L_0x0137
            int r8 = r8.intValue()
            goto L_0x0139
        L_0x0137:
            int r8 = com.tplink.lib.networktoolsbox.c.h.tools_device_other
        L_0x0139:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.base.ClientTypeIconUtils.c(java.lang.Integer):int");
    }

    public final void d(@Nullable Map<String, Integer> map) {
        this.f53954a = map;
    }
}
