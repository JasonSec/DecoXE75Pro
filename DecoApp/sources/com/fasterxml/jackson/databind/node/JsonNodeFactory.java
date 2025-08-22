package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.databind.util.RawValue;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

public class JsonNodeFactory implements Serializable, JsonNodeCreator {
    private static final JsonNodeFactory decimalsAsIs = new JsonNodeFactory(true);
    private static final JsonNodeFactory decimalsNormalized;
    public static final JsonNodeFactory instance;
    private static final long serialVersionUID = 1;
    private final boolean _cfgBigDecimalExact;

    static {
        JsonNodeFactory jsonNodeFactory = new JsonNodeFactory(false);
        decimalsNormalized = jsonNodeFactory;
        instance = jsonNodeFactory;
    }

    protected JsonNodeFactory() {
        this(false);
    }

    public JsonNodeFactory(boolean z10) {
        this._cfgBigDecimalExact = z10;
    }

    public static JsonNodeFactory withExactBigDecimals(boolean z10) {
        return z10 ? decimalsAsIs : decimalsNormalized;
    }

    /* access modifiers changed from: protected */
    public boolean _inIntRange(long j10) {
        return ((long) ((int) j10)) == j10;
    }

    public ArrayNode arrayNode() {
        return new ArrayNode(this);
    }

    public ArrayNode arrayNode(int i10) {
        return new ArrayNode(this, i10);
    }

    public BinaryNode binaryNode(byte[] bArr) {
        return BinaryNode.valueOf(bArr);
    }

    public BinaryNode binaryNode(byte[] bArr, int i10, int i11) {
        return BinaryNode.valueOf(bArr, i10, i11);
    }

    public BooleanNode booleanNode(boolean z10) {
        return z10 ? BooleanNode.getTrue() : BooleanNode.getFalse();
    }

    public NullNode nullNode() {
        return NullNode.getInstance();
    }

    public NumericNode numberNode(byte b10) {
        return IntNode.valueOf(b10);
    }

    public NumericNode numberNode(double d10) {
        return DoubleNode.valueOf(d10);
    }

    public NumericNode numberNode(float f10) {
        return FloatNode.valueOf(f10);
    }

    public NumericNode numberNode(int i10) {
        return IntNode.valueOf(i10);
    }

    public NumericNode numberNode(long j10) {
        return LongNode.valueOf(j10);
    }

    public NumericNode numberNode(BigDecimal bigDecimal) {
        return this._cfgBigDecimalExact ? DecimalNode.valueOf(bigDecimal) : bigDecimal.compareTo(BigDecimal.ZERO) == 0 ? DecimalNode.ZERO : DecimalNode.valueOf(bigDecimal.stripTrailingZeros());
    }

    public NumericNode numberNode(BigInteger bigInteger) {
        return BigIntegerNode.valueOf(bigInteger);
    }

    public NumericNode numberNode(short s10) {
        return ShortNode.valueOf(s10);
    }

    public ValueNode numberNode(Byte b10) {
        return b10 == null ? nullNode() : IntNode.valueOf(b10.intValue());
    }

    public ValueNode numberNode(Double d10) {
        return d10 == null ? nullNode() : DoubleNode.valueOf(d10.doubleValue());
    }

    public ValueNode numberNode(Float f10) {
        return f10 == null ? nullNode() : FloatNode.valueOf(f10.floatValue());
    }

    public ValueNode numberNode(Integer num) {
        return num == null ? nullNode() : IntNode.valueOf(num.intValue());
    }

    public ValueNode numberNode(Long l10) {
        return l10 == null ? nullNode() : LongNode.valueOf(l10.longValue());
    }

    public ValueNode numberNode(Short sh2) {
        return sh2 == null ? nullNode() : ShortNode.valueOf(sh2.shortValue());
    }

    public ObjectNode objectNode() {
        return new ObjectNode(this);
    }

    public ValueNode pojoNode(Object obj) {
        return new POJONode(obj);
    }

    public ValueNode rawValueNode(RawValue rawValue) {
        return new POJONode(rawValue);
    }

    public TextNode textNode(String str) {
        return TextNode.valueOf(str);
    }
}
