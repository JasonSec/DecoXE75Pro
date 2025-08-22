package io.netty.handler.codec.http2;

import androidx.core.app.FrameMetricsAggregator;
import androidx.webkit.ProxyConfig;
import com.tplink.tpm5.component.more.wan.b;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http2.Http2Headers;
import io.netty.util.AsciiString;
import io.netty.util.internal.PlatformDependent;
import java.util.Arrays;
import java.util.List;

final class HpackStaticTable {
    private static final HeaderIndex[] HEADERS_WITH_NON_EMPTY_VALUES = new HeaderIndex[64];
    private static final int HEADERS_WITH_NON_EMPTY_VALUES_TABLE_SHIFT;
    private static final int HEADERS_WITH_NON_EMPTY_VALUES_TABLE_SIZE = 64;
    private static final HeaderNameIndex[] HEADER_NAMES = new HeaderNameIndex[512];
    private static final int HEADER_NAMES_TABLE_SHIFT;
    private static final int HEADER_NAMES_TABLE_SIZE = 512;
    static final int NOT_FOUND = -1;
    private static final List<HpackHeaderField> STATIC_TABLE;
    static final int length = STATIC_TABLE.size();

    private static final class HeaderIndex {
        final int index;
        final CharSequence name;
        final CharSequence value;

        HeaderIndex(CharSequence charSequence, CharSequence charSequence2, int i10) {
            this.name = charSequence;
            this.value = charSequence2;
            this.index = i10;
        }
    }

    private static final class HeaderNameIndex {
        final boolean emptyValue;
        final int index;
        final CharSequence name;

        HeaderNameIndex(CharSequence charSequence, int i10, boolean z10) {
            this.name = charSequence;
            this.index = i10;
            this.emptyValue = z10;
        }
    }

