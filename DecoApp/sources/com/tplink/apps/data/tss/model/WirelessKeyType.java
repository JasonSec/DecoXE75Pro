package com.tplink.apps.data.tss.model;

import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003B\u0000¨\u0006\u0004"}, d2 = {"Lcom/tplink/apps/data/tss/model/WirelessKeyType;", "", "Companion", "a", "tss_release"}, k = 1, mv = {1, 7, 1})
@Retention(AnnotationRetention.SOURCE)
@java.lang.annotation.Retention(RetentionPolicy.SOURCE)
public @interface WirelessKeyType {
    @NotNull
    public static final a Companion = a.f29351a;
    @NotNull
    public static final String OPEN = "Open";
    @NotNull
    public static final String OWE = "OWE";
    @NotNull
    public static final String WEP = "WEP";
    @NotNull
    public static final String WPA2_PSK = "WPA2PSK";
    @NotNull
    public static final String WPA3_SAE = "WPA3ASE";
    @NotNull
    public static final String WPA_PSK = "WPAPSK";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004¨\u0006\u0012"}, d2 = {"Lcom/tplink/apps/data/tss/model/WirelessKeyType$a;", "", "", "b", "Ljava/lang/String;", "OPEN", "c", "WEP", "d", "WPA_PSK", "e", "WPA2_PSK", "f", "WPA3_SAE", "g", "OWE", "<init>", "()V", "tss_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f29351a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f29352b = "Open";
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final String f29353c = "WEP";
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final String f29354d = "WPAPSK";
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final String f29355e = "WPA2PSK";
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        public static final String f29356f = "WPA3ASE";
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        public static final String f29357g = "OWE";

        private a() {
        }
    }
}
