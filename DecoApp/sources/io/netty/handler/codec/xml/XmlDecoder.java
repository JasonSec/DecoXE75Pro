package io.netty.handler.codec.xml;

import com.fasterxml.aalto.AsyncByteArrayFeeder;
import com.fasterxml.aalto.AsyncXMLInputFactory;
import com.fasterxml.aalto.AsyncXMLStreamReader;
import com.fasterxml.aalto.stax.InputFactoryImpl;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.util.List;
import javax.xml.stream.XMLStreamException;

public class XmlDecoder extends ByteToMessageDecoder {
    private static final XmlDocumentEnd XML_DOCUMENT_END = XmlDocumentEnd.INSTANCE;
    private static final AsyncXMLInputFactory XML_INPUT_FACTORY = new InputFactoryImpl();
    private final AsyncByteArrayFeeder streamFeeder;
    private final AsyncXMLStreamReader<AsyncByteArrayFeeder> streamReader;

    public XmlDecoder() {
        AsyncXMLStreamReader<AsyncByteArrayFeeder> createAsyncForByteArray = XML_INPUT_FACTORY.createAsyncForByteArray();
        this.streamReader = createAsyncForByteArray;
        this.streamFeeder = createAsyncForByteArray.getInputFeeder();
    }

    /* access modifiers changed from: protected */
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        Object obj;
        int readableBytes = byteBuf.readableBytes();
        byte[] bArr = new byte[readableBytes];
        byteBuf.readBytes(bArr);
        try {
            this.streamFeeder.feedInput(bArr, 0, readableBytes);
            while (!this.streamFeeder.needMoreInput()) {
                switch (this.streamReader.next()) {
                    case 1:
                        XmlElementStart xmlElementStart = new XmlElementStart(this.streamReader.getLocalName(), this.streamReader.getName().getNamespaceURI(), this.streamReader.getPrefix());
                        for (int i10 = 0; i10 < this.streamReader.getAttributeCount(); i10++) {
                            xmlElementStart.attributes().add(new XmlAttribute(this.streamReader.getAttributeType(i10), this.streamReader.getAttributeLocalName(i10), this.streamReader.getAttributePrefix(i10), this.streamReader.getAttributeNamespace(i10), this.streamReader.getAttributeValue(i10)));
                        }
                        for (int i11 = 0; i11 < this.streamReader.getNamespaceCount(); i11++) {
                            xmlElementStart.namespaces().add(new XmlNamespace(this.streamReader.getNamespacePrefix(i11), this.streamReader.getNamespaceURI(i11)));
                        }
                        obj = xmlElementStart;
                        break;
                    case 2:
                        XmlElement xmlElementEnd = new XmlElementEnd(this.streamReader.getLocalName(), this.streamReader.getName().getNamespaceURI(), this.streamReader.getPrefix());
                        for (int i12 = 0; i12 < this.streamReader.getNamespaceCount(); i12++) {
                            xmlElementEnd.namespaces().add(new XmlNamespace(this.streamReader.getNamespacePrefix(i12), this.streamReader.getNamespaceURI(i12)));
                        }
                        obj = xmlElementEnd;
                        break;
                    case 3:
                        obj = new XmlProcessingInstruction(this.streamReader.getPIData(), this.streamReader.getPITarget());
                        break;
                    case 4:
                        obj = new XmlCharacters(this.streamReader.getText());
                        break;
                    case 5:
                        obj = new XmlComment(this.streamReader.getText());
                        break;
                    case 6:
                        obj = new XmlSpace(this.streamReader.getText());
                        break;
                    case 7:
                        obj = new XmlDocumentStart(this.streamReader.getEncoding(), this.streamReader.getVersion(), this.streamReader.isStandalone(), this.streamReader.getCharacterEncodingScheme());
                        break;
                    case 8:
                        obj = XML_DOCUMENT_END;
                        break;
                    case 9:
                        obj = new XmlEntityReference(this.streamReader.getLocalName(), this.streamReader.getText());
                        break;
                    case 11:
                        obj = new XmlDTD(this.streamReader.getText());
                        break;
                    case 12:
                        obj = new XmlCdata(this.streamReader.getText());
                        break;
                }
                list.add(obj);
            }
        } catch (XMLStreamException e10) {
            byteBuf.skipBytes(byteBuf.readableBytes());
            throw e10;
        }
    }
}
