package com.tplink.apps.data.tss.model;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0013\b\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/data/tss/model/TssSystemMode;", "", "", "systemMode", "Ljava/lang/String;", "getSystemMode", "()Ljava/lang/String;", "", "value", "I", "getValue", "()I", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "Companion", "a", "TSS_SYS_MODE_DEFAULT", "TSS_SYS_MODE_GW", "TSS_SYS_MODE_AP", "TSS_SYS_MODE_RE", "TSS_SYS_MODE_STA", "TSS_SYS_MODE_WISP", "TSS_SYS_MODE_IOT", "TSS_SYS_MODE_MODEM_GW", "TSS_SYS_MODE_DSL_GW", "TSS_SYS_MODE_PON_GW", "tss_release"}, k = 1, mv = {1, 7, 1})
public enum TssSystemMode {
    TSS_SYS_MODE_DEFAULT("", 0),
    TSS_SYS_MODE_GW("Gateway", 1),
    TSS_SYS_MODE_AP("Access Point", 2),
    TSS_SYS_MODE_RE("RE", 4),
    TSS_SYS_MODE_STA("Station", 8),
    TSS_SYS_MODE_WISP("WISP", 16),
    TSS_SYS_MODE_IOT("IoT", 32),
    TSS_SYS_MODE_MODEM_GW("Modem Gateway", 64),
    TSS_SYS_MODE_DSL_GW("DSL Gateway", 128),
    TSS_SYS_MODE_PON_GW("PON Gateway", 256);
    
    @NotNull
    public static final a Companion = null;
    @NotNull
    private final String systemMode;
    private final int value;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/data/tss/model/TssSystemMode$a;", "", "", "value", "Lcom/tplink/apps/data/tss/model/TssSystemMode;", "a", "", "systemMode", "b", "<init>", "()V", "tss_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final TssSystemMode a(int i10) {
            TssSystemMode tssSystemMode;
            TssSystemMode[] values = TssSystemMode.values();
            int length = values.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    tssSystemMode = null;
                    break;
                }
                tssSystemMode = values[i11];
                if (tssSystemMode.getValue() == i10) {
                    break;
                }
                i11++;
            }
            return tssSystemMode == null ? TssSystemMode.TSS_SYS_MODE_DEFAULT : tssSystemMode;
        }

        @JvmStatic
        @NotNull
        public final TssSystemMode b(@NotNull String str) {
            TssSystemMode tssSystemMode;
            f0.p(str, "systemMode");
            TssSystemMode[] values = TssSystemMode.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    tssSystemMode = null;
                    break;
                }
                tssSystemMode = values[i10];
                if (f0.g(tssSystemMode.getSystemMode(), str)) {
                    break;
                }
                i10++;
            }
            return tssSystemMode == null ? TssSystemMode.TSS_SYS_MODE_DEFAULT : tssSystemMode;
        }
    }

    static {
        Companion = new a((u) null);
    }

    private TssSystemMode(String str, int i10) {
        this.systemMode = str;
        this.value = i10;
    }

    @JvmStatic
    @NotNull
    public static final TssSystemMode find(int i10) {
        return Companion.a(i10);
    }

    @JvmStatic
    @NotNull
    public static final TssSystemMode find(@NotNull String str) {
        return Companion.b(str);
    }

    @NotNull
    public final String getSystemMode() {
        return this.systemMode;
    }

    public final int getValue() {
        return this.value;
    }
}
