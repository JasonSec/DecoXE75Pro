package com.tplink.tpresourceupdate;

import com.tplink.tpresourceupdate.enums.ImageFolderType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0018\b\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b-\u0010.J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0005\u0010\u0004J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0004J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\t\u0010\t\u001a\u00020\u0007HÆ\u0003J\t\u0010\u000b\u001a\u00020\nHÆ\u0003JR\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0014\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0004\"\u0004\b\u001b\u0010\u001cR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001d\u0010\u0004\"\u0004\b\u001e\u0010\u001cR$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001f\u0010\u0004\"\u0004\b \u0010\u001cR\"\u0010\u000f\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0010\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%R\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/tplink/tpresourceupdate/d;", "", "", "a", "()Ljava/lang/Integer;", "b", "c", "", "d", "e", "Lcom/tplink/tpresourceupdate/enums/ImageFolderType;", "f", "defaultPlaceholder", "errorPlaceholder", "loadingPlaceholder", "resourcePackageName", "imageName", "imageFolderType", "g", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/tplink/tpresourceupdate/enums/ImageFolderType;)Lcom/tplink/tpresourceupdate/d;", "toString", "hashCode", "other", "", "equals", "Ljava/lang/Integer;", "i", "o", "(Ljava/lang/Integer;)V", "j", "p", "m", "s", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "t", "(Ljava/lang/String;)V", "l", "r", "Lcom/tplink/tpresourceupdate/enums/ImageFolderType;", "k", "()Lcom/tplink/tpresourceupdate/enums/ImageFolderType;", "q", "(Lcom/tplink/tpresourceupdate/enums/ImageFolderType;)V", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/tplink/tpresourceupdate/enums/ImageFolderType;)V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class d {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Integer f79990a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Integer f79991b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Integer f79992c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private String f79993d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private String f79994e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private ImageFolderType f79995f;

    public d(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @NotNull String str, @NotNull String str2, @NotNull ImageFolderType imageFolderType) {
        f0.p(str, b.F);
        f0.p(str2, "imageName");
        f0.p(imageFolderType, "imageFolderType");
        this.f79990a = num;
        this.f79991b = num2;
        this.f79992c = num3;
        this.f79993d = str;
        this.f79994e = str2;
        this.f79995f = imageFolderType;
    }

    public static /* synthetic */ d h(d dVar, Integer num, Integer num2, Integer num3, String str, String str2, ImageFolderType imageFolderType, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = dVar.f79990a;
        }
        if ((i10 & 2) != 0) {
            num2 = dVar.f79991b;
        }
        Integer num4 = num2;
        if ((i10 & 4) != 0) {
            num3 = dVar.f79992c;
        }
        Integer num5 = num3;
        if ((i10 & 8) != 0) {
            str = dVar.f79993d;
        }
        String str3 = str;
        if ((i10 & 16) != 0) {
            str2 = dVar.f79994e;
        }
        String str4 = str2;
        if ((i10 & 32) != 0) {
            imageFolderType = dVar.f79995f;
        }
        return dVar.g(num, num4, num5, str3, str4, imageFolderType);
    }

    @Nullable
    public final Integer a() {
        return this.f79990a;
    }

    @Nullable
    public final Integer b() {
        return this.f79991b;
    }

    @Nullable
    public final Integer c() {
        return this.f79992c;
    }

    @NotNull
    public final String d() {
        return this.f79993d;
    }

    @NotNull
    public final String e() {
        return this.f79994e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return f0.g(this.f79990a, dVar.f79990a) && f0.g(this.f79991b, dVar.f79991b) && f0.g(this.f79992c, dVar.f79992c) && f0.g(this.f79993d, dVar.f79993d) && f0.g(this.f79994e, dVar.f79994e) && this.f79995f == dVar.f79995f;
    }

    @NotNull
    public final ImageFolderType f() {
        return this.f79995f;
    }

    @NotNull
    public final d g(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @NotNull String str, @NotNull String str2, @NotNull ImageFolderType imageFolderType) {
        f0.p(str, b.F);
        f0.p(str2, "imageName");
        f0.p(imageFolderType, "imageFolderType");
        return new d(num, num2, num3, str, str2, imageFolderType);
    }

    public int hashCode() {
        Integer num = this.f79990a;
        int i10 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f79991b;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f79992c;
        if (num3 != null) {
            i10 = num3.hashCode();
        }
        return ((((((hashCode2 + i10) * 31) + this.f79993d.hashCode()) * 31) + this.f79994e.hashCode()) * 31) + this.f79995f.hashCode();
    }

    @Nullable
    public final Integer i() {
        return this.f79990a;
    }

    @Nullable
    public final Integer j() {
        return this.f79991b;
    }

    @NotNull
    public final ImageFolderType k() {
        return this.f79995f;
    }

    @NotNull
    public final String l() {
        return this.f79994e;
    }

    @Nullable
    public final Integer m() {
        return this.f79992c;
    }

    @NotNull
    public final String n() {
        return this.f79993d;
    }

    public final void o(@Nullable Integer num) {
        this.f79990a = num;
    }

    public final void p(@Nullable Integer num) {
        this.f79991b = num;
    }

    public final void q(@NotNull ImageFolderType imageFolderType) {
        f0.p(imageFolderType, "<set-?>");
        this.f79995f = imageFolderType;
    }

    public final void r(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f79994e = str;
    }

    public final void s(@Nullable Integer num) {
        this.f79992c = num;
    }

    public final void t(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f79993d = str;
    }

    @NotNull
    public String toString() {
        return "ResUpdateOptions(defaultPlaceholder=" + this.f79990a + ", errorPlaceholder=" + this.f79991b + ", loadingPlaceholder=" + this.f79992c + ", resourcePackageName=" + this.f79993d + ", imageName=" + this.f79994e + ", imageFolderType=" + this.f79995f + ')';
    }
}
