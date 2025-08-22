package com.tplink.apps.data.internet.wan.model;

import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003B\u0000¨\u0006\u0004"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/WanAssignedType;", "", "Companion", "a", "internet_release"}, k = 1, mv = {1, 7, 1})
@Retention(AnnotationRetention.SOURCE)
@java.lang.annotation.Retention(RetentionPolicy.SOURCE)
public @interface WanAssignedType {
    @NotNull
    public static final a Companion = a.f28311a;
    @NotNull
    public static final String DHCPV6 = "dhcpv6";
    @NotNull
    public static final String ND_PROXY = "nd_proxy";
    @NotNull
    public static final String RDNSS = "rdnss";
    @NotNull
    public static final String SLAAC = "slaac";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/WanAssignedType$a;", "", "", "b", "Ljava/lang/String;", "ND_PROXY", "c", "SLAAC", "d", "DHCPV6", "e", "RDNSS", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f28311a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f28312b = "nd_proxy";
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final String f28313c = "slaac";
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final String f28314d = "dhcpv6";
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final String f28315e = "rdnss";

        private a() {
        }
    }
}
