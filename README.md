Jak H2 to to:

# usuń/zakomentuj te linie:
# spring.datasource.url=jdbc:postgresql://localhost:5432/biblioteka
# spring.datasource.datasource.username=...
# spring.datasource.password=...
# spring.datasource.driver-class-name=org.postgresql.Driver

# dodaj:
spring.datasource.url=jdbc:h2:mem:biblioteka
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop

# opcjonalnie - konsola H2 dostępna pod /h2-console
spring.h2.console.enabled=true

<!-- usuń lub zakomentuj: -->
<!-- <dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
</dependency> -->

<!-- dodaj (masz to już w projekcie, widziałem w logach): -->
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
    <scope>runtime</scope>
</dependency>
