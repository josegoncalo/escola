# Imagem com Maven e Java 21
FROM maven:3.9-eclipse-temurin-21

# Diretório de trabalho dentro do container
WORKDIR /workspace

# Mantém o container em execução para o VS Code
CMD ["sleep", "infinity"]