    static {
        int i10 = 0;
        Http2Headers.PseudoHeaderName pseudoHeaderName = Http2Headers.PseudoHeaderName.PATH;
        Http2Headers.PseudoHeaderName pseudoHeaderName2 = Http2Headers.PseudoHeaderName.SCHEME;
        Http2Headers.PseudoHeaderName pseudoHeaderName3 = Http2Headers.PseudoHeaderName.STATUS;
        int i11 = 18;
        List<HpackHeaderField> asList = Arrays.asList(new HpackHeaderField[]{newEmptyPseudoHeaderField(Http2Headers.PseudoHeaderName.AUTHORITY), newPseudoHeaderMethodField(HttpMethod.GET), newPseudoHeaderMethodField(HttpMethod.POST), newPseudoHeaderField(pseudoHeaderName, (String) b.K), newPseudoHeaderField(pseudoHeaderName, "/index.html"), newPseudoHeaderField(pseudoHeaderName2, (String) ProxyConfig.f15134c), newPseudoHeaderField(pseudoHeaderName2, "https"), newPseudoHeaderField(pseudoHeaderName3, HttpResponseStatus.OK.codeAsText()), newPseudoHeaderField(pseudoHeaderName3, HttpResponseStatus.NO_CONTENT.codeAsText()), newPseudoHeaderField(pseudoHeaderName3, HttpResponseStatus.PARTIAL_CONTENT.codeAsText()), newPseudoHeaderField(pseudoHeaderName3, HttpResponseStatus.NOT_MODIFIED.codeAsText()), newPseudoHeaderField(pseudoHeaderName3, HttpResponseStatus.BAD_REQUEST.codeAsText()), newPseudoHeaderField(pseudoHeaderName3, HttpResponseStatus.NOT_FOUND.codeAsText()), newPseudoHeaderField(pseudoHeaderName3, HttpResponseStatus.INTERNAL_SERVER_ERROR.codeAsText()), newEmptyHeaderField(HttpHeaderNames.ACCEPT_CHARSET), newHeaderField(HttpHeaderNames.ACCEPT_ENCODING, "gzip, deflate"), newEmptyHeaderField(HttpHeaderNames.ACCEPT_LANGUAGE), newEmptyHeaderField(HttpHeaderNames.ACCEPT_RANGES), newEmptyHeaderField(HttpHeaderNames.ACCEPT), newEmptyHeaderField(HttpHeaderNames.ACCESS_CONTROL_ALLOW_ORIGIN), newEmptyHeaderField(HttpHeaderNames.AGE), newEmptyHeaderField(HttpHeaderNames.ALLOW), newEmptyHeaderField(HttpHeaderNames.AUTHORIZATION), newEmptyHeaderField(HttpHeaderNames.CACHE_CONTROL), newEmptyHeaderField(HttpHeaderNames.CONTENT_DISPOSITION), newEmptyHeaderField(HttpHeaderNames.CONTENT_ENCODING), newEmptyHeaderField(HttpHeaderNames.CONTENT_LANGUAGE), newEmptyHeaderField(HttpHeaderNames.CONTENT_LENGTH), newEmptyHeaderField(HttpHeaderNames.CONTENT_LOCATION), newEmptyHeaderField(HttpHeaderNames.CONTENT_RANGE), newEmptyHeaderField(HttpHeaderNames.CONTENT_TYPE), newEmptyHeaderField(HttpHeaderNames.COOKIE), newEmptyHeaderField(HttpHeaderNames.DATE), newEmptyHeaderField(HttpHeaderNames.ETAG), newEmptyHeaderField(HttpHeaderNames.EXPECT), newEmptyHeaderField(HttpHeaderNames.EXPIRES), newEmptyHeaderField(HttpHeaderNames.FROM), newEmptyHeaderField(HttpHeaderNames.HOST), newEmptyHeaderField(HttpHeaderNames.IF_MATCH), newEmptyHeaderField(HttpHeaderNames.IF_MODIFIED_SINCE), newEmptyHeaderField(HttpHeaderNames.IF_NONE_MATCH), newEmptyHeaderField(HttpHeaderNames.IF_RANGE), newEmptyHeaderField(HttpHeaderNames.IF_UNMODIFIED_SINCE), newEmptyHeaderField(HttpHeaderNames.LAST_MODIFIED), newEmptyHeaderField("link"), newEmptyHeaderField(HttpHeaderNames.LOCATION), newEmptyHeaderField(HttpHeaderNames.MAX_FORWARDS), newEmptyHeaderField(HttpHeaderNames.PROXY_AUTHENTICATE), newEmptyHeaderField(HttpHeaderNames.PROXY_AUTHORIZATION), newEmptyHeaderField(HttpHeaderNames.RANGE), newEmptyHeaderField(HttpHeaderNames.REFERER), newEmptyHeaderField("refresh"), newEmptyHeaderField(HttpHeaderNames.RETRY_AFTER), newEmptyHeaderField(HttpHeaderNames.SERVER), newEmptyHeaderField(HttpHeaderNames.SET_COOKIE), newEmptyHeaderField("strict-transport-security"), newEmptyHeaderField(HttpHeaderNames.TRANSFER_ENCODING), newEmptyHeaderField(HttpHeaderNames.USER_AGENT), newEmptyHeaderField(HttpHeaderNames.VARY), newEmptyHeaderField(HttpHeaderNames.VIA), newEmptyHeaderField(HttpHeaderNames.WWW_AUTHENTICATE)});
        STATIC_TABLE = asList;
        if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            i11 = 22;
        }
        HEADER_NAMES_TABLE_SHIFT = i11;
        int size = asList.size();
        while (size > 0) {
            HpackHeaderField entry = getEntry(size);
            int headerNameBucket = headerNameBucket(entry.name);
            HeaderNameIndex[] headerNameIndexArr = HEADER_NAMES;
            HeaderNameIndex headerNameIndex = headerNameIndexArr[headerNameBucket];
            if (headerNameIndex == null || HpackUtil.equalsVariableTime(headerNameIndex.name, entry.name)) {
                headerNameIndexArr[headerNameBucket] = new HeaderNameIndex(entry.name, size, entry.value.length() == 0);
                size--;
            } else {
                throw new IllegalStateException("Hash bucket collision between " + headerNameIndex.name + " and " + entry.name);
            }
        }
        if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            i10 = 6;
        }
        HEADERS_WITH_NON_EMPTY_VALUES_TABLE_SHIFT = i10;
        for (int size2 = STATIC_TABLE.size(); size2 > 0; size2--) {
            HpackHeaderField entry2 = getEntry(size2);
            if (entry2.value.length() > 0) {
                int headerBucket = headerBucket(entry2.value);
                HeaderIndex[] headerIndexArr = HEADERS_WITH_NON_EMPTY_VALUES;
                HeaderIndex headerIndex = headerIndexArr[headerBucket];
                if (headerIndex == null) {
                    headerIndexArr[headerBucket] = new HeaderIndex(entry2.name, entry2.value, size2);
                } else {
                    throw new IllegalStateException("Hash bucket collision between " + headerIndex.value + " and " + entry2.value);
                }
            }
        }
    }

    private HpackStaticTable() {
    }

    private static int bucket(CharSequence charSequence, int i10, int i11) {
        return (AsciiString.hashCode(charSequence) >> i10) & i11;
    }

    static HpackHeaderField getEntry(int i10) {
        return STATIC_TABLE.get(i10 - 1);
    }

    private static HeaderNameIndex getEntry(CharSequence charSequence) {
        HeaderNameIndex headerNameIndex = HEADER_NAMES[headerNameBucket(charSequence)];
        if (headerNameIndex == null) {
            return null;
        }
        if (HpackUtil.equalsVariableTime(headerNameIndex.name, charSequence)) {
            return headerNameIndex;
        }
        return null;
    }

    static int getIndex(CharSequence charSequence) {
        HeaderNameIndex entry = getEntry(charSequence);
        if (entry == null) {
            return -1;
        }
        return entry.index;
    }

    static int getIndexInsensitive(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence2.length() == 0) {
            HeaderNameIndex entry = getEntry(charSequence);
            if (entry == null || !entry.emptyValue) {
                return -1;
            }
            return entry.index;
        }
        HeaderIndex headerIndex = HEADERS_WITH_NON_EMPTY_VALUES[headerBucket(charSequence2)];
        if (headerIndex != null && HpackUtil.equalsVariableTime(headerIndex.name, charSequence) && HpackUtil.equalsVariableTime(headerIndex.value, charSequence2)) {
            return headerIndex.index;
        }
        return -1;
    }

    private static int headerBucket(CharSequence charSequence) {
        return bucket(charSequence, HEADERS_WITH_NON_EMPTY_VALUES_TABLE_SHIFT, 63);
    }

    private static int headerNameBucket(CharSequence charSequence) {
        return bucket(charSequence, HEADER_NAMES_TABLE_SHIFT, FrameMetricsAggregator.f8108u);
    }

    private static HpackHeaderField newEmptyHeaderField(AsciiString asciiString) {
        return new HpackHeaderField(asciiString, AsciiString.EMPTY_STRING);
    }

    private static HpackHeaderField newEmptyHeaderField(String str) {
        return new HpackHeaderField(AsciiString.cached(str), AsciiString.EMPTY_STRING);
    }

    private static HpackHeaderField newEmptyPseudoHeaderField(Http2Headers.PseudoHeaderName pseudoHeaderName) {
        return new HpackHeaderField(pseudoHeaderName.value(), AsciiString.EMPTY_STRING);
    }

    private static HpackHeaderField newHeaderField(AsciiString asciiString, String str) {
        return new HpackHeaderField(asciiString, AsciiString.cached(str));
    }

    private static HpackHeaderField newPseudoHeaderField(Http2Headers.PseudoHeaderName pseudoHeaderName, AsciiString asciiString) {
        return new HpackHeaderField(pseudoHeaderName.value(), asciiString);
    }

    private static HpackHeaderField newPseudoHeaderField(Http2Headers.PseudoHeaderName pseudoHeaderName, String str) {
        return new HpackHeaderField(pseudoHeaderName.value(), AsciiString.cached(str));
    }

    private static HpackHeaderField newPseudoHeaderMethodField(HttpMethod httpMethod) {
        return new HpackHeaderField(Http2Headers.PseudoHeaderName.METHOD.value(), httpMethod.asciiName());
    }
}
