package io.netty.handler.codec.mqtt;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheResponse;
import jcifs.internal.smb1.c;

public final class MqttReasonCodes {

    public enum Auth {
        SUCCESS((byte) 0),
        CONTINUE_AUTHENTICATION(BinaryMemcacheOpcodes.FLUSHQ),
        REAUTHENTICATE(BinaryMemcacheOpcodes.APPENDQ);
        
        private static final Auth[] VALUES = null;
        private final byte byteValue;

        static {
            int i10;
            Auth[] values = values();
            VALUES = new Auth[26];
            for (Auth auth : values) {
                VALUES[auth.byteValue & 255] = auth;
            }
        }

        private Auth(byte b10) {
            this.byteValue = b10;
        }

        public static Auth valueOf(byte b10) {
            return (Auth) MqttReasonCodes.valueOfHelper(b10, VALUES);
        }

        public byte byteValue() {
            return this.byteValue;
        }
    }

    public enum Disconnect {
        NORMAL_DISCONNECT((byte) 0),
        DISCONNECT_WITH_WILL_MESSAGE((byte) 4),
        UNSPECIFIED_ERROR(Byte.MIN_VALUE),
        MALFORMED_PACKET(DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE),
        PROTOCOL_ERROR((byte) -126),
        IMPLEMENTATION_SPECIFIC_ERROR((byte) -125),
        NOT_AUTHORIZED((byte) -121),
        SERVER_BUSY((byte) -119),
        SERVER_SHUTTING_DOWN((byte) -117),
        KEEP_ALIVE_TIMEOUT((byte) -115),
        SESSION_TAKEN_OVER((byte) -114),
        TOPIC_FILTER_INVALID((byte) -113),
        TOPIC_NAME_INVALID((byte) -112),
        RECEIVE_MAXIMUM_EXCEEDED((byte) -109),
        TOPIC_ALIAS_INVALID((byte) -108),
        PACKET_TOO_LARGE((byte) -107),
        MESSAGE_RATE_TOO_HIGH((byte) -106),
        QUOTA_EXCEEDED((byte) -105),
        ADMINISTRATIVE_ACTION((byte) -104),
        PAYLOAD_FORMAT_INVALID((byte) -103),
        RETAIN_NOT_SUPPORTED((byte) -102),
        QOS_NOT_SUPPORTED((byte) -101),
        USE_ANOTHER_SERVER((byte) -100),
        SERVER_MOVED((byte) -99),
        SHARED_SUBSCRIPTIONS_NOT_SUPPORTED((byte) -98),
        CONNECTION_RATE_EXCEEDED((byte) -97),
        MAXIMUM_CONNECT_TIME(c.f91097p1),
        SUBSCRIPTION_IDENTIFIERS_NOT_SUPPORTED(c.f91099r1),
        WILDCARD_SUBSCRIPTIONS_NOT_SUPPORTED(c.f91100s1);
        
        protected static final Disconnect[] VALUES = null;
        private final byte byteValue;

        static {
            Disconnect[] values = values();
            VALUES = new Disconnect[163];
            for (Disconnect disconnect : values) {
                VALUES[disconnect.byteValue & 255] = disconnect;
            }
        }

        private Disconnect(byte b10) {
            this.byteValue = b10;
        }

        public static Disconnect valueOf(byte b10) {
            return (Disconnect) MqttReasonCodes.valueOfHelper(b10, VALUES);
        }

        public byte byteValue() {
            return this.byteValue;
        }
    }

    public enum PubAck {
        SUCCESS((byte) 0),
        NO_MATCHING_SUBSCRIBERS((byte) 16),
        UNSPECIFIED_ERROR(Byte.MIN_VALUE),
        IMPLEMENTATION_SPECIFIC_ERROR((byte) -125),
        NOT_AUTHORIZED((byte) -121),
        TOPIC_NAME_INVALID((byte) -112),
        PACKET_IDENTIFIER_IN_USE((byte) -111),
        QUOTA_EXCEEDED((byte) -105),
        PAYLOAD_FORMAT_INVALID((byte) -103);
        
        private static final PubAck[] VALUES = null;
        private final byte byteValue;

        static {
            int i10;
            PubAck[] values = values();
            VALUES = new PubAck[154];
            for (PubAck pubAck : values) {
                VALUES[pubAck.byteValue & 255] = pubAck;
            }
        }

        private PubAck(byte b10) {
            this.byteValue = b10;
        }

        public static PubAck valueOf(byte b10) {
            return (PubAck) MqttReasonCodes.valueOfHelper(b10, VALUES);
        }

        public byte byteValue() {
            return this.byteValue;
        }
    }

    public enum PubComp {
        SUCCESS((byte) 0),
        PACKET_IDENTIFIER_NOT_FOUND((byte) -110);
        
        private static final PubComp[] VALUES = null;
        private final byte byteValue;

        static {
            int i10;
            PubComp[] values = values();
            VALUES = new PubComp[147];
            for (PubComp pubComp : values) {
                VALUES[pubComp.byteValue & 255] = pubComp;
            }
        }

