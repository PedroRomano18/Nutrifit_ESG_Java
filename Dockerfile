FROM maven:3.9.6-eclipse-temurin-21-jammy

WORKDIR /app

# Copia os arquivos de projeto
COPY pom.xml .
COPY src ./src

# Baixa dependências em cache antes de compilar
RUN mvn dependency:go-offline -B

LABEL maintainer="NutriFit ESG Team" \
      version="1.0" \
      description="Container de testes automatizados BDD - NutriFit ESG"

# O comando de inicialização executa os testes
CMD ["mvn", "test", "-B"]
