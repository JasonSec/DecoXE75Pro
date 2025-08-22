package com.tplink.apps.data.internet.wan.model;

import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003B\u0000¨\u0006\u0004"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/InternetConnectionErrorCode;", "", "Companion", "a", "internet_release"}, k = 1, mv = {1, 7, 1})
@Retention(AnnotationRetention.SOURCE)
@java.lang.annotation.Retention(RetentionPolicy.SOURCE)
public @interface InternetConnectionErrorCode {
    @NotNull
    public static final a Companion = a.f28286a;
    public static final int INTERNET_ADD_MAC_ADDRESS_EXISTED = 7;
    public static final int INTERNET_ADD_PROFILE_COUNT_REACH_MAXIMUM = 4;
    public static final int INTERNET_ADD_PROFILE_NAME_EXISTED = 5;
    public static final int INTERNET_ADD_VLAN_CLOSED = 8;
    public static final int INTERNET_ADD_VLAN_ID_EXISTED = 6;
    public static final int INTERNET_COMMON_FAIL = 1;
    public static final int INTERNET_COMMON_SUCCESS = 0;
    public static final int INTERNET_MODIFY_MAC_ADDRESS_EXISTED = 11;
    public static final int INTERNET_MODIFY_PROFILE_NAME_EXISTED = 9;
    public static final int INTERNET_MODIFY_VLAN_CLOSED = 12;
    public static final int INTERNET_MODIFY_VLAN_ID_EXISTED = 10;
    public static final int INTERNET_PROFILE_USED_FOR_IPTV = 3;
    public static final int INTERNET_PROFILE_USED_FOR_VOIP = 2;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u001e\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004R\u0014\u0010\u001b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001a\u0010\u0004R\u0014\u0010\u001d\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001c\u0010\u0004¨\u0006 "}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/InternetConnectionErrorCode$a;", "", "", "b", "I", "INTERNET_COMMON_SUCCESS", "c", "INTERNET_COMMON_FAIL", "d", "INTERNET_PROFILE_USED_FOR_VOIP", "e", "INTERNET_PROFILE_USED_FOR_IPTV", "f", "INTERNET_ADD_PROFILE_COUNT_REACH_MAXIMUM", "g", "INTERNET_ADD_PROFILE_NAME_EXISTED", "h", "INTERNET_ADD_VLAN_ID_EXISTED", "i", "INTERNET_ADD_MAC_ADDRESS_EXISTED", "j", "INTERNET_ADD_VLAN_CLOSED", "k", "INTERNET_MODIFY_PROFILE_NAME_EXISTED", "l", "INTERNET_MODIFY_VLAN_ID_EXISTED", "m", "INTERNET_MODIFY_MAC_ADDRESS_EXISTED", "n", "INTERNET_MODIFY_VLAN_CLOSED", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f28286a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final int f28287b = 0;

        /* renamed from: c  reason: collision with root package name */
        public static final int f28288c = 1;

        /* renamed from: d  reason: collision with root package name */
        public static final int f28289d = 2;

        /* renamed from: e  reason: collision with root package name */
        public static final int f28290e = 3;

        /* renamed from: f  reason: collision with root package name */
        public static final int f28291f = 4;

        /* renamed from: g  reason: collision with root package name */
        public static final int f28292g = 5;

        /* renamed from: h  reason: collision with root package name */
        public static final int f28293h = 6;

        /* renamed from: i  reason: collision with root package name */
        public static final int f28294i = 7;

        /* renamed from: j  reason: collision with root package name */
        public static final int f28295j = 8;

        /* renamed from: k  reason: collision with root package name */
        public static final int f28296k = 9;

        /* renamed from: l  reason: collision with root package name */
        public static final int f28297l = 10;

        /* renamed from: m  reason: collision with root package name */
        public static final int f28298m = 11;

        /* renamed from: n  reason: collision with root package name */
        public static final int f28299n = 12;

        private a() {
        }
    }
}