        private PubComp(byte b10) {
            this.byteValue = b10;
        }

        public static PubComp valueOf(byte b10) {
            return (PubComp) MqttReasonCodes.valueOfHelper(b10, VALUES);
        }

        public byte byteValue() {
            return this.byteValue;
        }
    }

    public enum PubRec {
        SUCCESS((byte) 0),
        NO_MATCHING_SUBSCRIBERS((byte) 16),
        UNSPECIFIED_ERROR(Byte.MIN_VALUE),
        IMPLEMENTATION_SPECIFIC_ERROR((byte) -125),
        NOT_AUTHORIZED((byte) -121),
        TOPIC_NAME_INVALID((byte) -112),
        PACKET_IDENTIFIER_IN_USE((byte) -111),
        QUOTA_EXCEEDED((byte) -105),
        PAYLOAD_FORMAT_INVALID((byte) -103);
        
        private static final PubRec[] VALUES = null;
        private final byte byteValue;

        static {
            int i10;
            PubRec[] values = values();
            VALUES = new PubRec[154];
            for (PubRec pubRec : values) {
                VALUES[pubRec.byteValue & 255] = pubRec;
            }
        }

        private PubRec(byte b10) {
            this.byteValue = b10;
        }

        public static PubRec valueOf(byte b10) {
            return (PubRec) MqttReasonCodes.valueOfHelper(b10, VALUES);
        }

        public byte byteValue() {
            return this.byteValue;
        }
    }

    public enum PubRel {
        SUCCESS((byte) 0),
        PACKET_IDENTIFIER_NOT_FOUND((byte) -110);
        
        private static final PubRel[] VALUES = null;
        private final byte byteValue;

        static {
            int i10;
            PubRel[] values = values();
            VALUES = new PubRel[147];
            for (PubRel pubRel : values) {
                VALUES[pubRel.byteValue & 255] = pubRel;
            }
        }

        private PubRel(byte b10) {
            this.byteValue = b10;
        }

        public static PubRel valueOf(byte b10) {
            return (PubRel) MqttReasonCodes.valueOfHelper(b10, VALUES);
        }

        public byte byteValue() {
            return this.byteValue;
        }
    }

    public enum SubAck {
        GRANTED_QOS_0((byte) 0),
        GRANTED_QOS_1((byte) 1),
        GRANTED_QOS_2((byte) 2),
        UNSPECIFIED_ERROR(Byte.MIN_VALUE),
        IMPLEMENTATION_SPECIFIC_ERROR((byte) -125),
        NOT_AUTHORIZED((byte) -121),
        TOPIC_FILTER_INVALID((byte) -113),
        PACKET_IDENTIFIER_IN_USE((byte) -111),
        QUOTA_EXCEEDED((byte) -105),
        SHARED_SUBSCRIPTIONS_NOT_SUPPORTED((byte) -98),
        SUBSCRIPTION_IDENTIFIERS_NOT_SUPPORTED(c.f91099r1),
        WILDCARD_SUBSCRIPTIONS_NOT_SUPPORTED(c.f91100s1);
        
        private static final SubAck[] VALUES = null;
        private final byte byteValue;

        static {
            int i10;
            SubAck[] values = values();
            VALUES = new SubAck[163];
            for (SubAck subAck : values) {
                VALUES[subAck.byteValue & 255] = subAck;
            }
        }

        private SubAck(byte b10) {
            this.byteValue = b10;
        }

        public static SubAck valueOf(byte b10) {
            return (SubAck) MqttReasonCodes.valueOfHelper(b10, VALUES);
        }

        public byte byteValue() {
            return this.byteValue;
        }
    }

    public enum UnsubAck {
        SUCCESS((byte) 0),
        NO_SUBSCRIPTION_EXISTED((byte) 17),
        UNSPECIFIED_ERROR(Byte.MIN_VALUE),
        IMPLEMENTATION_SPECIFIC_ERROR((byte) -125),
        NOT_AUTHORIZED((byte) -121),
        TOPIC_FILTER_INVALID((byte) -113),
        PACKET_IDENTIFIER_IN_USE((byte) -111);
        
        private static final UnsubAck[] VALUES = null;
        private final byte byteValue;

        static {
            int i10;
            UnsubAck[] values = values();
            VALUES = new UnsubAck[146];
            for (UnsubAck unsubAck : values) {
                VALUES[unsubAck.byteValue & 255] = unsubAck;
            }
        }

        private UnsubAck(byte b10) {
            this.byteValue = b10;
        }

        public static UnsubAck valueOf(byte b10) {
            return (UnsubAck) MqttReasonCodes.valueOfHelper(b10, VALUES);
        }

        public byte byteValue() {
            return this.byteValue;
        }
    }

    private MqttReasonCodes() {
    }

    /* access modifiers changed from: private */
    public static <E> E valueOfHelper(byte b10, E[] eArr) {
        try {
            return eArr[b10 & 255];
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new IllegalArgumentException("unknown reason code: " + b10);
        }
    }
}
