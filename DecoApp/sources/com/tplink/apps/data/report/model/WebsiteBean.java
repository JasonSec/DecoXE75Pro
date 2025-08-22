package com.tplink.apps.data.report.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B-\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0002\u0010\tJ\u0011\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0000H\u0002J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/data/report/model/WebsiteBean;", "Ljava/io/Serializable;", "", "url", "", "count", "", "spendTime", "flow", "(Ljava/lang/String;III)V", "getCount", "()I", "getFlow", "getSpendTime", "getUrl", "()Ljava/lang/String;", "compareTo", "other", "component1", "component2", "component3", "component4", "copy", "equals", "", "", "hashCode", "toString", "report_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class WebsiteBean implements Serializable, Comparable<WebsiteBean> {
    private final int count;
    private final int flow;
    private final int spendTime;
    @Nullable
    private final String url;

    @JvmOverloads
    public WebsiteBean(@Nullable String str, int i10) {
        this(str, i10, 0, 0, 12, (u) null);
    }

    @JvmOverloads
    public WebsiteBean(@Nullable String str, int i10, int i11) {
        this(str, i10, i11, 0, 8, (u) null);
    }

    @JvmOverloads
    public WebsiteBean(@Nullable String str, int i10, int i11, int i12) {
        this.url = str;
        this.count = i10;
        this.spendTime = i11;
        this.flow = i12;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WebsiteBean(String str, int i10, int i11, int i12, int i13, u uVar) {
        this(str, i10, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    public static /* synthetic */ WebsiteBean copy$default(WebsiteBean websiteBean, String str, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = websiteBean.url;
        }
        if ((i13 & 2) != 0) {
            i10 = websiteBean.count;
        }
        if ((i13 & 4) != 0) {
            i11 = websiteBean.spendTime;
        }
        if ((i13 & 8) != 0) {
            i12 = websiteBean.flow;
        }
        return websiteBean.copy(str, i10, i11, i12);
    }

    public int compareTo(@NotNull WebsiteBean websiteBean) {
        f0.p(websiteBean, "other");
        int i10 = this.count;
        int i11 = websiteBean.count;
        if (i10 > i11) {
            return -1;
        }
        if (i10 >= i11) {
            int i12 = this.spendTime;
            int i13 = websiteBean.spendTime;
            if (i12 > i13) {
                return -1;
            }
            if (i12 >= i13) {
                return Integer.compare(websiteBean.flow, this.flow);
            }
        }
        return 1;
    }

    @Nullable
    public final String component1() {
        return this.url;
    }

    public final int component2() {
        return this.count;
    }

    public final int component3() {
        return this.spendTime;
    }

    public final int component4() {
        return this.flow;
    }

    @NotNull
    public final WebsiteBean copy(@Nullable String str, int i10, int i11, int i12) {
        return new WebsiteBean(str, i10, i11, i12);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebsiteBean)) {
            return false;
        }
        WebsiteBean websiteBean = (WebsiteBean) obj;
        return f0.g(this.url, websiteBean.url) && this.count == websiteBean.count && this.spendTime == websiteBean.spendTime && this.flow == websiteBean.flow;
    }

    public final int getCount() {
        return this.count;
    }

    public final int getFlow() {
        return this.flow;
    }

    public final int getSpendTime() {
        return this.spendTime;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.url;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + Integer.hashCode(this.spendTime)) * 31) + Integer.hashCode(this.flow);
    }

    @NotNull
    public String toString() {
        return "WebsiteBean(url=" + this.url + ", count=" + this.count + ", spendTime=" + this.spendTime + ", flow=" + this.flow + ')';
    }
}
