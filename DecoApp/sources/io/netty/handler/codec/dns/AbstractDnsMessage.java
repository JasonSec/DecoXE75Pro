package io.netty.handler.codec.dns;

import io.netty.util.AbstractReferenceCounted;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.ReferenceCounted;
import io.netty.util.ResourceLeakDetector;
import io.netty.util.ResourceLeakDetectorFactory;
import io.netty.util.ResourceLeakTracker;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.z0;

public abstract class AbstractDnsMessage extends AbstractReferenceCounted implements DnsMessage {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int SECTION_COUNT = 4;
    private static final int SECTION_QUESTION = DnsSection.QUESTION.ordinal();
    private static final ResourceLeakDetector<DnsMessage> leakDetector = ResourceLeakDetectorFactory.instance().newResourceLeakDetector(DnsMessage.class);
    private Object additionals;
    private Object answers;
    private Object authorities;

    /* renamed from: id  reason: collision with root package name */
    private short f87881id;
    private final ResourceLeakTracker<DnsMessage> leak;
    private DnsOpCode opCode;
    private Object questions;
    private boolean recursionDesired;

    /* renamed from: z  reason: collision with root package name */
    private byte f87882z;

    protected AbstractDnsMessage(int i10) {
        this(i10, DnsOpCode.QUERY);
    }

    protected AbstractDnsMessage(int i10, DnsOpCode dnsOpCode) {
        this.leak = leakDetector.track(this);
        setId(i10);
        setOpCode(dnsOpCode);
    }

    private void addRecord(int i10, int i11, DnsRecord dnsRecord) {
        ArrayList<DnsRecord> newRecordList;
        checkQuestion(i10, dnsRecord);
        Object sectionAt = sectionAt(i10);
        if (sectionAt == null) {
            if (i11 == 0) {
                setSection(i10, dnsRecord);
                return;
            }
            throw new IndexOutOfBoundsException("index: " + i11 + " (expected: 0)");
        } else if (sectionAt instanceof DnsRecord) {
            if (i11 == 0) {
                newRecordList = newRecordList();
                newRecordList.add(dnsRecord);
                dnsRecord = castRecord(sectionAt);
            } else if (i11 == 1) {
                newRecordList = newRecordList();
                newRecordList.add(castRecord(sectionAt));
            } else {
                throw new IndexOutOfBoundsException("index: " + i11 + " (expected: 0 or 1)");
            }
            newRecordList.add(dnsRecord);
            setSection(i10, newRecordList);
        } else {
            ((List) sectionAt).add(i11, dnsRecord);
        }
    }

    private void addRecord(int i10, DnsRecord dnsRecord) {
        checkQuestion(i10, dnsRecord);
        Object sectionAt = sectionAt(i10);
        if (sectionAt == null) {
            setSection(i10, dnsRecord);
        } else if (sectionAt instanceof DnsRecord) {
            ArrayList<DnsRecord> newRecordList = newRecordList();
            newRecordList.add(castRecord(sectionAt));
            newRecordList.add(dnsRecord);
            setSection(i10, newRecordList);
        } else {
            ((List) sectionAt).add(dnsRecord);
        }
    }

    private static <T extends DnsRecord> T castRecord(Object obj) {
        return (DnsRecord) obj;
    }

    private static DnsRecord checkQuestion(int i10, DnsRecord dnsRecord) {
        if (i10 != SECTION_QUESTION || (ObjectUtil.checkNotNull(dnsRecord, "record") instanceof DnsQuestion)) {
            return dnsRecord;
        }
        throw new IllegalArgumentException("record: " + dnsRecord + " (expected: " + StringUtil.simpleClassName((Class<?>) DnsQuestion.class) + ')');
    }

    private void clear(int i10) {
        Object sectionAt = sectionAt(i10);
        setSection(i10, (Object) null);
        if (sectionAt instanceof ReferenceCounted) {
            ((ReferenceCounted) sectionAt).release();
        } else if (sectionAt instanceof List) {
            List<Object> list = (List) sectionAt;
            if (!list.isEmpty()) {
                for (Object release : list) {
                    ReferenceCountUtil.release(release);
                }
            }
        }
    }

    private int count(int i10) {
        Object sectionAt = sectionAt(i10);
        if (sectionAt == null) {
            return 0;
        }
        if (sectionAt instanceof DnsRecord) {
            return 1;
        }
        return ((List) sectionAt).size();
    }

    private static ArrayList<DnsRecord> newRecordList() {
        return new ArrayList<>(2);
    }

    private <T extends DnsRecord> T recordAt(int i10) {
        Object sectionAt = sectionAt(i10);
        if (sectionAt == null) {
            return null;
        }
        if (sectionAt instanceof DnsRecord) {
            return castRecord(sectionAt);
        }
        List list = (List) sectionAt;
        if (list.isEmpty()) {
            return null;
        }
        return castRecord(list.get(0));
    }

    private <T extends DnsRecord> T recordAt(int i10, int i11) {
        Object sectionAt = sectionAt(i10);
        if (sectionAt == null) {
            throw new IndexOutOfBoundsException("index: " + i11 + " (expected: none)");
        } else if (!(sectionAt instanceof DnsRecord)) {
            return castRecord(((List) sectionAt).get(i11));
        } else {
            if (i11 == 0) {
                return castRecord(sectionAt);
            }
            throw new IndexOutOfBoundsException("index: " + i11 + "' (expected: 0)");
        }
    }

