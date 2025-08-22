package io.netty.handler.codec.http2;

import android.support.v4.media.session.PlaybackStateCompat;
import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.http2.HpackUtil;
import io.netty.handler.codec.http2.Http2HeadersEncoder;
import io.netty.util.AsciiString;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.MathUtil;
import java.util.Map;

final class HpackEncoder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int HUFF_CODE_THRESHOLD = 512;
    static final int NOT_FOUND = -1;
    private final byte hashMask;
    private final NameValueEntry head;
    private final HpackHuffmanEncoder hpackHuffmanEncoder;
    private final int huffCodeThreshold;
    private final boolean ignoreMaxHeaderListSize;
    private NameValueEntry latest;
    private long maxHeaderListSize;
    private long maxHeaderTableSize;
    private final NameEntry[] nameEntries;
    private final NameValueEntry[] nameValueEntries;
    private long size;

    /* renamed from: io.netty.handler.codec.http2.HpackEncoder$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                io.netty.handler.codec.http2.HpackUtil$IndexType[] r0 = io.netty.handler.codec.http2.HpackUtil.IndexType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType = r0
                io.netty.handler.codec.http2.HpackUtil$IndexType r1 = io.netty.handler.codec.http2.HpackUtil.IndexType.INCREMENTAL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType     // Catch:{ NoSuchFieldError -> 0x001d }
                io.netty.handler.codec.http2.HpackUtil$IndexType r1 = io.netty.handler.codec.http2.HpackUtil.IndexType.NONE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.netty.handler.codec.http2.HpackUtil$IndexType r1 = io.netty.handler.codec.http2.HpackUtil.IndexType.NEVER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http2.HpackEncoder.AnonymousClass1.<clinit>():void");
        }
    }

    private static final class NameEntry {
        int counter;
        final int hash;
        final CharSequence name;
        NameEntry next;

        NameEntry(int i10, CharSequence charSequence, int i11, NameEntry nameEntry) {
            this.hash = i10;
            this.name = charSequence;
            this.counter = i11;
            this.next = nameEntry;
        }

        /* access modifiers changed from: package-private */
        public void unlink() {
            this.next = null;
        }
    }

    private static final class NameValueEntry extends HpackHeaderField {
        NameValueEntry after;
        final int counter;
        final int hash;
        NameValueEntry next;

        NameValueEntry(int i10, CharSequence charSequence, CharSequence charSequence2, int i11, NameValueEntry nameValueEntry) {
            super(charSequence, charSequence2);
            this.next = nameValueEntry;
            this.hash = i10;
            this.counter = i11;
        }

        /* access modifiers changed from: package-private */
        public void unlink() {
            this.after = null;
            this.next = null;
        }
    }

    HpackEncoder() {
        this(false);
    }

    HpackEncoder(boolean z10) {
        this(z10, 64, 512);
    }

    HpackEncoder(boolean z10, int i10, int i11) {
        AsciiString asciiString = AsciiString.EMPTY_STRING;
        NameValueEntry nameValueEntry = new NameValueEntry(-1, asciiString, asciiString, Integer.MAX_VALUE, (NameValueEntry) null);
        this.head = nameValueEntry;
        this.latest = nameValueEntry;
        this.hpackHuffmanEncoder = new HpackHuffmanEncoder();
        this.ignoreMaxHeaderListSize = z10;
        this.maxHeaderTableSize = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        this.maxHeaderListSize = 4294967295L;
        NameEntry[] nameEntryArr = new NameEntry[MathUtil.findNextPositivePowerOfTwo(Math.max(2, Math.min(i10, 128)))];
        this.nameEntries = nameEntryArr;
        this.nameValueEntries = new NameValueEntry[nameEntryArr.length];
        this.hashMask = (byte) (nameEntryArr.length - 1);
        this.huffCodeThreshold = i11;
    }

    private void addNameEntry(CharSequence charSequence, int i10, int i11) {
        int bucket = bucket(i10);
        NameEntry[] nameEntryArr = this.nameEntries;
        nameEntryArr[bucket] = new NameEntry(i10, charSequence, i11, nameEntryArr[bucket]);
    }

    private void addNameValueEntry(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, int i12) {
        int hash = hash(i10, i11);
        int bucket = bucket(hash);
        NameValueEntry nameValueEntry = new NameValueEntry(hash, charSequence, charSequence2, i12, this.nameValueEntries[bucket]);
        this.nameValueEntries[bucket] = nameValueEntry;
        this.latest.after = nameValueEntry;
        this.latest = nameValueEntry;
    }

    private int bucket(int i10) {
        return i10 & this.hashMask;
    }

    private void encodeAndAddEntries(ByteBuf byteBuf, CharSequence charSequence, int i10, CharSequence charSequence2, int i11) {
        CharSequence charSequence3;
        HpackEncoder hpackEncoder;
        CharSequence charSequence4 = charSequence;
        int i12 = i10;
        int index = HpackStaticTable.getIndex(charSequence);
        int latestCounter = latestCounter() - 1;
        if (index == -1) {
            NameEntry entry = getEntry(charSequence, i10);
            HpackUtil.IndexType indexType = HpackUtil.IndexType.INCREMENTAL;
            if (entry == null) {
                hpackEncoder = this;
                hpackEncoder.encodeLiteral(byteBuf, charSequence, charSequence2, indexType, -1);
                addNameEntry(charSequence, i10, latestCounter);
                charSequence3 = charSequence;
            } else {
                encodeLiteral(byteBuf, charSequence, charSequence2, indexType, getIndexPlusOffset(entry.counter));
                addNameValueEntry(entry.name, charSequence2, i10, i11, latestCounter);
                entry.counter = latestCounter;
                return;
            }
        } else {
            encodeLiteral(byteBuf, charSequence, charSequence2, HpackUtil.IndexType.INCREMENTAL, index);
            charSequence3 = HpackStaticTable.getEntry(index).name;
            hpackEncoder = this;
        }
        hpackEncoder.addNameValueEntry(charSequence3, charSequence2, i10, i11, latestCounter);
    }

    private void encodeHeader(ByteBuf byteBuf, CharSequence charSequence, CharSequence charSequence2, boolean z10, long j10) {
        int indexInsensitive;
        int nameIndex;
        HpackUtil.IndexType indexType;
        ByteBuf byteBuf2 = byteBuf;
        CharSequence charSequence3 = charSequence;
        long j11 = j10;
        if (z10) {
            nameIndex = getNameIndex(charSequence);
            indexType = HpackUtil.IndexType.NEVER;
        } else {
            long j12 = this.maxHeaderTableSize;
            if (j12 == 0) {
                int indexInsensitive2 = HpackStaticTable.getIndexInsensitive(charSequence, charSequence2);
                if (indexInsensitive2 == -1) {
                    encodeLiteral(byteBuf, charSequence, charSequence2, HpackUtil.IndexType.NONE, HpackStaticTable.getIndex(charSequence));
                    return;
                }
                encodeInteger(byteBuf, 128, 7, indexInsensitive2);
                return;
            } else if (j11 > j12) {
                nameIndex = getNameIndex(charSequence);
                indexType = HpackUtil.IndexType.NONE;
            } else {
                int hashCode = AsciiString.hashCode(charSequence);
                int hashCode2 = AsciiString.hashCode(charSequence2);
                CharSequence charSequence4 = charSequence2;
                NameValueEntry entryInsensitive = getEntryInsensitive(charSequence, hashCode, charSequence2, hashCode2);
                if (entryInsensitive != null) {
                    indexInsensitive = getIndexPlusOffset(entryInsensitive.counter);
                } else {
                    indexInsensitive = HpackStaticTable.getIndexInsensitive(charSequence, charSequence2);
                    if (indexInsensitive == -1) {
                        ensureCapacity(j11);
                        encodeAndAddEntries(byteBuf, charSequence, hashCode, charSequence2, hashCode2);
                        this.size += j11;
                        return;
                    }
                }
                encodeInteger(byteBuf, 128, 7, indexInsensitive);
                return;
            }
        }
        encodeLiteral(byteBuf, charSequence, charSequence2, indexType, nameIndex);
    }

    private void encodeHeadersEnforceMaxHeaderListSize(int i10, ByteBuf byteBuf, Http2Headers http2Headers, Http2HeadersEncoder.SensitivityDetector sensitivityDetector) throws Http2Exception {
        long j10 = 0;
        for (Map.Entry next : http2Headers) {
            j10 += HpackHeaderField.sizeOf((CharSequence) next.getKey(), (CharSequence) next.getValue());
            long j11 = this.maxHeaderListSize;
            if (j10 > j11) {
                Http2CodecUtil.headerListSizeExceeded(i10, j11, false);
            }
        }
        encodeHeadersIgnoreMaxHeaderListSize(byteBuf, http2Headers, sensitivityDetector);
    }

    private void encodeHeadersIgnoreMaxHeaderListSize(ByteBuf byteBuf, Http2Headers http2Headers, Http2HeadersEncoder.SensitivityDetector sensitivityDetector) {
        for (Map.Entry next : http2Headers) {
            CharSequence charSequence = (CharSequence) next.getKey();
            CharSequence charSequence2 = (CharSequence) next.getValue();
            encodeHeader(byteBuf, charSequence, charSequence2, sensitivityDetector.isSensitive(charSequence, charSequence2), HpackHeaderField.sizeOf(charSequence, charSequence2));
        }
    }

    private static void encodeInteger(ByteBuf byteBuf, int i10, int i11, int i12) {
        encodeInteger(byteBuf, i10, i11, (long) i12);
    }

    private static void encodeInteger(ByteBuf byteBuf, int i10, int i11, long j10) {
        int i12;
        int i13 = 255 >>> (8 - i11);
        long j11 = (long) i13;
        if (j10 < j11) {
            i12 = (int) (((long) i10) | j10);
        } else {
            byteBuf.writeByte(i10 | i13);
            long j12 = j10 - j11;
            while ((-128 & j12) != 0) {
                byteBuf.writeByte((int) ((127 & j12) | 128));
                j12 >>>= 7;
            }
            i12 = (int) j12;
        }
        byteBuf.writeByte(i12);
    }

    private void encodeLiteral(ByteBuf byteBuf, CharSequence charSequence, CharSequence charSequence2, HpackUtil.IndexType indexType, int i10) {
        boolean z10 = i10 != -1;
        int i11 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType[indexType.ordinal()];
        if (i11 == 1) {
            if (!z10) {
                i10 = 0;
            }
            encodeInteger(byteBuf, 64, 6, i10);
        } else if (i11 == 2) {
            if (!z10) {
                i10 = 0;
            }
            encodeInteger(byteBuf, 0, 4, i10);
        } else if (i11 == 3) {
            if (!z10) {
                i10 = 0;
            }
            encodeInteger(byteBuf, 16, 4, i10);
        } else {
            throw new Error("should not reach here");
        }
        if (!z10) {
            encodeStringLiteral(byteBuf, charSequence);
        }
        encodeStringLiteral(byteBuf, charSequence2);
    }

    private void encodeStringLiteral(ByteBuf byteBuf, CharSequence charSequence) {
        int encodedLength;
        if (charSequence.length() < this.huffCodeThreshold || (encodedLength = this.hpackHuffmanEncoder.getEncodedLength(charSequence)) >= charSequence.length()) {
            encodeInteger(byteBuf, 0, 7, charSequence.length());
            if (charSequence instanceof AsciiString) {
                AsciiString asciiString = (AsciiString) charSequence;
                byteBuf.writeBytes(asciiString.array(), asciiString.arrayOffset(), asciiString.length());
                return;
            }
            byteBuf.writeCharSequence(charSequence, CharsetUtil.ISO_8859_1);
            return;
        }
        encodeInteger(byteBuf, 128, 7, encodedLength);
        this.hpackHuffmanEncoder.encode(byteBuf, charSequence);
    }

    private void ensureCapacity(long j10) {
        while (this.maxHeaderTableSize - this.size < j10) {
            remove();
        }
    }

    private NameEntry getEntry(CharSequence charSequence, int i10) {
        for (NameEntry nameEntry = this.nameEntries[bucket(i10)]; nameEntry != null; nameEntry = nameEntry.next) {
            if (nameEntry.hash == i10 && HpackUtil.equalsConstantTime(charSequence, nameEntry.name) != 0) {
                return nameEntry;
            }
        }
        return null;
    }

    private NameValueEntry getEntryInsensitive(CharSequence charSequence, int i10, CharSequence charSequence2, int i11) {
        int hash = hash(i10, i11);
        for (NameValueEntry nameValueEntry = this.nameValueEntries[bucket(hash)]; nameValueEntry != null; nameValueEntry = nameValueEntry.next) {
            if (nameValueEntry.hash == hash && HpackUtil.equalsVariableTime(charSequence2, nameValueEntry.value) && HpackUtil.equalsVariableTime(charSequence, nameValueEntry.name)) {
                return nameValueEntry;
            }
        }
        return null;
    }

    private int getIndex(int i10) {
        return (i10 - latestCounter()) + 1;
    }

    private int getIndexPlusOffset(int i10) {
        return getIndex(i10) + HpackStaticTable.length;
    }

    private int getNameIndex(CharSequence charSequence) {
        int index = HpackStaticTable.getIndex(charSequence);
        if (index != -1) {
            return index;
        }
        NameEntry entry = getEntry(charSequence, AsciiString.hashCode(charSequence));
        if (entry == null) {
            return -1;
        }
        return getIndexPlusOffset(entry.counter);
    }

    private static int hash(int i10, int i11) {
        return (i10 * 31) + i11;
    }

    private boolean isEmpty() {
        return this.size == 0;
    }

    private int latestCounter() {
        return this.latest.counter;
    }

    private void remove() {
        NameValueEntry nameValueEntry = this.head.after;
        removeNameValueEntry(nameValueEntry);
        removeNameEntryMatchingCounter(nameValueEntry.name, nameValueEntry.counter);
        this.head.after = nameValueEntry.after;
        nameValueEntry.unlink();
        this.size -= (long) nameValueEntry.size();
        if (isEmpty()) {
            this.latest = this.head;
        }
    }

    private void removeNameEntryMatchingCounter(CharSequence charSequence, int i10) {
        NameEntry nameEntry;
        int bucket = bucket(AsciiString.hashCode(charSequence));
        NameEntry[] nameEntryArr = this.nameEntries;
        NameEntry nameEntry2 = nameEntryArr[bucket];
        if (nameEntry2 != null) {
            if (i10 == nameEntry2.counter) {
                nameEntryArr[bucket] = nameEntry2.next;
            } else {
                do {
                    NameEntry nameEntry3 = nameEntry2;
                    nameEntry2 = nameEntry2.next;
                    nameEntry = nameEntry3;
                    if (nameEntry2 == null) {
                        return;
                    }
                } while (i10 != nameEntry2.counter);
                nameEntry.next = nameEntry2.next;
            }
            nameEntry2.unlink();
        }
    }

    private void removeNameValueEntry(NameValueEntry nameValueEntry) {
        int bucket = bucket(nameValueEntry.hash);
        NameValueEntry[] nameValueEntryArr = this.nameValueEntries;
        NameValueEntry nameValueEntry2 = nameValueEntryArr[bucket];
        if (nameValueEntry2 == nameValueEntry) {
            nameValueEntryArr[bucket] = nameValueEntry.next;
            return;
        }
        while (true) {
            NameValueEntry nameValueEntry3 = nameValueEntry2.next;
            if (nameValueEntry3 != nameValueEntry) {
                nameValueEntry2 = nameValueEntry3;
            } else {
                nameValueEntry2.next = nameValueEntry.next;
                return;
            }
        }
    }

    public void encodeHeaders(int i10, ByteBuf byteBuf, Http2Headers http2Headers, Http2HeadersEncoder.SensitivityDetector sensitivityDetector) throws Http2Exception {
        if (this.ignoreMaxHeaderListSize) {
            encodeHeadersIgnoreMaxHeaderListSize(byteBuf, http2Headers, sensitivityDetector);
        } else {
            encodeHeadersEnforceMaxHeaderListSize(i10, byteBuf, http2Headers, sensitivityDetector);
        }
    }

    /* access modifiers changed from: package-private */
    public HpackHeaderField getHeaderField(int i10) {
        NameValueEntry nameValueEntry = this.head;
        while (true) {
            int i11 = i10 + 1;
            if (i10 >= length()) {
                return nameValueEntry;
            }
            nameValueEntry = nameValueEntry.after;
            i10 = i11;
        }
    }

    public long getMaxHeaderListSize() {
        return this.maxHeaderListSize;
    }

    public long getMaxHeaderTableSize() {
        return this.maxHeaderTableSize;
    }

    /* access modifiers changed from: package-private */
    public int length() {
        if (isEmpty()) {
            return 0;
        }
        return getIndex(this.head.after.counter);
    }

    public void setMaxHeaderListSize(long j10) throws Http2Exception {
        if (j10 < 0 || j10 > 4294967295L) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Header List Size must be >= %d and <= %d but was %d", 0L, 4294967295L, Long.valueOf(j10));
        }
        this.maxHeaderListSize = j10;
    }

    public void setMaxHeaderTableSize(ByteBuf byteBuf, long j10) throws Http2Exception {
        if (j10 < 0 || j10 > 4294967295L) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Header Table Size must be >= %d and <= %d but was %d", 0L, 4294967295L, Long.valueOf(j10));
        } else if (this.maxHeaderTableSize != j10) {
            this.maxHeaderTableSize = j10;
            ensureCapacity(0);
            encodeInteger(byteBuf, 32, 5, j10);
        }
    }

    /* access modifiers changed from: package-private */
    public long size() {
        return this.size;
    }
}
