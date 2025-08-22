package com.tplink.apps.data.internet.wan.model;

import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003B\u0000¨\u0006\u0004"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/ConnectionType;", "", "Companion", "a", "internet_release"}, k = 1, mv = {1, 7, 1})
@Retention(AnnotationRetention.SOURCE)
@java.lang.annotation.Retention(RetentionPolicy.SOURCE)
public @interface ConnectionType {
    @NotNull
    public static final String BRIDGE = "bridge";
    @NotNull
    public static final a Companion = a.f28255a;
    @NotNull
    public static final String DS_LITE = "dslite";
    @NotNull
    public static final String DYNAMIC_IPV4 = "dynamic_ip";
    @NotNull
    public static final String DYNAMIC_IPV6 = "dynamic_ipv6";
    @NotNull
    public static final String IPOA = "ipoa";
    @NotNull
    public static final String IPV6TOIPV4 = "6to4";
    @NotNull
    public static final String L2TP = "l2tp";
    @NotNull
    public static final String OCN = "ocn";
    @NotNull
    public static final String PPPOA = "pppoa";
    @NotNull
    public static final String PPPOE_V4 = "pppoe";
    @NotNull
    public static final String PPPOE_V6 = "pppoev6";
    @NotNull
    public static final String PPTP = "pptp";
    @NotNull
    public static final String STATIC_IP = "static_ip";
    @NotNull
    public static final String UNKNOWN = "unknown";
    @NotNull
    public static final String V6_PLUS = "v6_plus";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\"\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004R\u0014\u0010\u001b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001a\u0010\u0004R\u0014\u0010\u001d\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001c\u0010\u0004R\u0014\u0010\u001f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001e\u0010\u0004R\u0014\u0010!\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b \u0010\u0004¨\u0006$"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/ConnectionType$a;", "", "", "b", "Ljava/lang/String;", "DYNAMIC_IPV4", "c", "STATIC_IP", "d", "PPPOE_V4", "e", "DYNAMIC_IPV6", "f", "PPPOE_V6", "g", "IPV6TOIPV4", "h", "BRIDGE", "i", "L2TP", "j", "PPTP", "k", "DS_LITE", "l", "V6_PLUS", "m", "OCN", "n", "PPPOA", "o", "IPOA", "p", "UNKNOWN", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f28255a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f28256b = "dynamic_ip";
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final String f28257c = "static_ip";
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final String f28258d = "pppoe";
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final String f28259e = "dynamic_ipv6";
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        public static final String f28260f = "pppoev6";
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        public static final String f28261g = "6to4";
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        public static final String f28262h = "bridge";
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        public static final String f28263i = "l2tp";
        @NotNull

        /* renamed from: j  reason: collision with root package name */
        public static final String f28264j = "pptp";
        @NotNull

        /* renamed from: k  reason: collision with root package name */
        public static final String f28265k = "dslite";
        @NotNull

        /* renamed from: l  reason: collision with root package name */
        public static final String f28266l = "v6_plus";
        @NotNull

        /* renamed from: m  reason: collision with root package name */
        public static final String f28267m = "ocn";
        @NotNull

        /* renamed from: n  reason: collision with root package name */
        public static final String f28268n = "pppoa";
        @NotNull

        /* renamed from: o  reason: collision with root package name */
        public static final String f28269o = "ipoa";
        @NotNull

        /* renamed from: p  reason: collision with root package name */
        public static final String f28270p = "unknown";

        private a() {
        }
    }
}
