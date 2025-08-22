package com.tplink.apps.data.voip.model;

import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J!\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\u0004HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/data/voip/model/a;", "", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "a", "", "b", "profile", "type", "c", "toString", "", "hashCode", "other", "", "equals", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "e", "()Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "g", "(Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;)V", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "h", "(Ljava/lang/String;)V", "<init>", "(Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;Ljava/lang/String;)V", "voip_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private InternetMultiWanProfile f29456a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f29457b;

    public a() {
        this((InternetMultiWanProfile) null, (String) null, 3, (u) null);
    }

    public a(@Nullable InternetMultiWanProfile internetMultiWanProfile, @Nullable String str) {
        this.f29456a = internetMultiWanProfile;
        this.f29457b = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(InternetMultiWanProfile internetMultiWanProfile, String str, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : internetMultiWanProfile, (i10 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ a d(a aVar, InternetMultiWanProfile internetMultiWanProfile, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            internetMultiWanProfile = aVar.f29456a;
        }
        if ((i10 & 2) != 0) {
            str = aVar.f29457b;
        }
        return aVar.c(internetMultiWanProfile, str);
    }

    @Nullable
    public final InternetMultiWanProfile a() {
        return this.f29456a;
    }

    @Nullable
    public final String b() {
        return this.f29457b;
    }

    @NotNull
    public final a c(@Nullable InternetMultiWanProfile internetMultiWanProfile, @Nullable String str) {
        return new a(internetMultiWanProfile, str);
    }

    @Nullable
    public final InternetMultiWanProfile e() {
        return this.f29456a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f29456a, aVar.f29456a) && f0.g(this.f29457b, aVar.f29457b);
    }

    @Nullable
    public final String f() {
        return this.f29457b;
    }

    public final void g(@Nullable InternetMultiWanProfile internetMultiWanProfile) {
        this.f29456a = internetMultiWanProfile;
    }

    public final void h(@Nullable String str) {
        this.f29457b = str;
    }

    public int hashCode() {
        InternetMultiWanProfile internetMultiWanProfile = this.f29456a;
        int i10 = 0;
        int hashCode = (internetMultiWanProfile == null ? 0 : internetMultiWanProfile.hashCode()) * 31;
        String str = this.f29457b;
        if (str != null) {
            i10 = str.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "VoIPProfileBean(profile=" + this.f29456a + ", type=" + this.f29457b + ')';
    }
}
