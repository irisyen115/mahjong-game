FROM maven:3.9.6-eclipse-temurin-17

WORKDIR /app

# 預先下載依賴，加速後續 build
COPY pom.xml .
RUN mvn dependency:go-offline

# 複製程式碼
COPY src ./src

CMD ["mvn", "clean", "compile", "exec:java", "-Dexec.mainClass=com.example.mahjong.MahjongGame"]
