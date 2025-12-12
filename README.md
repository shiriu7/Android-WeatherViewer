
# 🌦️ WeatherViewer App

Um aplicativo Android moderno e elegante para visualização do clima em tempo real.

---

## 👨‍💻 Sobre o Desenvolvedor

**Nome:** *Antônio Braga do Couto Rosa Mázaro*

**Curso:** *Sistemas de Informação*

**Período:** *Sexto Período*

**Disciplina:** *Programação III*


---

## 📝 Descrição da Aplicação

O **WeatherViewer** é um aplicativo Android desenvolvido para exibir as condições meteorológicas atuais de uma cidade informada pelo usuário.

A proposta do app é oferecer uma **interface simples, bonita e intuitiva**, permitindo que o usuário visualize rapidamente:

* 🌡️ Temperatura atual
* 🌤️ Condição do tempo
* 🎨 Mudança dinâmica de cores conforme o clima (sol, chuva, neve etc.)

O aplicativo consome dados da API **OpenWeatherMap**, interpreta o JSON retornado e apresenta as informações visualmente na tela.

---

## 🚀 Instruções para Execução

Siga os passos abaixo para executar a aplicação no seu ambiente local:

### 🔹 1. Clone o repositório

```bash
git clone https://github.com/shiriu7/Android-WeatherViewer.git
```

### 🔹 2. Abra o projeto no Android Studio

* Inicie o Android Studio
* Clique em **"Open an existing project"**
* Selecione a pasta onde o projeto foi clonado

### 🔹 3. Sincronize o Gradle

O Android Studio irá baixar automaticamente as dependências necessárias, como:

* appcompat
* constraintlayout
* material

### 🔹 4. Execute o aplicativo

* Conecte um dispositivo Android **ou** inicie um emulador
* Clique em **Run ‘app’** ▶️

---

## 🌐 URL da Requisição à API

O app utiliza a API **OpenWeatherMap** para obter os dados meteorológicos.

Formato geral da URL:

```
http://agent-weathermap-env-env.eba-6pzgqekp.us-east-2.elasticbeanstalk.com/api/weather?city={nome_da_cidade}&days=7&APPID=AgentWeather2024_a8f3b9c1d7e2f5g6h4i9j0k1l2m3n4o5p6
```

### Exemplo para a cidade **Passos**:

```
http://agent-weathermap-env-env.eba-6pzgqekp.us-east-2.elasticbeanstalk.com/api/weather?city=passos&days=7&APPID=AgentWeather2024_a8f3b9c1d7e2f5g6h4i9j0k1l2m3n4o5p6
```







