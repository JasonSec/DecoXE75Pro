package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor;
import com.fasterxml.jackson.databind.util.Annotations;
import com.fasterxml.jackson.databind.util.Named;
import java.lang.annotation.Annotation;

public interface BeanProperty extends Named {
    public static final JsonFormat.Value EMPTY_FORMAT = new JsonFormat.Value();
    public static final JsonInclude.Value EMPTY_INCLUDE = JsonInclude.Value.empty();

    public static class Std implements BeanProperty {
        protected final Annotations _contextAnnotations;
        protected final AnnotatedMember _member;
        protected final PropertyMetadata _metadata;
        protected final PropertyName _name;
        protected final JavaType _type;
        protected final PropertyName _wrapperName;

        public Std(Std std, JavaType javaType) {
            this(std._name, javaType, std._wrapperName, std._contextAnnotations, std._member, std._metadata);
        }

        public Std(PropertyName propertyName, JavaType javaType, PropertyName propertyName2, Annotations annotations, AnnotatedMember annotatedMember, PropertyMetadata propertyMetadata) {
            this._name = propertyName;
            this._type = javaType;
            this._wrapperName = propertyName2;
            this._metadata = propertyMetadata;
            this._member = annotatedMember;
            this._contextAnnotations = annotations;
        }

        public void depositSchemaProperty(JsonObjectFormatVisitor jsonObjectFormatVisitor, SerializerProvider serializerProvider) {
            throw new UnsupportedOperationException("Instances of " + getClass().getName() + " should not get visited");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
            r2 = r2.findFormat(r0);
         */
        @java.lang.Deprecated
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.fasterxml.jackson.annotation.JsonFormat.Value findFormatOverrides(com.fasterxml.jackson.databind.AnnotationIntrospector r2) {
            /*
                r1 = this;
                com.fasterxml.jackson.databind.introspect.AnnotatedMember r0 = r1._member
                if (r0 == 0) goto L_0x000d
                if (r2 == 0) goto L_0x000d
                com.fasterxml.jackson.annotation.JsonFormat$Value r2 = r2.findFormat(r0)
                if (r2 == 0) goto L_0x000d
                return r2
            L_0x000d:
                com.fasterxml.jackson.annotation.JsonFormat$Value r2 = com.fasterxml.jackson.databind.BeanProperty.EMPTY_FORMAT
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.BeanProperty.Std.findFormatOverrides(com.fasterxml.jackson.databind.AnnotationIntrospector):com.fasterxml.jackson.annotation.JsonFormat$Value");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:4:0x000f, code lost:
            r2 = r2.findFormat((r0 = r1._member));
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.fasterxml.jackson.annotation.JsonFormat.Value findPropertyFormat(com.fasterxml.jackson.databind.cfg.MapperConfig<?> r2, java.lang.Class<?> r3) {
            /*
                r1 = this;
                com.fasterxml.jackson.annotation.JsonFormat$Value r3 = r2.getDefaultPropertyFormat(r3)
                com.fasterxml.jackson.databind.AnnotationIntrospector r2 = r2.getAnnotationIntrospector()
                if (r2 == 0) goto L_0x001b
                com.fasterxml.jackson.databind.introspect.AnnotatedMember r0 = r1._member
                if (r0 != 0) goto L_0x000f
                goto L_0x001b
            L_0x000f:
                com.fasterxml.jackson.annotation.JsonFormat$Value r2 = r2.findFormat(r0)
                if (r2 != 0) goto L_0x0016
                return r3
            L_0x0016:
                com.fasterxml.jackson.annotation.JsonFormat$Value r2 = r3.withOverrides(r2)
                return r2
            L_0x001b:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.BeanProperty.Std.findPropertyFormat(com.fasterxml.jackson.databind.cfg.MapperConfig, java.lang.Class):com.fasterxml.jackson.annotation.JsonFormat$Value");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:4:0x000f, code lost:
            r2 = r2.findPropertyInclusion((r0 = r1._member));
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.fasterxml.jackson.annotation.JsonInclude.Value findPropertyInclusion(com.fasterxml.jackson.databind.cfg.MapperConfig<?> r2, java.lang.Class<?> r3) {
            /*
                r1 = this;
                com.fasterxml.jackson.annotation.JsonInclude$Value r3 = r2.getDefaultPropertyInclusion(r3)
                com.fasterxml.jackson.databind.AnnotationIntrospector r2 = r2.getAnnotationIntrospector()
                if (r2 == 0) goto L_0x001b
                com.fasterxml.jackson.databind.introspect.AnnotatedMember r0 = r1._member
                if (r0 != 0) goto L_0x000f
                goto L_0x001b
            L_0x000f:
                com.fasterxml.jackson.annotation.JsonInclude$Value r2 = r2.findPropertyInclusion(r0)
                if (r2 != 0) goto L_0x0016
                return r3
            L_0x0016:
                com.fasterxml.jackson.annotation.JsonInclude$Value r2 = r3.withOverrides(r2)
                return r2
            L_0x001b:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.BeanProperty.Std.findPropertyInclusion(com.fasterxml.jackson.databind.cfg.MapperConfig, java.lang.Class):com.fasterxml.jackson.annotation.JsonInclude$Value");
        }

        public <A extends Annotation> A getAnnotation(Class<A> cls) {
            AnnotatedMember annotatedMember = this._member;
            if (annotatedMember == null) {
                return null;
            }
            return annotatedMember.getAnnotation(cls);
        }

        public <A extends Annotation> A getContextAnnotation(Class<A> cls) {
            Annotations annotations = this._contextAnnotations;
            if (annotations == null) {
                return null;
            }
            return annotations.get(cls);
        }

        public PropertyName getFullName() {
            return this._name;
        }

        public AnnotatedMember getMember() {
            return this._member;
        }

        public PropertyMetadata getMetadata() {
            return this._metadata;
        }

        public String getName() {
            return this._name.getSimpleName();
        }

        public JavaType getType() {
            return this._type;
        }

        public PropertyName getWrapperName() {
            return this._wrapperName;
        }

        public boolean isRequired() {
            return this._metadata.isRequired();
        }

        public boolean isVirtual() {
            return false;
        }

        public Std withType(JavaType javaType) {
            return new Std(this, javaType);
        }
    }

    void depositSchemaProperty(JsonObjectFormatVisitor jsonObjectFormatVisitor, SerializerProvider serializerProvider) throws JsonMappingException;

    @Deprecated
    JsonFormat.Value findFormatOverrides(AnnotationIntrospector annotationIntrospector);

    JsonFormat.Value findPropertyFormat(MapperConfig<?> mapperConfig, Class<?> cls);

    JsonInclude.Value findPropertyInclusion(MapperConfig<?> mapperConfig, Class<?> cls);

    <A extends Annotation> A getAnnotation(Class<A> cls);

    <A extends Annotation> A getContextAnnotation(Class<A> cls);

    PropertyName getFullName();

    AnnotatedMember getMember();

    PropertyMetadata getMetadata();

    String getName();

    JavaType getType();

    PropertyName getWrapperName();

    boolean isRequired();

    boolean isVirtual();
}
