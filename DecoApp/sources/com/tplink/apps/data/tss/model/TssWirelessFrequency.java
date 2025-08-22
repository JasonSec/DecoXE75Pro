package com.tplink.apps.data.tss.model;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\b\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/tplink/apps/data/tss/model/TssWirelessFrequency;", "", "", "frequency", "Ljava/lang/String;", "getFrequency", "()Ljava/lang/String;", "", "value", "I", "getValue", "()I", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "Companion", "a", "TSS_WIRELESS_FREQ_DEFAULT", "TSS_WIRELESS_FREQ_2G", "TSS_WIRELESS_FREQ_5G", "TSS_WIRELESS_FREQ_6G", "TSS_WIRELESS_FREQ_BLUETOOTH", "TSS_WIRELESS_FREQ_SUB1G", "tss_release"}, k = 1, mv = {1, 7, 1})
public enum TssWirelessFrequency {
    TSS_WIRELESS_FREQ_DEFAULT("", 0),
    TSS_WIRELESS_FREQ_2G("2.4G", 1),
    TSS_WIRELESS_FREQ_5G("5G", 2),
    TSS_WIRELESS_FREQ_6G("6G", 4),
    TSS_WIRELESS_FREQ_BLUETOOTH("Bluetooth", 8),
    TSS_WIRELESS_FREQ_SUB1G("Sub-1G", 16);
    
    @NotNull
    public static final a Companion = null;
    @NotNull
    private final String frequency;
    private final int value;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/data/tss/model/TssWirelessFrequency$a;", "", "", "value", "Lcom/tplink/apps/data/tss/model/TssWirelessFrequency;", "a", "", "frequency", "b", "<init>", "()V", "tss_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final TssWirelessFrequency a(int i10) {
            TssWirelessFrequency tssWirelessFrequency;
            TssWirelessFrequency[] values = TssWirelessFrequency.values();
            int length = values.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    tssWirelessFrequency = null;
                    break;
                }
                tssWirelessFrequency = values[i11];
                if (tssWirelessFrequency.getValue() == i10) {
                    break;
                }
                i11++;
            }
            return tssWirelessFrequency == null ? TssWirelessFrequency.TSS_WIRELESS_FREQ_DEFAULT : tssWirelessFrequency;
        }

        @JvmStatic
        @NotNull
        public final TssWirelessFrequency b(@NotNull String str) {
            TssWirelessFrequency tssWirelessFrequency;
            f0.p(str, "frequency");
            TssWirelessFrequency[] values = TssWirelessFrequency.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    tssWirelessFrequency = null;
                    break;
                }
                tssWirelessFrequency = values[i10];
                if (f0.g(tssWirelessFrequency.getFrequency(), str)) {
                    break;
                }
                i10++;
            }
            return tssWirelessFrequency == null ? TssWirelessFrequency.TSS_WIRELESS_FREQ_DEFAULT : tssWirelessFrequency;
        }
    }

    static {
        Companion = new a((u) null);
    }

    private TssWirelessFrequency(String str, int i10) {
        this.frequency = str;
        this.value = i10;
    }

    @JvmStatic
    @NotNull
    public static final TssWirelessFrequency find(int i10) {
        return Companion.a(i10);
    }

    @JvmStatic
    @NotNull
    public static final TssWirelessFrequency find(@NotNull String str) {
        return Companion.b(str);
    }

    @NotNull
    public final String getFrequency() {
        return this.frequency;
    }

    public final int getValue() {
        return this.value;
    }
}
