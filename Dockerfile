# Stage 1 - build
FROM gradle:8.6-jdk21 as builder
WORKDIR /home/gradle/project
COPY --chown=gradle:gradle . .
RUN gradle bootJar --no-daemon

# Stage 2 - runtime (distroless)
FROM gcr.io/distroless/java:21
# create non-root user and group with uid/gid 1001 by using file privileges (can't add user in distroless)
# copy jar
COPY --from=builder /home/gradle/project/build/libs/*.jar /app/app.jar
# ensure proper permissions
USER 1001
ENTRYPOINT ["/app/app.jar"]
