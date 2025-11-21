# Excel Bot Kafka Demo

## Steps:
1. Start Kafka:
   docker-compose -f kafka/docker-compose.yml up -d

2. Run Producer:
   mvn compile exec:java -Dexec.mainClass=producer.ExcelProducer

3. Run Consumer:
   mvn compile exec:java -Dexec.mainClass=consumer.ExcelConsumer
