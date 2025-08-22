package io.netty.handler.codec.redis;

import com.tplink.nbu.bean.kidshield.AgeGroup;
import io.netty.util.AbstractReferenceCounted;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.util.Collections;
import java.util.List;

public class ArrayRedisMessage extends AbstractReferenceCounted implements a {
    public static final ArrayRedisMessage EMPTY_INSTANCE = new ArrayRedisMessage() {
        public boolean release() {
            return false;
        }

        public boolean release(int i10) {
            return false;
        }

        public ArrayRedisMessage retain() {
            return this;
        }

        public ArrayRedisMessage retain(int i10) {
            return this;
        }

        public String toString() {
            return "EmptyArrayRedisMessage";
        }

        public ArrayRedisMessage touch() {
            return this;
        }

        public ArrayRedisMessage touch(Object obj) {
            return this;
        }
    };
    public static final ArrayRedisMessage NULL_INSTANCE = new ArrayRedisMessage() {
        public boolean isNull() {
            return true;
        }

        public boolean release() {
            return false;
        }

        public boolean release(int i10) {
            return false;
        }

        public ArrayRedisMessage retain() {
            return this;
        }

        public ArrayRedisMessage retain(int i10) {
            return this;
        }

        public String toString() {
            return "NullArrayRedisMessage";
        }

        public ArrayRedisMessage touch() {
            return this;
        }

        public ArrayRedisMessage touch(Object obj) {
            return this;
        }
    };
    private final List<a> children;

    private ArrayRedisMessage() {
        this.children = Collections.emptyList();
    }

    public ArrayRedisMessage(List<a> list) {
        this.children = (List) ObjectUtil.checkNotNull(list, AgeGroup.CHILDREN);
    }

    public final List<a> children() {
        return this.children;
    }

    /* access modifiers changed from: protected */
    public void deallocate() {
        for (a release : this.children) {
            ReferenceCountUtil.release(release);
        }
    }

    public boolean isNull() {
        return false;
    }

    public String toString() {
        return StringUtil.simpleClassName((Object) this) + '[' + "children=" + this.children.size() + ']';
    }

    public ArrayRedisMessage touch(Object obj) {
        for (a aVar : this.children) {
            ReferenceCountUtil.touch(aVar);
        }
        return this;
    }
}
