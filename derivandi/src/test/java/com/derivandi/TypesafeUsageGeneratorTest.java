package com.derivandi;

import com.derivandi.api.model.JavaAnnotation;
import org.junit.jupiter.api.Test;

import static com.derivandi.api.dsl.RenderingContext.createRenderingContext;
import static com.derivandi.api.test.ProcessorTest.processorTest;
import static com.derivandi.internal.TypesafeUsageGenerator.createTypeSafeUsage;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TypesafeUsageGeneratorTest
{
   @Test
   void allParams()
   {
      processorTest().withCodeToCompile("MyOtherAnnotation.java",
                                        """
                                        public @interface MyOtherAnnotation {}""")
                     .withCodeToCompile("MyAnnotation.java",
                                        """
                                        public @interface MyAnnotation{
                                           String string();
                                           boolean boolean_();
                                           byte byte_();
                                           short short_();
                                           int int_();
                                           long long_();
                                           char char_();
                                           float float_();
                                           double double_();
                                           Class<?> type();
                                           java.lang.annotation.RetentionPolicy enum_();
                                           MyOtherAnnotation annotation();
                                           int[] values();
                                        }""")
                     .process(context ->
                              {
                                 if (!context.isFirstRound())
                                 {
                                    return;
                                 }

                                 JavaAnnotation myAnnotation = context.getAnnotation("MyAnnotation").orElseThrow();

                                 String declaration = createTypeSafeUsage(myAnnotation).renderDeclaration(createRenderingContext());
                                 String withTimeVariance = declaration.replaceFirst(
                                       "date = \"\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}\\.\\d+\"\\)",
                                       "date = \"1970-01-01T00:00:00.0000000\")");

                                 assertEquals(EXPECTED, withTimeVariance);
                              })
                     .run();
   }

   private static final String EXPECTED = """
                                          import java.util.Objects;
                                          import com.derivandi.api.dsl.RenderingContext;
                                          import com.derivandi.api.Origin;
                                          import com.derivandi.api.D;
                                          import javax.annotation.processing.Generated;
                                          import java.lang.annotation.RetentionPolicy;
                                          import java.util.List;
                                          import java.util.Map;
                                          
                                          @Generated(value = "com.derivandi.internal.TypesafeUsageGenerator", date = "1970-01-01T00:00:00.0000000")
                                          public class MyAnnotationTypesafeUsage implements D.AnnotationUsage {
                                          
                                             private static final String QUALIFIED_ANNOTATION_NAME = "MyAnnotation";
                                             private final D.AnnotationUsage myAnnotation;
                                             public MyAnnotationTypesafeUsage(D.AnnotationUsage usage) {
                                                Objects.requireNonNull(usage);
                                          
                                                String qualifiedName = usage.getAnnotation().getQualifiedName();
                                          
                                                if (!QUALIFIED_ANNOTATION_NAME.equals(qualifiedName)) {
                                          
                                                   throw new IllegalArgumentException("This Meta-Model represents a usage of \\"" +
                                                                                      QUALIFIED_ANNOTATION_NAME + "\\" not \\"" + qualifiedName + "\\"");
                                                }
                                                this.myAnnotation = usage;
                                             }
                                          
                                             public String string() {
                                                return (String) myAnnotation.getValue("string").orElseThrow().getValue();
                                             }
                                          
                                             public D.AnnotationValue.StringValue stringValue() {
                                                return (D.AnnotationValue.StringValue) myAnnotation.getValue("string").orElseThrow();
                                             }
                                          
                                             public boolean boolean_() {
                                                return (boolean) myAnnotation.getValue("boolean_").orElseThrow().getValue();
                                             }
                                          
                                             public D.AnnotationValue.BooleanValue boolean_Value() {
                                                return (D.AnnotationValue.BooleanValue) myAnnotation.getValue("boolean_").orElseThrow();
                                             }
                                          
                                             public byte byte_() {
                                                return (byte) myAnnotation.getValue("byte_").orElseThrow().getValue();
                                             }
                                          
                                             public D.AnnotationValue.ByteValue byte_Value() {
                                                return (D.AnnotationValue.ByteValue) myAnnotation.getValue("byte_").orElseThrow();
                                             }
                                          
                                             public short short_() {
                                                return (short) myAnnotation.getValue("short_").orElseThrow().getValue();
                                             }
                                          
                                             public D.AnnotationValue.ShortValue short_Value() {
                                                return (D.AnnotationValue.ShortValue) myAnnotation.getValue("short_").orElseThrow();
                                             }
                                          
                                             public int int_() {
                                                return (int) myAnnotation.getValue("int_").orElseThrow().getValue();
                                             }
                                          
                                             public D.AnnotationValue.IntegerValue int_Value() {
                                                return (D.AnnotationValue.IntegerValue) myAnnotation.getValue("int_").orElseThrow();
                                             }
                                          
                                             public long long_() {
                                                return (long) myAnnotation.getValue("long_").orElseThrow().getValue();
                                             }
                                          
                                             public D.AnnotationValue.LongValue long_Value() {
                                                return (D.AnnotationValue.LongValue) myAnnotation.getValue("long_").orElseThrow();
                                             }
                                          
                                             public char char_() {
                                                return (char) myAnnotation.getValue("char_").orElseThrow().getValue();
                                             }
                                          
                                             public D.AnnotationValue.CharacterValue char_Value() {
                                                return (D.AnnotationValue.CharacterValue) myAnnotation.getValue("char_").orElseThrow();
                                             }
                                          
                                             public float float_() {
                                                return (float) myAnnotation.getValue("float_").orElseThrow().getValue();
                                             }
                                          
                                             public D.AnnotationValue.FloatValue float_Value() {
                                                return (D.AnnotationValue.FloatValue) myAnnotation.getValue("float_").orElseThrow();
                                             }
                                          
                                             public double double_() {
                                                return (double) myAnnotation.getValue("double_").orElseThrow().getValue();
                                             }
                                          
                                             public D.AnnotationValue.DoubleValue double_Value() {
                                                return (D.AnnotationValue.DoubleValue) myAnnotation.getValue("double_").orElseThrow();
                                             }
                                          
                                             public D.AnnotationValue.TypeValue type() {
                                                return (D.AnnotationValue.TypeValue) myAnnotation.getValue("type").orElseThrow().getValue();
                                             }
                                          
                                             public D.AnnotationValue.TypeValue typeValue() {
                                                return (D.AnnotationValue.TypeValue) myAnnotation.getValue("type").orElseThrow();
                                             }
                                          
                                             public RetentionPolicy enum_() {
                                                return (RetentionPolicy) myAnnotation.getValue("enum_").orElseThrow().getValue();
                                             }
                                          
                                             public D.AnnotationValue.EnumValue enum_Value() {
                                                return (D.AnnotationValue.EnumValue) myAnnotation.getValue("enum_").orElseThrow();
                                             }
                                          
                                             public MyOtherAnnotation annotation() {
                                                return (MyOtherAnnotation) myAnnotation.getValue("annotation").orElseThrow().getValue();
                                             }
                                          
                                             public D.AnnotationValue.AnnotationUsageValue annotationValue() {
                                                return (D.AnnotationValue.AnnotationUsageValue) myAnnotation.getValue("annotation").orElseThrow();
                                             }
                                          
                                             public List<int> values() {
                                                return (List) ((D.AnnotationValue.Values<?>) myAnnotation.getValue("values").orElseThrow()).getValue().stream().map(D.NestedAnnotationValue.IntegerValue.class::cast).map(D.NestedAnnotationValue.IntegerValue::getValue).toList();
                                             }
                                          
                                             public D.AnnotationValue.Values<D.AnnotationValue.IntegerValue> valuesValue() {
                                                return (D.AnnotationValue.Values) myAnnotation.getValue("values").orElseThrow();
                                             }
                                          
                                             private static Class<?> resolveEnumName(D.EnumConstant enumConstant) {
                                                try {
                                                   return Class.forName(enumConstant.getSurrounding().getBinaryName());
                                                }
                                                catch (ClassNotFoundException e) {
                                                   throw new RuntimeException(e);
                                                }
                                             }
                                          
                                             @Override
                                             public Map<D.Method, D.AnnotationValue> getValues() {
                                                return myAnnotation.getValues();
                                             }
                                          
                                             @Override
                                             public D.Annotation getAnnotation() {
                                                return myAnnotation.getAnnotation();
                                             }
                                          
                                             @Override
                                             public Origin getOrigin() {
                                                return myAnnotation.getOrigin();
                                             }
                                          
                                             @Override
                                             public String renderDeclaration(RenderingContext renderingContext) {
                                                return myAnnotation.renderDeclaration(renderingContext);
                                             }
                                          
                                          }""";
}