    private <T extends DnsRecord> T removeRecord(int i10, int i11) {
        Object sectionAt = sectionAt(i10);
        if (sectionAt == null) {
            throw new IndexOutOfBoundsException("index: " + i11 + " (expected: none)");
        } else if (!(sectionAt instanceof DnsRecord)) {
            return castRecord(((List) sectionAt).remove(i11));
        } else {
            if (i11 == 0) {
                T castRecord = castRecord(sectionAt);
                setSection(i10, (Object) null);
                return castRecord;
            }
            throw new IndexOutOfBoundsException("index: " + i11 + " (expected: 0)");
        }
    }

    private Object sectionAt(int i10) {
        if (i10 == 0) {
            return this.questions;
        }
        if (i10 == 1) {
            return this.answers;
        }
        if (i10 == 2) {
            return this.authorities;
        }
        if (i10 == 3) {
            return this.additionals;
        }
        throw new Error();
    }

    private static int sectionOrdinal(DnsSection dnsSection) {
        return ((DnsSection) ObjectUtil.checkNotNull(dnsSection, "section")).ordinal();
    }

    private <T extends DnsRecord> T setRecord(int i10, int i11, DnsRecord dnsRecord) {
        checkQuestion(i10, dnsRecord);
        Object sectionAt = sectionAt(i10);
        if (sectionAt == null) {
            throw new IndexOutOfBoundsException("index: " + i11 + " (expected: none)");
        } else if (!(sectionAt instanceof DnsRecord)) {
            return castRecord(((List) sectionAt).set(i11, dnsRecord));
        } else {
            if (i11 == 0) {
                setSection(i10, dnsRecord);
                return castRecord(sectionAt);
            }
            throw new IndexOutOfBoundsException("index: " + i11 + " (expected: 0)");
        }
    }

    private void setRecord(int i10, DnsRecord dnsRecord) {
        clear(i10);
        setSection(i10, checkQuestion(i10, dnsRecord));
    }

    private void setSection(int i10, Object obj) {
        if (i10 == 0) {
            this.questions = obj;
        } else if (i10 == 1) {
            this.answers = obj;
        } else if (i10 == 2) {
            this.authorities = obj;
        } else if (i10 == 3) {
            this.additionals = obj;
        } else {
            throw new Error();
        }
    }

    public DnsMessage addRecord(DnsSection dnsSection, int i10, DnsRecord dnsRecord) {
        addRecord(sectionOrdinal(dnsSection), i10, dnsRecord);
        return this;
    }

    public DnsMessage addRecord(DnsSection dnsSection, DnsRecord dnsRecord) {
        addRecord(sectionOrdinal(dnsSection), dnsRecord);
        return this;
    }

    public DnsMessage clear() {
        for (int i10 = 0; i10 < 4; i10++) {
            clear(i10);
        }
        return this;
    }

    public DnsMessage clear(DnsSection dnsSection) {
        clear(sectionOrdinal(dnsSection));
        return this;
    }

    public int count() {
        int i10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            i10 += count(i11);
        }
        return i10;
    }

    public int count(DnsSection dnsSection) {
        return count(sectionOrdinal(dnsSection));
    }

    /* access modifiers changed from: protected */
    public void deallocate() {
        clear();
        ResourceLeakTracker<DnsMessage> resourceLeakTracker = this.leak;
        if (resourceLeakTracker != null) {
            resourceLeakTracker.close(this);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DnsMessage)) {
            return false;
        }
        DnsMessage dnsMessage = (DnsMessage) obj;
        if (id() != dnsMessage.id()) {
            return false;
        }
        boolean z10 = dnsMessage instanceof DnsQuery;
        if (this instanceof DnsQuery) {
            if (!z10) {
                return false;
            }
        } else if (z10) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (id() * 31) + ((this instanceof DnsQuery) ^ true ? 1 : 0);
    }

    public int id() {
        return this.f87881id & z0.f92958d;
    }

    public boolean isRecursionDesired() {
        return this.recursionDesired;
    }

    public DnsOpCode opCode() {
        return this.opCode;
    }

    public <T extends DnsRecord> T recordAt(DnsSection dnsSection) {
        return recordAt(sectionOrdinal(dnsSection));
    }

    public <T extends DnsRecord> T recordAt(DnsSection dnsSection, int i10) {
        return recordAt(sectionOrdinal(dnsSection), i10);
    }

    public <T extends DnsRecord> T removeRecord(DnsSection dnsSection, int i10) {
        return removeRecord(sectionOrdinal(dnsSection), i10);
    }

    public DnsMessage retain() {
        return (DnsMessage) super.retain();
    }

    public DnsMessage retain(int i10) {
        return (DnsMessage) super.retain(i10);
    }

    public DnsMessage setId(int i10) {
        this.f87881id = (short) i10;
        return this;
    }

    public DnsMessage setOpCode(DnsOpCode dnsOpCode) {
        this.opCode = (DnsOpCode) ObjectUtil.checkNotNull(dnsOpCode, "opCode");
        return this;
    }

    public DnsMessage setRecord(DnsSection dnsSection, DnsRecord dnsRecord) {
        setRecord(sectionOrdinal(dnsSection), dnsRecord);
        return this;
    }

    public <T extends DnsRecord> T setRecord(DnsSection dnsSection, int i10, DnsRecord dnsRecord) {
        return setRecord(sectionOrdinal(dnsSection), i10, dnsRecord);
    }

    public DnsMessage setRecursionDesired(boolean z10) {
        this.recursionDesired = z10;
        return this;
    }

    public DnsMessage setZ(int i10) {
        this.f87882z = (byte) (i10 & 7);
        return this;
    }

    public DnsMessage touch() {
        return (DnsMessage) super.touch();
    }

    public DnsMessage touch(Object obj) {
        ResourceLeakTracker<DnsMessage> resourceLeakTracker = this.leak;
        if (resourceLeakTracker != null) {
            resourceLeakTracker.record(obj);
        }
        return this;
    }

    public int z() {
        return this.f87882z;
    }
}
