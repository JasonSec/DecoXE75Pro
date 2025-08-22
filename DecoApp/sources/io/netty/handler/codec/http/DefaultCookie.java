package io.netty.handler.codec.http;

import io.netty.util.internal.ObjectUtil;
import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;

@Deprecated
public class DefaultCookie extends io.netty.handler.codec.http.cookie.DefaultCookie implements Cookie {
    private String comment;
    private String commentUrl;
    private boolean discard;
    private Set<Integer> ports;
    private Set<Integer> unmodifiablePorts;
    private int version;

    public DefaultCookie(String str, String str2) {
        super(str, str2);
        Set<Integer> emptySet = Collections.emptySet();
        this.ports = emptySet;
        this.unmodifiablePorts = emptySet;
    }

    @Deprecated
    public String comment() {
        return this.comment;
    }

    @Deprecated
    public String commentUrl() {
        return this.commentUrl;
    }

    @Deprecated
    public String getComment() {
        return comment();
    }

    @Deprecated
    public String getCommentUrl() {
        return commentUrl();
    }

    @Deprecated
    public String getDomain() {
        return domain();
    }

    @Deprecated
    public long getMaxAge() {
        return maxAge();
    }

    @Deprecated
    public String getName() {
        return name();
    }

    @Deprecated
    public String getPath() {
        return path();
    }

    @Deprecated
    public Set<Integer> getPorts() {
        return ports();
    }

    @Deprecated
    public String getValue() {
        return value();
    }

    @Deprecated
    public int getVersion() {
        return version();
    }

    @Deprecated
    public boolean isDiscard() {
        return this.discard;
    }

    @Deprecated
    public Set<Integer> ports() {
        if (this.unmodifiablePorts == null) {
            this.unmodifiablePorts = Collections.unmodifiableSet(this.ports);
        }
        return this.unmodifiablePorts;
    }

    @Deprecated
    public void setComment(String str) {
        this.comment = validateValue("comment", str);
    }

    @Deprecated
    public void setCommentUrl(String str) {
        this.commentUrl = validateValue("commentUrl", str);
    }

    @Deprecated
    public void setDiscard(boolean z10) {
        this.discard = z10;
    }

    @Deprecated
    public void setPorts(Iterable<Integer> iterable) {
        Set<Integer> set;
        TreeSet treeSet = new TreeSet();
        for (Integer intValue : iterable) {
            int intValue2 = intValue.intValue();
            if (intValue2 <= 0 || intValue2 > 65535) {
                throw new IllegalArgumentException("port out of range: " + intValue2);
            }
            treeSet.add(Integer.valueOf(intValue2));
        }
        if (treeSet.isEmpty()) {
            set = Collections.emptySet();
            this.ports = set;
        } else {
            this.ports = treeSet;
            set = null;
        }
        this.unmodifiablePorts = set;
    }

    @Deprecated
    public void setPorts(int... iArr) {
        Set<Integer> set;
        ObjectUtil.checkNotNull(iArr, "ports");
        int[] iArr2 = (int[]) iArr.clone();
        if (iArr2.length == 0) {
            set = Collections.emptySet();
            this.ports = set;
        } else {
            TreeSet treeSet = new TreeSet();
            for (int i10 : iArr2) {
                if (i10 <= 0 || i10 > 65535) {
                    throw new IllegalArgumentException("port out of range: " + i10);
                }
                treeSet.add(Integer.valueOf(i10));
            }
            this.ports = treeSet;
            set = null;
        }
        this.unmodifiablePorts = set;
    }

    @Deprecated
    public void setVersion(int i10) {
        this.version = i10;
    }

    @Deprecated
    public int version() {
        return this.version;
    }
}
