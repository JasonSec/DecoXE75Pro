package com.fasterxml.jackson.core.filter;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.util.JsonParserDelegate;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

public class FilteringParserDelegate extends JsonParserDelegate {
    protected boolean _allowMultipleMatches;
    protected JsonToken _currToken;
    protected TokenFilterContext _exposedContext;
    protected TokenFilterContext _headContext;
    @Deprecated
    protected boolean _includeImmediateParent;
    protected boolean _includePath;
    protected TokenFilter _itemFilter;
    protected JsonToken _lastClearedToken;
    protected int _matchCount;
    protected TokenFilter rootFilter;

    public FilteringParserDelegate(JsonParser jsonParser, TokenFilter tokenFilter, boolean z10, boolean z11) {
        super(jsonParser);
        this.rootFilter = tokenFilter;
        this._itemFilter = tokenFilter;
        this._headContext = TokenFilterContext.createRootContext(tokenFilter);
        this._includePath = z10;
        this._allowMultipleMatches = z11;
    }

    private JsonToken _nextBuffered(TokenFilterContext tokenFilterContext) throws IOException {
        this._exposedContext = tokenFilterContext;
        JsonToken nextTokenToRead = tokenFilterContext.nextTokenToRead();
        if (nextTokenToRead != null) {
            return nextTokenToRead;
        }
        while (tokenFilterContext != this._headContext) {
            tokenFilterContext = this._exposedContext.findChildOf(tokenFilterContext);
            this._exposedContext = tokenFilterContext;
            if (tokenFilterContext != null) {
                JsonToken nextTokenToRead2 = tokenFilterContext.nextTokenToRead();
                if (nextTokenToRead2 != null) {
                    return nextTokenToRead2;
                }
            } else {
                throw _constructError("Unexpected problem: chain of filtered context broken");
            }
        }
        throw _constructError("Internal error: failed to locate expected buffered tokens");
    }

