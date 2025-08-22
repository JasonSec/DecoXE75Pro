package com.tplink.tpresourceupdate.resourceload;

import kotlin.Metadata;
import kotlin.jvm.internal.u;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/tplink/tpresourceupdate/resourceload/c;", "", "<init>", "()V", "a", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f80086a = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final Regex f80087b = new Regex("([a-z]{2})(?:_([A-Z]{2}))?(?:_#?([A-Z][a-z]{3}))?");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final Regex f80088c = new Regex("-([a-z]{2})(?=-|\\z)");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final Regex f80089d = new Regex("r([A-Z]{2})");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final Regex f80090e = new Regex("mcc(\\d{3})");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final Regex f80091f = new Regex("mnc(\\d{2,3})");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final Regex f80092g = new Regex("sw(\\d+)dp");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final Regex f80093h = new Regex("w(\\d+)dp");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final Regex f80094i = new Regex("h(\\d+)dp");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final Regex f80095j = new Regex("v(\\d+)");

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006¨\u0006\u0019"}, d2 = {"Lcom/tplink/tpresourceupdate/resourceload/c$a;", "", "Lkotlin/text/Regex;", "REGEX_LOCALE", "Lkotlin/text/Regex;", "d", "()Lkotlin/text/Regex;", "REGEX_LANGUAGE", "c", "REGEX_REGION", "h", "REGEX_MCC", "e", "REGEX_MNC", "f", "REGEX_SMALLEST_WIDTH", "i", "REGEX_AVAILABLE_WIDTH", "b", "REGEX_AVAILABLE_HEIGHT", "a", "REGEX_PLATFORM_VERSION", "g", "<init>", "()V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final Regex a() {
            return c.f80094i;
        }

        @NotNull
        public final Regex b() {
            return c.f80093h;
        }

        @NotNull
        public final Regex c() {
            return c.f80088c;
        }

        @NotNull
        public final Regex d() {
            return c.f80087b;
        }

        @NotNull
        public final Regex e() {
            return c.f80090e;
        }

        @NotNull
        public final Regex f() {
            return c.f80091f;
        }

        @NotNull
        public final Regex g() {
            return c.f80095j;
        }

        @NotNull
        public final Regex h() {
            return c.f80089d;
        }

        @NotNull
        public final Regex i() {
            return c.f80092g;
        }
    }
}
