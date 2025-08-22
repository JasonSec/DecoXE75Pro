package io.netty.handler.codec.http2;

import io.netty.handler.codec.CharSequenceValueConverter;
import io.netty.handler.codec.Headers;
import io.netty.handler.codec.http2.Http2Headers;
import io.netty.util.AsciiString;
import io.netty.util.HashingStrategy;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public final class ReadOnlyHttp2Headers implements Http2Headers {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final byte PSEUDO_HEADER_TOKEN = 58;
    /* access modifiers changed from: private */
    public final AsciiString[] otherHeaders;
    /* access modifiers changed from: private */
    public final AsciiString[] pseudoHeaders;

    private final class ReadOnlyIterator implements Map.Entry<CharSequence, CharSequence>, Iterator<Map.Entry<CharSequence, CharSequence>> {
        private AsciiString[] current;

        /* renamed from: i  reason: collision with root package name */
        private int f87888i;
        private AsciiString key;
        private AsciiString value;

        private ReadOnlyIterator() {
            this.current = ReadOnlyHttp2Headers.this.pseudoHeaders.length != 0 ? ReadOnlyHttp2Headers.this.pseudoHeaders : ReadOnlyHttp2Headers.this.otherHeaders;
        }

        public CharSequence getKey() {
            return this.key;
        }

        public CharSequence getValue() {
            return this.value;
        }

        public boolean hasNext() {
            return this.f87888i != this.current.length;
        }

        public Map.Entry<CharSequence, CharSequence> next() {
            if (hasNext()) {
                AsciiString[] asciiStringArr = this.current;
                int i10 = this.f87888i;
                this.key = asciiStringArr[i10];
                this.value = asciiStringArr[i10 + 1];
                int i11 = i10 + 2;
                this.f87888i = i11;
                if (i11 == asciiStringArr.length && asciiStringArr == ReadOnlyHttp2Headers.this.pseudoHeaders) {
                    this.current = ReadOnlyHttp2Headers.this.otherHeaders;
                    this.f87888i = 0;
                }
                return this;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("read only");
        }

        public CharSequence setValue(CharSequence charSequence) {
            throw new UnsupportedOperationException("read only");
        }

        public String toString() {
            return this.key.toString() + '=' + this.value.toString();
        }
    }

    private final class ReadOnlyValueIterator implements Iterator<CharSequence> {
        private AsciiString[] current;

        /* renamed from: i  reason: collision with root package name */
        private int f87889i;
        private final CharSequence name;
        private final int nameHash;
        private AsciiString next;

        ReadOnlyValueIterator(CharSequence charSequence) {
            this.current = ReadOnlyHttp2Headers.this.pseudoHeaders.length != 0 ? ReadOnlyHttp2Headers.this.pseudoHeaders : ReadOnlyHttp2Headers.this.otherHeaders;
            this.nameHash = AsciiString.hashCode(charSequence);
            this.name = charSequence;
            calculateNext();
        }

        private void calculateNext() {
            while (true) {
                int i10 = this.f87889i;
                AsciiString[] asciiStringArr = this.current;
                if (i10 < asciiStringArr.length) {
                    AsciiString asciiString = asciiStringArr[i10];
                    if (asciiString.hashCode() != this.nameHash || !asciiString.contentEqualsIgnoreCase(this.name)) {
                        this.f87889i += 2;
                    } else {
                        int i11 = this.f87889i;
                        int i12 = i11 + 1;
                        AsciiString[] asciiStringArr2 = this.current;
                        if (i12 < asciiStringArr2.length) {
                            this.next = asciiStringArr2[i11 + 1];
                            this.f87889i = i11 + 2;
                            return;
                        }
                        return;
                    }
                } else if (asciiStringArr == ReadOnlyHttp2Headers.this.pseudoHeaders) {
                    this.f87889i = 0;
                    this.current = ReadOnlyHttp2Headers.this.otherHeaders;
                    calculateNext();
                    return;
                } else {
                    this.next = null;
                    return;
                }
            }
        }

        public boolean hasNext() {
            return this.next != null;
        }

        public CharSequence next() {
            if (hasNext()) {
                AsciiString asciiString = this.next;
                calculateNext();
                return asciiString;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("read only");
        }
    }

    private ReadOnlyHttp2Headers(boolean z10, AsciiString[] asciiStringArr, AsciiString... asciiStringArr2) {
        if ((asciiStringArr2.length & 1) == 0) {
            if (z10) {
                validateHeaders(asciiStringArr, asciiStringArr2);
            }
            this.pseudoHeaders = asciiStringArr;
            this.otherHeaders = asciiStringArr2;
            return;
        }
        throw newInvalidArraySizeException();
    }

    public static ReadOnlyHttp2Headers clientHeaders(boolean z10, AsciiString asciiString, AsciiString asciiString2, AsciiString asciiString3, AsciiString asciiString4, AsciiString... asciiStringArr) {
        return new ReadOnlyHttp2Headers(z10, new AsciiString[]{Http2Headers.PseudoHeaderName.METHOD.value(), asciiString, Http2Headers.PseudoHeaderName.PATH.value(), asciiString2, Http2Headers.PseudoHeaderName.SCHEME.value(), asciiString3, Http2Headers.PseudoHeaderName.AUTHORITY.value(), asciiString4}, asciiStringArr);
    }

    private static boolean contains(CharSequence charSequence, int i10, CharSequence charSequence2, int i11, HashingStrategy<CharSequence> hashingStrategy, AsciiString[] asciiStringArr) {
        int length = asciiStringArr.length - 1;
        for (int i12 = 0; i12 < length; i12 += 2) {
            AsciiString asciiString = asciiStringArr[i12];
            AsciiString asciiString2 = asciiStringArr[i12 + 1];
            if (asciiString.hashCode() == i10 && asciiString2.hashCode() == i11 && asciiString.contentEqualsIgnoreCase(charSequence) && hashingStrategy.equals(asciiString2, charSequence2)) {
                return true;
            }
        }
        return false;
    }

    private AsciiString get0(CharSequence charSequence) {
        int hashCode = AsciiString.hashCode(charSequence);
        int length = this.pseudoHeaders.length - 1;
        for (int i10 = 0; i10 < length; i10 += 2) {
            AsciiString asciiString = this.pseudoHeaders[i10];
            if (asciiString.hashCode() == hashCode && asciiString.contentEqualsIgnoreCase(charSequence)) {
                return this.pseudoHeaders[i10 + 1];
            }
        }
        int length2 = this.otherHeaders.length - 1;
        for (int i11 = 0; i11 < length2; i11 += 2) {
            AsciiString asciiString2 = this.otherHeaders[i11];
            if (asciiString2.hashCode() == hashCode && asciiString2.contentEqualsIgnoreCase(charSequence)) {
                return this.otherHeaders[i11 + 1];
            }
        }
        return null;
    }

    private static IllegalArgumentException newInvalidArraySizeException() {
        return new IllegalArgumentException("pseudoHeaders and otherHeaders must be arrays of [name, value] pairs");
    }

    public static ReadOnlyHttp2Headers serverHeaders(boolean z10, AsciiString asciiString, AsciiString... asciiStringArr) {
        return new ReadOnlyHttp2Headers(z10, new AsciiString[]{Http2Headers.PseudoHeaderName.STATUS.value(), asciiString}, asciiStringArr);
    }

    public static ReadOnlyHttp2Headers trailers(boolean z10, AsciiString... asciiStringArr) {
        return new ReadOnlyHttp2Headers(z10, EmptyArrays.EMPTY_ASCII_STRINGS, asciiStringArr);
    }

    private static void validateHeaders(AsciiString[] asciiStringArr, AsciiString... asciiStringArr2) {
        for (int i10 = 1; i10 < asciiStringArr.length; i10 += 2) {
            ObjectUtil.checkNotNullArrayParam(asciiStringArr[i10], i10, "pseudoHeaders");
        }
        int length = asciiStringArr2.length - 1;
        boolean z10 = false;
        for (int i11 = 0; i11 < length; i11 += 2) {
            AsciiString asciiString = asciiStringArr2[i11];
            DefaultHttp2Headers.HTTP2_NAME_VALIDATOR.validateName(asciiString);
            if (!z10 && !asciiString.isEmpty() && asciiString.byteAt(0) != 58) {
                z10 = true;
            } else if (z10 && !asciiString.isEmpty() && asciiString.byteAt(0) == 58) {
                throw new IllegalArgumentException("otherHeaders name at index " + i11 + " is a pseudo header that appears after non-pseudo headers.");
            }
            int i12 = i11 + 1;
            ObjectUtil.checkNotNullArrayParam(asciiStringArr2[i12], i12, "otherHeaders");
        }
    }

    public Http2Headers add(Headers<? extends CharSequence, ? extends CharSequence, ?> headers) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers add(CharSequence charSequence, CharSequence charSequence2) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers add(CharSequence charSequence, Iterable<? extends CharSequence> iterable) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers add(CharSequence charSequence, CharSequence... charSequenceArr) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers addBoolean(CharSequence charSequence, boolean z10) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers addByte(CharSequence charSequence, byte b10) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers addChar(CharSequence charSequence, char c10) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers addDouble(CharSequence charSequence, double d10) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers addFloat(CharSequence charSequence, float f10) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers addInt(CharSequence charSequence, int i10) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers addLong(CharSequence charSequence, long j10) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers addObject(CharSequence charSequence, Iterable<?> iterable) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers addObject(CharSequence charSequence, Object obj) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers addObject(CharSequence charSequence, Object... objArr) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers addShort(CharSequence charSequence, short s10) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers addTimeMillis(CharSequence charSequence, long j10) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers authority(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    public CharSequence authority() {
        return get((CharSequence) Http2Headers.PseudoHeaderName.AUTHORITY.value());
    }

    public Http2Headers clear() {
        throw new UnsupportedOperationException("read only");
    }

    public boolean contains(CharSequence charSequence) {
        return get(charSequence) != null;
    }

    public boolean contains(CharSequence charSequence, CharSequence charSequence2) {
        return contains(charSequence, charSequence2, false);
    }

    public boolean contains(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        int hashCode = AsciiString.hashCode(charSequence);
        HashingStrategy<CharSequence> hashingStrategy = z10 ? AsciiString.CASE_INSENSITIVE_HASHER : AsciiString.CASE_SENSITIVE_HASHER;
        int hashCode2 = hashingStrategy.hashCode(charSequence2);
        if (!contains(charSequence, hashCode, charSequence2, hashCode2, hashingStrategy, this.otherHeaders)) {
            return contains(charSequence, hashCode, charSequence2, hashCode2, hashingStrategy, this.pseudoHeaders);
        }
    }

    public boolean containsBoolean(CharSequence charSequence, boolean z10) {
        return contains(charSequence, (CharSequence) String.valueOf(z10));
    }

    public boolean containsByte(CharSequence charSequence, byte b10) {
        return contains(charSequence, (CharSequence) String.valueOf(b10));
    }

    public boolean containsChar(CharSequence charSequence, char c10) {
        return contains(charSequence, (CharSequence) String.valueOf(c10));
    }

    public boolean containsDouble(CharSequence charSequence, double d10) {
        return contains(charSequence, (CharSequence) String.valueOf(d10));
    }

    public boolean containsFloat(CharSequence charSequence, float f10) {
        return false;
    }

    public boolean containsInt(CharSequence charSequence, int i10) {
        return contains(charSequence, (CharSequence) String.valueOf(i10));
    }

    public boolean containsLong(CharSequence charSequence, long j10) {
        return contains(charSequence, (CharSequence) String.valueOf(j10));
    }

    public boolean containsObject(CharSequence charSequence, Object obj) {
        return contains(charSequence, obj instanceof CharSequence ? (CharSequence) obj : obj.toString());
    }

    public boolean containsShort(CharSequence charSequence, short s10) {
        return contains(charSequence, (CharSequence) String.valueOf(s10));
    }

    public boolean containsTimeMillis(CharSequence charSequence, long j10) {
        return contains(charSequence, (CharSequence) String.valueOf(j10));
    }

    public CharSequence get(CharSequence charSequence) {
        return get0(charSequence);
    }

    public CharSequence get(CharSequence charSequence, CharSequence charSequence2) {
        CharSequence charSequence3 = get(charSequence);
        return charSequence3 != null ? charSequence3 : charSequence2;
    }

    public List<CharSequence> getAll(CharSequence charSequence) {
        int hashCode = AsciiString.hashCode(charSequence);
        ArrayList arrayList = new ArrayList();
        int length = this.pseudoHeaders.length - 1;
        for (int i10 = 0; i10 < length; i10 += 2) {
            AsciiString asciiString = this.pseudoHeaders[i10];
            if (asciiString.hashCode() == hashCode && asciiString.contentEqualsIgnoreCase(charSequence)) {
                arrayList.add(this.pseudoHeaders[i10 + 1]);
            }
        }
        int length2 = this.otherHeaders.length - 1;
        for (int i11 = 0; i11 < length2; i11 += 2) {
            AsciiString asciiString2 = this.otherHeaders[i11];
            if (asciiString2.hashCode() == hashCode && asciiString2.contentEqualsIgnoreCase(charSequence)) {
                arrayList.add(this.otherHeaders[i11 + 1]);
            }
        }
        return arrayList;
    }

    public List<CharSequence> getAllAndRemove(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    public CharSequence getAndRemove(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    public CharSequence getAndRemove(CharSequence charSequence, CharSequence charSequence2) {
        throw new UnsupportedOperationException("read only");
    }

    public Boolean getBoolean(CharSequence charSequence) {
        AsciiString r22 = get0(charSequence);
        if (r22 != null) {
            return Boolean.valueOf(CharSequenceValueConverter.INSTANCE.convertToBoolean((CharSequence) r22));
        }
        return null;
    }

    public boolean getBoolean(CharSequence charSequence, boolean z10) {
        Boolean bool = getBoolean(charSequence);
        return bool != null ? bool.booleanValue() : z10;
    }

    public Boolean getBooleanAndRemove(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    public boolean getBooleanAndRemove(CharSequence charSequence, boolean z10) {
        throw new UnsupportedOperationException("read only");
    }

    public byte getByte(CharSequence charSequence, byte b10) {
        Byte b11 = getByte(charSequence);
        return b11 != null ? b11.byteValue() : b10;
    }

    public Byte getByte(CharSequence charSequence) {
        AsciiString r22 = get0(charSequence);
        if (r22 != null) {
            return Byte.valueOf(CharSequenceValueConverter.INSTANCE.convertToByte((CharSequence) r22));
        }
        return null;
    }

    public byte getByteAndRemove(CharSequence charSequence, byte b10) {
        throw new UnsupportedOperationException("read only");
    }

    public Byte getByteAndRemove(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    public char getChar(CharSequence charSequence, char c10) {
        Character ch2 = getChar(charSequence);
        return ch2 != null ? ch2.charValue() : c10;
    }

    public Character getChar(CharSequence charSequence) {
        AsciiString r22 = get0(charSequence);
        if (r22 != null) {
            return Character.valueOf(CharSequenceValueConverter.INSTANCE.convertToChar((CharSequence) r22));
        }
        return null;
    }

    public char getCharAndRemove(CharSequence charSequence, char c10) {
        throw new UnsupportedOperationException("read only");
    }

    public Character getCharAndRemove(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    public double getDouble(CharSequence charSequence, double d10) {
        Double d11 = getDouble(charSequence);
        return d11 != null ? d11.doubleValue() : d10;
    }

    public Double getDouble(CharSequence charSequence) {
        AsciiString r32 = get0(charSequence);
        if (r32 != null) {
            return Double.valueOf(CharSequenceValueConverter.INSTANCE.convertToDouble((CharSequence) r32));
        }
        return null;
    }

    public double getDoubleAndRemove(CharSequence charSequence, double d10) {
        throw new UnsupportedOperationException("read only");
    }

    public Double getDoubleAndRemove(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    public float getFloat(CharSequence charSequence, float f10) {
        Float f11 = getFloat(charSequence);
        return f11 != null ? f11.floatValue() : f10;
    }

    public Float getFloat(CharSequence charSequence) {
        AsciiString r22 = get0(charSequence);
        if (r22 != null) {
            return Float.valueOf(CharSequenceValueConverter.INSTANCE.convertToFloat((CharSequence) r22));
        }
        return null;
    }

    public float getFloatAndRemove(CharSequence charSequence, float f10) {
        throw new UnsupportedOperationException("read only");
    }

    public Float getFloatAndRemove(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    public int getInt(CharSequence charSequence, int i10) {
        Integer num = getInt(charSequence);
        return num != null ? num.intValue() : i10;
    }

    public Integer getInt(CharSequence charSequence) {
        AsciiString r22 = get0(charSequence);
        if (r22 != null) {
            return Integer.valueOf(CharSequenceValueConverter.INSTANCE.convertToInt((CharSequence) r22));
        }
        return null;
    }

    public int getIntAndRemove(CharSequence charSequence, int i10) {
        throw new UnsupportedOperationException("read only");
    }

    public Integer getIntAndRemove(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    public long getLong(CharSequence charSequence, long j10) {
        Long l10 = getLong(charSequence);
        return l10 != null ? l10.longValue() : j10;
    }

    public Long getLong(CharSequence charSequence) {
        AsciiString r32 = get0(charSequence);
        if (r32 != null) {
            return Long.valueOf(CharSequenceValueConverter.INSTANCE.convertToLong((CharSequence) r32));
        }
        return null;
    }

    public long getLongAndRemove(CharSequence charSequence, long j10) {
        throw new UnsupportedOperationException("read only");
    }

    public Long getLongAndRemove(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    public Short getShort(CharSequence charSequence) {
        AsciiString r22 = get0(charSequence);
        if (r22 != null) {
            return Short.valueOf(CharSequenceValueConverter.INSTANCE.convertToShort((CharSequence) r22));
        }
        return null;
    }

    public short getShort(CharSequence charSequence, short s10) {
        Short sh2 = getShort(charSequence);
        return sh2 != null ? sh2.shortValue() : s10;
    }

    public Short getShortAndRemove(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    public short getShortAndRemove(CharSequence charSequence, short s10) {
        throw new UnsupportedOperationException("read only");
    }

    public long getTimeMillis(CharSequence charSequence, long j10) {
        Long timeMillis = getTimeMillis(charSequence);
        return timeMillis != null ? timeMillis.longValue() : j10;
    }

    public Long getTimeMillis(CharSequence charSequence) {
        AsciiString r32 = get0(charSequence);
        if (r32 != null) {
            return Long.valueOf(CharSequenceValueConverter.INSTANCE.convertToTimeMillis((CharSequence) r32));
        }
        return null;
    }

    public long getTimeMillisAndRemove(CharSequence charSequence, long j10) {
        throw new UnsupportedOperationException("read only");
    }

    public Long getTimeMillisAndRemove(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    public boolean isEmpty() {
        return this.pseudoHeaders.length == 0 && this.otherHeaders.length == 0;
    }

    public Iterator<Map.Entry<CharSequence, CharSequence>> iterator() {
        return new ReadOnlyIterator();
    }

    public Http2Headers method(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    public CharSequence method() {
        return get((CharSequence) Http2Headers.PseudoHeaderName.METHOD.value());
    }

    public Set<CharSequence> names() {
        if (isEmpty()) {
            return Collections.emptySet();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(size());
        int length = this.pseudoHeaders.length - 1;
        for (int i10 = 0; i10 < length; i10 += 2) {
            linkedHashSet.add(this.pseudoHeaders[i10]);
        }
        int length2 = this.otherHeaders.length - 1;
        for (int i11 = 0; i11 < length2; i11 += 2) {
            linkedHashSet.add(this.otherHeaders[i11]);
        }
        return linkedHashSet;
    }

    public Http2Headers path(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    public CharSequence path() {
        return get((CharSequence) Http2Headers.PseudoHeaderName.PATH.value());
    }

    public boolean remove(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers scheme(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    public CharSequence scheme() {
        return get((CharSequence) Http2Headers.PseudoHeaderName.SCHEME.value());
    }

    public Http2Headers set(Headers<? extends CharSequence, ? extends CharSequence, ?> headers) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers set(CharSequence charSequence, CharSequence charSequence2) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers set(CharSequence charSequence, Iterable<? extends CharSequence> iterable) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers set(CharSequence charSequence, CharSequence... charSequenceArr) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers setAll(Headers<? extends CharSequence, ? extends CharSequence, ?> headers) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers setBoolean(CharSequence charSequence, boolean z10) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers setByte(CharSequence charSequence, byte b10) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers setChar(CharSequence charSequence, char c10) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers setDouble(CharSequence charSequence, double d10) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers setFloat(CharSequence charSequence, float f10) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers setInt(CharSequence charSequence, int i10) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers setLong(CharSequence charSequence, long j10) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers setObject(CharSequence charSequence, Iterable<?> iterable) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers setObject(CharSequence charSequence, Object obj) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers setObject(CharSequence charSequence, Object... objArr) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers setShort(CharSequence charSequence, short s10) {
        throw new UnsupportedOperationException("read only");
    }

    public Http2Headers setTimeMillis(CharSequence charSequence, long j10) {
        throw new UnsupportedOperationException("read only");
    }

    public int size() {
        return (this.pseudoHeaders.length + this.otherHeaders.length) >>> 1;
    }

    public Http2Headers status(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    public CharSequence status() {
        return get((CharSequence) Http2Headers.PseudoHeaderName.STATUS.value());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(ReadOnlyHttp2Headers.class.getSimpleName());
        sb2.append('[');
        Iterator<Map.Entry<CharSequence, CharSequence>> it2 = iterator();
        String str = "";
        while (it2.hasNext()) {
            Map.Entry next = it2.next();
            sb2.append(str);
            sb2.append((CharSequence) next.getKey());
            sb2.append(kl.a.f87086c);
            sb2.append((CharSequence) next.getValue());
            str = ", ";
        }
        sb2.append(']');
        return sb2.toString();
    }

    public Iterator<CharSequence> valueIterator(CharSequence charSequence) {
        return new ReadOnlyValueIterator(charSequence);
    }
}
