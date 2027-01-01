package com.derivandi.processor;

import com.derivandi.api.processor.DerivandiProcessor;
import com.derivandi.api.processor.ProcessorBuilder;
import com.derivandi.api.processor.ProcessorConfiguration;
import com.derivandi.api.test.JavaClassFile;
import org.junit.jupiter.api.Test;

import java.util.HexFormat;
import java.util.concurrent.atomic.AtomicReference;

import static com.derivandi.api.test.ProcessorTest.processorTest;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ContextImplTest {
    @Test
    void missingProcessorOptionLeavesSupplierDefaultUntouched() {
        class Options {
            private String value = "default";
        }

        AtomicReference<String> actual = new AtomicReference<>();
        DerivandiProcessor processor = new DerivandiProcessor() {
            @Override
            public ProcessorConfiguration buildProcessor(ProcessorBuilder builder) {
                return builder.withOptions(Options::new)
                        .withOption("value", String::toUpperCase, (options, value) -> options.value = value)
                        .process(context -> actual.set(context.getOptions().value));
            }
        };

        processorTest().process(processor).run();

        assertEquals("default", actual.get());
    }

    @Test
    void writeClassFileWritesTheProvidedBytes() {
        byte[] expected = HexFormat.of().parseHex("cafebabe0000003d0005" +
                "070002" +
                "01000947656e657261746564" +
                "070004" +
                "0100106a6176612f6c616e672f4f626a656374" +
                "0021000100030000000000000000");

        processorTest().process(context -> {
                    if (context.isFirstRound()) {
                        context.writeClassFile("Generated", expected);
                    }
                })
                .withJavaClassFileCallback(classFiles ->
                {
                    JavaClassFile classFile = classFiles.stream()
                            .filter(file -> file.getName().equals("Generated"))
                            .findFirst()
                            .orElseThrow();

                    assertArrayEquals(expected, classFile.getBytes());
                })
                .run();
    }
}