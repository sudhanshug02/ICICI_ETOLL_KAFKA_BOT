package producer;

import org.apache.kafka.clients.producer.*;
import org.apache.kafka.common.serialization.ByteArraySerializer;
import java.nio.file.*;
import java.util.*;

public class ExcelProducer {
    private static final String TOPIC = "excel.files";

    public static void main(String[] args) throws Exception {
        Properties props = new Properties();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:29093");

        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, ByteArraySerializer.class.getName());
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, ByteArraySerializer.class.getName());

        KafkaProducer<byte[], byte[]> producer = new KafkaProducer<>(props);

        Path folder = Paths.get("input_excels");
        DirectoryStream<Path> stream = Files.newDirectoryStream(folder, "*.xlsx");

        for (Path file : stream) {
            byte[] bytes = Files.readAllBytes(file);
            ProducerRecord<byte[], byte[]> record = new ProducerRecord<>(TOPIC, file.getFileName().toString().getBytes(), bytes);
            producer.send(record);
            System.out.println("Sent file: " + file.getFileName());
        }
        producer.close();
    }
}