    /* access modifiers changed from: protected */
    public JsonStreamContext _filterContext() {
        TokenFilterContext tokenFilterContext = this._exposedContext;
        return tokenFilterContext != null ? tokenFilterContext : this._headContext;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x003e, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0084, code lost:
        r1 = r6._headContext.createChildArrayContext(r1, true);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.fasterxml.jackson.core.JsonToken _nextToken2() throws java.io.IOException {
        /*
            r6 = this;
        L_0x0000:
            com.fasterxml.jackson.core.JsonParser r0 = r6.delegate
            com.fasterxml.jackson.core.JsonToken r0 = r0.nextToken()
            if (r0 != 0) goto L_0x000b
            r6._currToken = r0
            return r0
        L_0x000b:
            int r1 = r0.id()
            r2 = 0
            r3 = 1
            if (r1 == r3) goto L_0x00e1
            r4 = 2
            if (r1 == r4) goto L_0x00b9
            r4 = 3
            if (r1 == r4) goto L_0x007e
            r2 = 4
            if (r1 == r2) goto L_0x00b9
            r2 = 5
            if (r1 == r2) goto L_0x003f
            com.fasterxml.jackson.core.filter.TokenFilter r1 = r6._itemFilter
            com.fasterxml.jackson.core.filter.TokenFilter r2 = com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL
            if (r1 != r2) goto L_0x0028
            r6._currToken = r0
            return r0
        L_0x0028:
            if (r1 == 0) goto L_0x0000
            com.fasterxml.jackson.core.filter.TokenFilterContext r3 = r6._headContext
            com.fasterxml.jackson.core.filter.TokenFilter r1 = r3.checkValue(r1)
            if (r1 == r2) goto L_0x003c
            if (r1 == 0) goto L_0x0000
            com.fasterxml.jackson.core.JsonParser r2 = r6.delegate
            boolean r1 = r1.includeValue(r2)
            if (r1 == 0) goto L_0x0000
        L_0x003c:
            r6._currToken = r0
            return r0
        L_0x003f:
            com.fasterxml.jackson.core.JsonParser r1 = r6.delegate
            java.lang.String r1 = r1.getCurrentName()
            com.fasterxml.jackson.core.filter.TokenFilterContext r2 = r6._headContext
            com.fasterxml.jackson.core.filter.TokenFilter r2 = r2.setFieldName(r1)
            com.fasterxml.jackson.core.filter.TokenFilter r3 = com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL
            if (r2 != r3) goto L_0x0054
            r6._itemFilter = r2
        L_0x0051:
            r6._currToken = r0
            return r0
        L_0x0054:
            if (r2 != 0) goto L_0x005d
        L_0x0056:
            com.fasterxml.jackson.core.JsonParser r0 = r6.delegate
            r0.nextToken()
            goto L_0x00f0
        L_0x005d:
            com.fasterxml.jackson.core.filter.TokenFilter r1 = r2.includeProperty(r1)
            if (r1 != 0) goto L_0x0064
            goto L_0x0056
        L_0x0064:
            r6._itemFilter = r1
            if (r1 != r3) goto L_0x006f
            boolean r1 = r6._includePath
            if (r1 == 0) goto L_0x0000
            r6._currToken = r0
            return r0
        L_0x006f:
            boolean r0 = r6._includePath
            if (r0 == 0) goto L_0x0000
            com.fasterxml.jackson.core.filter.TokenFilterContext r0 = r6._headContext
            com.fasterxml.jackson.core.JsonToken r0 = r6._nextTokenWithBuffering(r0)
            if (r0 == 0) goto L_0x0000
            r6._currToken = r0
            return r0
        L_0x007e:
            com.fasterxml.jackson.core.filter.TokenFilter r1 = r6._itemFilter
            com.fasterxml.jackson.core.filter.TokenFilter r4 = com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL
            if (r1 != r4) goto L_0x008d
        L_0x0084:
            com.fasterxml.jackson.core.filter.TokenFilterContext r2 = r6._headContext
            com.fasterxml.jackson.core.filter.TokenFilterContext r1 = r2.createChildArrayContext(r1, r3)
        L_0x008a:
            r6._headContext = r1
            goto L_0x0051
        L_0x008d:
            if (r1 != 0) goto L_0x0090
            goto L_0x00f0
        L_0x0090:
            com.fasterxml.jackson.core.filter.TokenFilterContext r5 = r6._headContext
            com.fasterxml.jackson.core.filter.TokenFilter r1 = r5.checkValue(r1)
            if (r1 != 0) goto L_0x0099
            goto L_0x00f0
        L_0x0099:
            if (r1 == r4) goto L_0x009f
            com.fasterxml.jackson.core.filter.TokenFilter r1 = r1.filterStartArray()
        L_0x009f:
            r6._itemFilter = r1
            if (r1 != r4) goto L_0x00a4
            goto L_0x0084
        L_0x00a4:
            com.fasterxml.jackson.core.filter.TokenFilterContext r0 = r6._headContext
            com.fasterxml.jackson.core.filter.TokenFilterContext r0 = r0.createChildArrayContext(r1, r2)
            r6._headContext = r0
            boolean r1 = r6._includePath
            if (r1 == 0) goto L_0x0000
            com.fasterxml.jackson.core.JsonToken r0 = r6._nextTokenWithBuffering(r0)
            if (r0 == 0) goto L_0x0000
            r6._currToken = r0
            return r0
        L_0x00b9:
            com.fasterxml.jackson.core.filter.TokenFilterContext r1 = r6._headContext
            boolean r1 = r1.isStartHandled()
            com.fasterxml.jackson.core.filter.TokenFilterContext r2 = r6._headContext
            com.fasterxml.jackson.core.filter.TokenFilter r2 = r2.getFilter()
            if (r2 == 0) goto L_0x00ce
            com.fasterxml.jackson.core.filter.TokenFilter r3 = com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL
            if (r2 == r3) goto L_0x00ce
            r2.filterFinishArray()
        L_0x00ce:
            com.fasterxml.jackson.core.filter.TokenFilterContext r2 = r6._headContext
            com.fasterxml.jackson.core.filter.TokenFilterContext r2 = r2.getParent()
            r6._headContext = r2
            com.fasterxml.jackson.core.filter.TokenFilter r2 = r2.getFilter()
            r6._itemFilter = r2
            if (r1 == 0) goto L_0x0000
            r6._currToken = r0
            return r0
        L_0x00e1:
            com.fasterxml.jackson.core.filter.TokenFilter r1 = r6._itemFilter
            com.fasterxml.jackson.core.filter.TokenFilter r4 = com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL
            if (r1 != r4) goto L_0x00ee
        L_0x00e7:
            com.fasterxml.jackson.core.filter.TokenFilterContext r2 = r6._headContext
            com.fasterxml.jackson.core.filter.TokenFilterContext r1 = r2.createChildObjectContext(r1, r3)
            goto L_0x008a
        L_0x00ee:
            if (r1 != 0) goto L_0x00f7
        L_0x00f0:
            com.fasterxml.jackson.core.JsonParser r0 = r6.delegate
            r0.skipChildren()
            goto L_0x0000
        L_0x00f7:
            com.fasterxml.jackson.core.filter.TokenFilterContext r5 = r6._headContext
            com.fasterxml.jackson.core.filter.TokenFilter r1 = r5.checkValue(r1)
            if (r1 != 0) goto L_0x0100
            goto L_0x00f0
        L_0x0100:
            if (r1 == r4) goto L_0x0106
            com.fasterxml.jackson.core.filter.TokenFilter r1 = r1.filterStartObject()
        L_0x0106:
            r6._itemFilter = r1
            if (r1 != r4) goto L_0x010b
            goto L_0x00e7
        L_0x010b:
            com.fasterxml.jackson.core.filter.TokenFilterContext r0 = r6._headContext
            com.fasterxml.jackson.core.filter.TokenFilterContext r0 = r0.createChildObjectContext(r1, r2)
            r6._headContext = r0
            boolean r1 = r6._includePath
            if (r1 == 0) goto L_0x0000
            com.fasterxml.jackson.core.JsonToken r0 = r6._nextTokenWithBuffering(r0)
            if (r0 == 0) goto L_0x0000
            r6._currToken = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.filter.FilteringParserDelegate._nextToken2():com.fasterxml.jackson.core.JsonToken");
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0040, code lost:
        return _nextBuffered(r6);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.fasterxml.jackson.core.JsonToken _nextTokenWithBuffering(com.fasterxml.jackson.core.filter.TokenFilterContext r6) throws java.io.IOException {
        /*
            r5 = this;
        L_0x0000:
            com.fasterxml.jackson.core.JsonParser r0 = r5.delegate
            com.fasterxml.jackson.core.JsonToken r0 = r0.nextToken()
            if (r0 != 0) goto L_0x0009
            return r0
        L_0x0009:
            int r1 = r0.id()
            r2 = 0
            r3 = 1
            if (r1 == r3) goto L_0x00d7
            r4 = 2
            if (r1 == r4) goto L_0x009f
            r4 = 3
            if (r1 == r4) goto L_0x0070
            r4 = 4
            if (r1 == r4) goto L_0x009f
            r0 = 5
            if (r1 == r0) goto L_0x0041
            com.fasterxml.jackson.core.filter.TokenFilter r0 = r5._itemFilter
            com.fasterxml.jackson.core.filter.TokenFilter r1 = com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL
            if (r0 != r1) goto L_0x0028
            com.fasterxml.jackson.core.JsonToken r6 = r5._nextBuffered(r6)
            return r6
        L_0x0028:
            if (r0 == 0) goto L_0x0000
            com.fasterxml.jackson.core.filter.TokenFilterContext r2 = r5._headContext
            com.fasterxml.jackson.core.filter.TokenFilter r0 = r2.checkValue(r0)
            if (r0 == r1) goto L_0x003c
            if (r0 == 0) goto L_0x0000
            com.fasterxml.jackson.core.JsonParser r1 = r5.delegate
            boolean r0 = r0.includeValue(r1)
            if (r0 == 0) goto L_0x0000
        L_0x003c:
            com.fasterxml.jackson.core.JsonToken r6 = r5._nextBuffered(r6)
            return r6
        L_0x0041:
            com.fasterxml.jackson.core.JsonParser r0 = r5.delegate
            java.lang.String r0 = r0.getCurrentName()
            com.fasterxml.jackson.core.filter.TokenFilterContext r1 = r5._headContext
            com.fasterxml.jackson.core.filter.TokenFilter r1 = r1.setFieldName(r0)
            com.fasterxml.jackson.core.filter.TokenFilter r2 = com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL
            if (r1 != r2) goto L_0x0058
            r5._itemFilter = r1
        L_0x0053:
            com.fasterxml.jackson.core.JsonToken r6 = r5._nextBuffered(r6)
            return r6
        L_0x0058:
            if (r1 != 0) goto L_0x0060
        L_0x005a:
            com.fasterxml.jackson.core.JsonParser r0 = r5.delegate
            r0.nextToken()
            goto L_0x007a
        L_0x0060:
            com.fasterxml.jackson.core.filter.TokenFilter r0 = r1.includeProperty(r0)
            if (r0 != 0) goto L_0x0067
            goto L_0x005a
        L_0x0067:
            r5._itemFilter = r0
            if (r0 != r2) goto L_0x0000
            com.fasterxml.jackson.core.JsonToken r6 = r5._nextBuffered(r6)
            return r6
        L_0x0070:
            com.fasterxml.jackson.core.filter.TokenFilterContext r0 = r5._headContext
            com.fasterxml.jackson.core.filter.TokenFilter r1 = r5._itemFilter
            com.fasterxml.jackson.core.filter.TokenFilter r0 = r0.checkValue(r1)
            if (r0 != 0) goto L_0x0080
        L_0x007a:
            com.fasterxml.jackson.core.JsonParser r0 = r5.delegate
            r0.skipChildren()
            goto L_0x0000
        L_0x0080:
            com.fasterxml.jackson.core.filter.TokenFilter r1 = com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL
            if (r0 == r1) goto L_0x0088
            com.fasterxml.jackson.core.filter.TokenFilter r0 = r0.filterStartArray()
        L_0x0088:
            r5._itemFilter = r0
            if (r0 != r1) goto L_0x0095
            com.fasterxml.jackson.core.filter.TokenFilterContext r1 = r5._headContext
            com.fasterxml.jackson.core.filter.TokenFilterContext r0 = r1.createChildArrayContext(r0, r3)
        L_0x0092:
            r5._headContext = r0
            goto L_0x0053
        L_0x0095:
            com.fasterxml.jackson.core.filter.TokenFilterContext r1 = r5._headContext
            com.fasterxml.jackson.core.filter.TokenFilterContext r0 = r1.createChildArrayContext(r0, r2)
        L_0x009b:
            r5._headContext = r0
            goto L_0x0000
        L_0x009f:
            com.fasterxml.jackson.core.filter.TokenFilterContext r1 = r5._headContext
            com.fasterxml.jackson.core.filter.TokenFilter r1 = r1.getFilter()
            if (r1 == 0) goto L_0x00ae
            com.fasterxml.jackson.core.filter.TokenFilter r4 = com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL
            if (r1 == r4) goto L_0x00ae
            r1.filterFinishArray()
        L_0x00ae:
            com.fasterxml.jackson.core.filter.TokenFilterContext r1 = r5._headContext
            if (r1 != r6) goto L_0x00b4
            r4 = r3
            goto L_0x00b5
        L_0x00b4:
            r4 = r2
        L_0x00b5:
            if (r4 == 0) goto L_0x00be
            boolean r1 = r1.isStartHandled()
            if (r1 == 0) goto L_0x00be
            r2 = r3
        L_0x00be:
            com.fasterxml.jackson.core.filter.TokenFilterContext r1 = r5._headContext
            com.fasterxml.jackson.core.filter.TokenFilterContext r1 = r1.getParent()
            r5._headContext = r1
            com.fasterxml.jackson.core.filter.TokenFilter r1 = r1.getFilter()
            r5._itemFilter = r1
            if (r2 == 0) goto L_0x00cf
            return r0
        L_0x00cf:
            if (r4 != 0) goto L_0x00d5
            com.fasterxml.jackson.core.filter.TokenFilterContext r0 = r5._headContext
            if (r0 != r6) goto L_0x0000
        L_0x00d5:
            r6 = 0
            return r6
        L_0x00d7:
            com.fasterxml.jackson.core.filter.TokenFilter r1 = r5._itemFilter
            com.fasterxml.jackson.core.filter.TokenFilter r4 = com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL
            if (r1 != r4) goto L_0x00e6
            com.fasterxml.jackson.core.filter.TokenFilterContext r6 = r5._headContext
            com.fasterxml.jackson.core.filter.TokenFilterContext r6 = r6.createChildObjectContext(r1, r3)
            r5._headContext = r6
            return r0
        L_0x00e6:
            if (r1 != 0) goto L_0x00e9
            goto L_0x007a
        L_0x00e9:
            com.fasterxml.jackson.core.filter.TokenFilterContext r0 = r5._headContext
            com.fasterxml.jackson.core.filter.TokenFilter r0 = r0.checkValue(r1)
            if (r0 != 0) goto L_0x00f2
            goto L_0x007a
        L_0x00f2:
            if (r0 == r4) goto L_0x00f8
            com.fasterxml.jackson.core.filter.TokenFilter r0 = r0.filterStartObject()
        L_0x00f8:
            r5._itemFilter = r0
            com.fasterxml.jackson.core.filter.TokenFilterContext r1 = r5._headContext
            if (r0 != r4) goto L_0x0103
            com.fasterxml.jackson.core.filter.TokenFilterContext r0 = r1.createChildObjectContext(r0, r3)
            goto L_0x0092
        L_0x0103:
            com.fasterxml.jackson.core.filter.TokenFilterContext r0 = r1.createChildObjectContext(r0, r2)
            goto L_0x009b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.filter.FilteringParserDelegate._nextTokenWithBuffering(com.fasterxml.jackson.core.filter.TokenFilterContext):com.fasterxml.jackson.core.JsonToken");
    }

    public void clearCurrentToken() {
        JsonToken jsonToken = this._currToken;
        if (jsonToken != null) {
            this._lastClearedToken = jsonToken;
            this._currToken = null;
        }
    }

    public JsonToken currentToken() {
        return this._currToken;
    }

    public final int currentTokenId() {
        JsonToken jsonToken = this._currToken;
        if (jsonToken == null) {
            return 0;
        }
        return jsonToken.id();
    }

    public BigInteger getBigIntegerValue() throws IOException {
        return this.delegate.getBigIntegerValue();
    }

    public byte[] getBinaryValue(Base64Variant base64Variant) throws IOException {
        return this.delegate.getBinaryValue(base64Variant);
    }

    public boolean getBooleanValue() throws IOException {
        return this.delegate.getBooleanValue();
    }

    public byte getByteValue() throws IOException {
        return this.delegate.getByteValue();
    }

    public JsonLocation getCurrentLocation() {
        return this.delegate.getCurrentLocation();
    }

    public String getCurrentName() throws IOException {
        JsonStreamContext _filterContext = _filterContext();
        JsonToken jsonToken = this._currToken;
        if (jsonToken != JsonToken.START_OBJECT && jsonToken != JsonToken.START_ARRAY) {
            return _filterContext.getCurrentName();
        }
        JsonStreamContext parent = _filterContext.getParent();
        if (parent == null) {
            return null;
        }
        return parent.getCurrentName();
    }

    public JsonToken getCurrentToken() {
        return this._currToken;
    }

    public final int getCurrentTokenId() {
        JsonToken jsonToken = this._currToken;
        if (jsonToken == null) {
            return 0;
        }
        return jsonToken.id();
    }

    public BigDecimal getDecimalValue() throws IOException {
        return this.delegate.getDecimalValue();
    }

    public double getDoubleValue() throws IOException {
        return this.delegate.getDoubleValue();
    }

    public Object getEmbeddedObject() throws IOException {
        return this.delegate.getEmbeddedObject();
    }

    public TokenFilter getFilter() {
        return this.rootFilter;
    }

    public float getFloatValue() throws IOException {
        return this.delegate.getFloatValue();
    }

    public int getIntValue() throws IOException {
        return this.delegate.getIntValue();
    }

    public JsonToken getLastClearedToken() {
        return this._lastClearedToken;
    }

    public long getLongValue() throws IOException {
        return this.delegate.getLongValue();
    }

    public int getMatchCount() {
        return this._matchCount;
    }

    public JsonParser.NumberType getNumberType() throws IOException {
        return this.delegate.getNumberType();
    }

    public Number getNumberValue() throws IOException {
        return this.delegate.getNumberValue();
    }

    public JsonStreamContext getParsingContext() {
        return _filterContext();
    }

    public short getShortValue() throws IOException {
        return this.delegate.getShortValue();
    }

    public String getText() throws IOException {
        return this.delegate.getText();
    }

    public char[] getTextCharacters() throws IOException {
        return this.delegate.getTextCharacters();
    }

    public int getTextLength() throws IOException {
        return this.delegate.getTextLength();
    }

    public int getTextOffset() throws IOException {
        return this.delegate.getTextOffset();
    }

    public JsonLocation getTokenLocation() {
        return this.delegate.getTokenLocation();
    }

    public boolean getValueAsBoolean() throws IOException {
        return this.delegate.getValueAsBoolean();
    }

    public boolean getValueAsBoolean(boolean z10) throws IOException {
        return this.delegate.getValueAsBoolean(z10);
    }

    public double getValueAsDouble() throws IOException {
        return this.delegate.getValueAsDouble();
    }

    public double getValueAsDouble(double d10) throws IOException {
        return this.delegate.getValueAsDouble(d10);
    }

    public int getValueAsInt() throws IOException {
        return this.delegate.getValueAsInt();
    }

    public int getValueAsInt(int i10) throws IOException {
        return this.delegate.getValueAsInt(i10);
    }

    public long getValueAsLong() throws IOException {
        return this.delegate.getValueAsLong();
    }

    public long getValueAsLong(long j10) throws IOException {
        return this.delegate.getValueAsLong(j10);
    }

    public String getValueAsString() throws IOException {
        return this.delegate.getValueAsString();
    }

    public String getValueAsString(String str) throws IOException {
        return this.delegate.getValueAsString(str);
    }

    public boolean hasCurrentToken() {
        return this._currToken != null;
    }

    public boolean hasTextCharacters() {
        return this.delegate.hasTextCharacters();
    }

    public final boolean hasToken(JsonToken jsonToken) {
        return this._currToken == jsonToken;
    }

    public boolean hasTokenId(int i10) {
        JsonToken jsonToken = this._currToken;
        return jsonToken == null ? i10 == 0 : jsonToken.id() == i10;
    }

    public boolean isExpectedStartArrayToken() {
        return this._currToken == JsonToken.START_ARRAY;
    }

    public boolean isExpectedStartObjectToken() {
        return this._currToken == JsonToken.START_OBJECT;
    }

    public JsonToken nextToken() throws IOException {
        JsonToken nextToken;
        JsonToken _nextTokenWithBuffering;
        TokenFilterContext createChildObjectContext;
        JsonToken _nextTokenWithBuffering2;
        TokenFilter includeProperty;
        JsonToken _nextTokenWithBuffering3;
        TokenFilter checkValue;
        JsonToken jsonToken;
        if (!this._allowMultipleMatches && (jsonToken = this._currToken) != null && this._exposedContext == null) {
            if (jsonToken.isStructEnd() && this._headContext.isStartHandled()) {
                this._currToken = null;
                return null;
            } else if (this._currToken.isScalarValue() && !this._headContext.isStartHandled() && !this._includePath && this._itemFilter == TokenFilter.INCLUDE_ALL) {
                this._currToken = null;
                return null;
            }
        }
        TokenFilterContext tokenFilterContext = this._exposedContext;
        if (tokenFilterContext != null) {
            do {
                JsonToken nextTokenToRead = tokenFilterContext.nextTokenToRead();
                if (nextTokenToRead != null) {
                    this._currToken = nextTokenToRead;
                    return nextTokenToRead;
                }
                TokenFilterContext tokenFilterContext2 = this._headContext;
                if (tokenFilterContext == tokenFilterContext2) {
                    this._exposedContext = null;
                    if (tokenFilterContext.inArray()) {
                        nextToken = this.delegate.getCurrentToken();
                        this._currToken = nextToken;
                        return nextToken;
                    }
                } else {
                    tokenFilterContext = tokenFilterContext2.findChildOf(tokenFilterContext);
                    this._exposedContext = tokenFilterContext;
                }
            } while (tokenFilterContext != null);
            throw _constructError("Unexpected problem: chain of filtered context broken");
        }
        nextToken = this.delegate.nextToken();
        if (nextToken == null) {
            this._currToken = nextToken;
            return nextToken;
        }
        int id2 = nextToken.id();
        if (id2 != 1) {
            if (id2 != 2) {
                if (id2 == 3) {
                    TokenFilter tokenFilter = this._itemFilter;
                    TokenFilter tokenFilter2 = TokenFilter.INCLUDE_ALL;
                    if (tokenFilter != tokenFilter2) {
                        if (!(tokenFilter == null || (tokenFilter = this._headContext.checkValue(tokenFilter)) == null)) {
                            if (tokenFilter != tokenFilter2) {
                                tokenFilter = tokenFilter.filterStartArray();
                            }
                            this._itemFilter = tokenFilter;
                            if (tokenFilter != tokenFilter2) {
                                TokenFilterContext createChildArrayContext = this._headContext.createChildArrayContext(tokenFilter, false);
                                this._headContext = createChildArrayContext;
                                if (this._includePath && (_nextTokenWithBuffering2 = _nextTokenWithBuffering(createChildArrayContext)) != null) {
                                    this._currToken = _nextTokenWithBuffering2;
                                    return _nextTokenWithBuffering2;
                                }
                                return _nextToken2();
                            }
                        }
                        this.delegate.skipChildren();
                        return _nextToken2();
                    }
                    createChildObjectContext = this._headContext.createChildArrayContext(tokenFilter, true);
                } else if (id2 != 4) {
                    if (id2 != 5) {
                        TokenFilter tokenFilter3 = this._itemFilter;
                        TokenFilter tokenFilter4 = TokenFilter.INCLUDE_ALL;
                        if (tokenFilter3 == tokenFilter4) {
                            this._currToken = nextToken;
                            return nextToken;
                        } else if (tokenFilter3 != null && ((checkValue = this._headContext.checkValue(tokenFilter3)) == tokenFilter4 || (checkValue != null && checkValue.includeValue(this.delegate)))) {
                            this._currToken = nextToken;
                            return nextToken;
                        }
                    } else {
                        String currentName = this.delegate.getCurrentName();
                        TokenFilter fieldName = this._headContext.setFieldName(currentName);
                        TokenFilter tokenFilter5 = TokenFilter.INCLUDE_ALL;
                        if (fieldName == tokenFilter5) {
                            this._itemFilter = fieldName;
                            if (!this._includePath && this._includeImmediateParent && !this._headContext.isStartHandled()) {
                                nextToken = this._headContext.nextTokenToRead();
                                this._exposedContext = this._headContext;
                            }
                            this._currToken = nextToken;
                            return nextToken;
                        } else if (fieldName == null || (includeProperty = fieldName.includeProperty(currentName)) == null) {
                            this.delegate.nextToken();
                            this.delegate.skipChildren();
                        } else {
                            this._itemFilter = includeProperty;
                            if (includeProperty == tokenFilter5 && this._includePath) {
                                this._currToken = nextToken;
                                return nextToken;
                            } else if (this._includePath && (_nextTokenWithBuffering3 = _nextTokenWithBuffering(this._headContext)) != null) {
                                this._currToken = _nextTokenWithBuffering3;
                                return _nextTokenWithBuffering3;
                            }
                        }
                    }
                    return _nextToken2();
                }
            }
            boolean isStartHandled = this._headContext.isStartHandled();
            TokenFilter filter = this._headContext.getFilter();
            if (!(filter == null || filter == TokenFilter.INCLUDE_ALL)) {
                filter.filterFinishArray();
            }
            TokenFilterContext parent = this._headContext.getParent();
            this._headContext = parent;
            this._itemFilter = parent.getFilter();
            if (isStartHandled) {
                this._currToken = nextToken;
                return nextToken;
            }
            return _nextToken2();
        }
        TokenFilter tokenFilter6 = this._itemFilter;
        TokenFilter tokenFilter7 = TokenFilter.INCLUDE_ALL;
        if (tokenFilter6 != tokenFilter7) {
            if (!(tokenFilter6 == null || (tokenFilter6 = this._headContext.checkValue(tokenFilter6)) == null)) {
                if (tokenFilter6 != tokenFilter7) {
                    tokenFilter6 = tokenFilter6.filterStartObject();
                }
                this._itemFilter = tokenFilter6;
                if (tokenFilter6 != tokenFilter7) {
                    TokenFilterContext createChildObjectContext2 = this._headContext.createChildObjectContext(tokenFilter6, false);
                    this._headContext = createChildObjectContext2;
                    if (this._includePath && (_nextTokenWithBuffering = _nextTokenWithBuffering(createChildObjectContext2)) != null) {
                        this._currToken = _nextTokenWithBuffering;
                        return _nextTokenWithBuffering;
                    }
                    return _nextToken2();
                }
            }
            this.delegate.skipChildren();
            return _nextToken2();
        }
        createChildObjectContext = this._headContext.createChildObjectContext(tokenFilter6, true);
        this._headContext = createChildObjectContext;
        this._currToken = nextToken;
        return nextToken;
    }

    public JsonToken nextValue() throws IOException {
        JsonToken nextToken = nextToken();
        return nextToken == JsonToken.FIELD_NAME ? nextToken() : nextToken;
    }

    public void overrideCurrentName(String str) {
        throw new UnsupportedOperationException("Can not currently override name during filtering read");
    }

    public int readBinaryValue(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
        return this.delegate.readBinaryValue(base64Variant, outputStream);
    }

    public JsonParser skipChildren() throws IOException {
        JsonToken jsonToken = this._currToken;
        if (jsonToken != JsonToken.START_OBJECT && jsonToken != JsonToken.START_ARRAY) {
            return this;
        }
        int i10 = 1;
        while (true) {
            JsonToken nextToken = nextToken();
            if (nextToken == null) {
                return this;
            }
            if (nextToken.isStructStart()) {
                i10++;
            } else if (nextToken.isStructEnd() && i10 - 1 == 0) {
                return this;
            }
        }
    }
}
