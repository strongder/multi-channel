# Sử dụng image Java JDK 17 chính thức
FROM openjdk:17

# Tạo thư mục app trong container
WORKDIR /app

# Copy file JAR vào container
COPY target/eureka-service-0.0.1-SNAPSHOT.jar eureka.jar

# Chạy ứng dụng
ENTRYPOINT ["java", "-jar", "eureka.jar"]
