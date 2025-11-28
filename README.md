▶ Como executar o projeto
1. Instalar o JDK

Você precisa ter o Java JDK 8 ou superior instalado.

Verifique com:

java -version
javac -version

⚙️ Como compilar e gerar o arquivo .jar
🔹 Linux/macOS

Dê permissão ao script (se necessário):

chmod +x build.sh


Compile e gere o .jar:

./build.sh

🔹 Windows

Execute no CMD dentro da pasta do projeto:

build.bat

▶ Como executar o programa

Após gerar o .jar, rode:

java -cp ".;sqlite-jdbc.jar" -jar TemperatureControl.jar


Ou no Linux/Mac:

java -cp ".:sqlite-jdbc.jar" -jar TemperatureControl.jar

📝 Exemplo de Uso

Entrada:

Informe a temperatura mínima permitida: 18
Informe a temperatura máxima permitida: 30

Temperatura da hora 1: 22
Temperatura da hora 2: 21
...
Temperatura da hora 24: 29