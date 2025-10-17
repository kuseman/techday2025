FROM azul/zulu-openjdk:21-jre
ARG JAR_FILE
COPY --chown=1000:1000 build/libs/${JAR_FILE} app.jar
RUN groupadd --gid 1000 appuser && useradd --uid 1000 --gid 1000 --shell /bin/sh appuser
USER appuser

ENV JAVA_TOOL_OPTIONS="-Dcom.sun.management.jmxremote.ssl=false \
 -Dcom.sun.management.jmxremote.authenticate=false \
 -Dcom.sun.management.jmxremote.local.only=false \
 -Dcom.sun.management.jmxremote.port=5000 \
 -Dcom.sun.management.jmxremote.rmi.port=5000 \
 -Djava.rmi.server.hostname=127.0.0.1"

ENTRYPOINT ["java","-XX:+EnableDynamicAgentLoading","-XX:InitialRAMPercentage=75","-XX:MaxRAMPercentage=75","--add-opens","java.base/java.lang=ALL-UNNAMED","-Djava.security.egd=file:/dev/./urandom","-jar","/app.jar"]
