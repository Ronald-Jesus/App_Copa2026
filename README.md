<div align="center">

<img src="docs/assets/logo.png" alt="Master of Copas Logo" width="200"/>

# 🏆 Master of Copas

### Seu guia completo e definitivo para a Copa do Mundo

*Partidas, seleções, estádios e curiosidades — tudo em um só lugar, com a companhia do Master.*

🇺🇸 🇲🇽 🇨🇦 **Edição 2026** · 48 Seleções · 12 Grupos

[![Java](https://img.shields.io/badge/Java-17-007396?style=for-the-badge&logo=openjdk&logoColor=white)](#)
[![Android](https://img.shields.io/badge/Android-API%2024%2B-3DDC84?style=for-the-badge&logo=android&logoColor=white)](#)
[![SQLite](https://img.shields.io/badge/SQLite-Local%20Database-003B57?style=for-the-badge&logo=sqlite&logoColor=white)](#)
[![Versão](https://img.shields.io/badge/Vers%C3%A3o-1.0.0-007AFF?style=for-the-badge)](#)
[![Status](https://img.shields.io/badge/Status-Em%20Desenvolvimento-FFC107?style=for-the-badge)](#)

</div>

---

## 📑 Sumário

- [Sobre o Projeto](#sobre-o-projeto)
- [O Mascote: Master](#o-mascote-master)
- [Funcionalidades](#funcionalidades)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Arquitetura e Estrutura do Projeto](#arquitetura-e-estrutura-do-projeto)
- [Banco de Dados](#banco-de-dados)
- [Idiomas Suportados](#idiomas-suportados)
- [Como Executar o Projeto](#como-executar-o-projeto)
- [Configuração de Chaves de API](#configuração-de-chaves-de-api)
- [Roadmap](#roadmap)
- [Equipe](#equipe)
- [Contexto Acadêmico](#contexto-acadêmico)
- [Licença](#licença)

---

## Sobre o Projeto

**Master of Copas** é um aplicativo Android nativo, desenvolvido em Java, criado para ser o companheiro definitivo de quem vive a Copa do Mundo. A proposta é reunir, em um único app, o que hoje está espalhado entre plataformas como OneFootball e SofaScore — mas com um recorte especial: **foco total e exclusivo na Copa do Mundo**.

A versão atual (`v1.0.0`) é dedicada à **Copa do Mundo de 2026**, sediada nos Estados Unidos, no México e no Canadá — a primeira edição da história disputada por 48 seleções. A ambição do projeto, porém, vai além de uma única edição: a cada nova Copa, o app será atualizado para refletir a edição vigente, mantendo o Master sempre presente como guia e mascote oficial.

Praticidade, intuitividade e uma boa dose de personalidade — em grande parte graças ao Master — são os pilares que guiam cada decisão de design e funcionalidade do app.

---

## O Mascote: Master

<div align="center">
<img src="docs/assets/mascote-master.png" alt="Master - versão padrão (roxo/azul) e versão da Copa de 2026 (verde/branco/azul/vermelho)" width="520"/>

<sub>À esquerda: cor **padrão** do Master (roxo e azul) · À direita: cor **adquirida na Copa de 2026**, após chegar ao país-sede</sub>
</div>

<br/>

**Master** é um camaleão fanático por Copa do Mundo — e o coração do app. Sua história é simples e cheia de charme: no intervalo de 4 em 4 anos entre uma Copa e outra, ele parte em uma longa jornada pelo globo, caminhando pacientemente até alcançar o país que sediará a próxima edição. Ao chegar lá, como todo bom camaleão, ele muda de cor: deixa seu tom tradicional (roxo e azul) e assume as cores da bandeira do país-sede.

Na Copa de 2026 — sediada em três países simultaneamente — Master absorveu **verde, branco, azul e vermelho** por todo o corpo.

Algumas curiosidades sobre o personagem:

- 🎬 Ao abrir o app pela primeira vez, o usuário assiste a um vídeo do Master caminhando até o estádio da final e trocando de cor — sua "chegada oficial" à edição vigente.
- 👕 Master veste a camisa da seleção correspondente ao idioma escolhido pelo usuário (ex.: português do Brasil → camisa do Brasil).
- 🗣️ Todas as explicações de funcionalidades do app são conduzidas pelo Master, deixando a curva de aprendizado mais leve e amigável.

---

## Funcionalidades

### Disponíveis na v1.0.0

| Funcionalidade | Descrição | Status |
|---|---|:---:|
| 🌎 **Seleções** | Todas as 48 seleções classificadas, organizadas por confederação (CONMEBOL, CONCACAF, UEFA, CAF, AFC e OFC), com elenco completo por posição, fatos históricos e curiosidades | ✅ |
| 👤 **Jogadores** | Informações de cada convocado: time, posição e demais dados relevantes | ✅ |
| 🗓️ **Fase de Grupos** | Resultados e classificação atualizada de cada um dos 12 grupos (A–L) | ✅ |
| 🏆 **Mata-mata** | Chaveamento completo, com visual customizado, e resultado de cada confronto | ✅ |
| 🏟️ **Estádios** | Fatos históricos, localização via Google Maps e jogos sediados em cada arena | ✅ |
| ⭐ **Favoritos** | Marque suas seleções preferidas e acompanhe os próximos jogos delas em uma aba dedicada | ✅ |
| 🌐 **Multilíngue** | Troque o idioma do app a qualquer momento, do seu jeito | ✅ |
| ⚽ **Partidas do Dia** | Horário e estádio-sede de cada rodada | ✅ |
| 📡 **Escalações e Placar ao Vivo** | Acompanhamento em tempo real das partidas (integração com API de resultados já iniciada) | 🚧 Em desenvolvimento |

> 🔮 Confira também as funcionalidades planejadas para as próximas versões na seção [Roadmap](#roadmap).

---

## Tecnologias Utilizadas

- **Linguagem:** Java 17
- **Plataforma:** Android nativo (Activities + Views/XML)
- **Persistência local:** SQLite, via `SQLiteOpenHelper`, com camadas de DDL e DML organizadas por entidade
- **Rede:** Retrofit 2 + Gson, consumindo a [API-Football](https://www.api-football.com/) (api-sports.io) para dados de partidas
- **Mapas:** Google Maps SDK for Android, usado na tela de estádios
- **Build:** Gradle com Kotlin DSL (`build.gradle.kts`)
- **Compatibilidade:** `minSdk 24` (Android 7.0+) · `targetSdk 35` · `compileSdk 36`

---

## Arquitetura e Estrutura do Projeto

O projeto segue uma organização em camadas, separando claramente:

- **`model/`** — Classes que representam entidades e fazem a ponte com o banco (ex.: `PartidaModel`, `ConfiguracaoModel`)
- **`database/ddl/`** e **`database/dml/`** — Criação de tabelas e inserção dos dados iniciais, uma classe por entidade
- **`pojo/`** — Objetos simples de transporte de dados entre camadas
- **`adapter/`** — Adapters de `RecyclerView` para listas (seleções, partidas, estádios, jogadores etc.)
- **`network/`** — Integração com a API-Football via Retrofit
- **`repository/`** — Camada de abstração entre as Activities e as fontes de dados
- **`utilitarios/`** — Classes de apoio (idiomas, favoritos, tema, componentes visuais customizados)

<details>
<summary><b>📂 Ver estrutura completa de pastas</b></summary>

```
app/src/main/java/br/uniceub/cic/pdm/app_copa2026/
├── adapter/
│   ├── DateSelectorAdapter.java
│   ├── MatchDayAdapter.java
│   ├── PlayerAdapter.java
│   ├── StadiumListAdapter.java
│   ├── StadiumPagerAdapter.java
│   └── TeamAdapter.java
├── database/
│   ├── ConexaoSqlite.java
│   ├── ddl/            # Criação das tabelas (Estadio, Grupo, Lingua, Partida, Selecao...)
│   └── dml/             # Inserção dos dados iniciais
├── model/
│   ├── ConfiguracaoModel.java
│   ├── EstadioModel.java
│   ├── GrupoModel.java
│   ├── GrupoSelecaoModel.java
│   ├── LinguaModel.java
│   ├── PartidaModel.java
│   └── SelecaoModel.java
├── network/
│   ├── ApiSportsService.java
│   └── models/FixtureResponse.java
├── pojo/                 # Objetos de transporte de dados (DateModel, Match, PlayerPojo...)
├── repository/
│   ├── StadiumRepository.java
│   └── TeamRepository.java
├── utilitarios/
│   ├── BaseActivity.java
│   ├── FavoritesManager.java
│   ├── LanguageManager.java
│   ├── LocaleHelper.java
│   └── NeonBracketConnectorView.java   # Desenho customizado do chaveamento do mata-mata
│
├── SplashActivity.java              # Vídeo de abertura + roteamento inicial
├── SelecionarLinguaActivity.java
├── HomeActivity.java
├── PartidasDiaActivity.java
├── TeamListActivity.java / TeamDetailsActivity.java
├── GruposActivity.java
├── MataMataActivity.java
├── ListaEstadiosActivity.java / EstadiosPaginadosActivity.java / DetalhaEstadioActivity.java
├── FavoritosActivity.java
└── SettingsActivity.java
```

</details>

---

## Banco de Dados

O app mantém uma base **SQLite local** (`copa2026.db`), populada no primeiro acesso, com as seguintes tabelas:

| Tabela | Finalidade |
|---|---|
| `Selecoes` | Dados das seleções classificadas |
| `Grupos` | Os 12 grupos da fase inicial (Grupo A ao Grupo L) |
| `Grupo_Selecao` | Relação entre seleções e seus respectivos grupos |
| `Partidas` | Jogos da fase de grupos, do mata-mata e das partidas do dia |
| `Estadios` | Estádios-sede, com dados históricos e de localização |
| `Linguas` | Idiomas disponíveis no app |
| `Configuracao` | Preferências do usuário (idioma selecionado, etc.) |

---

## Idiomas Suportados

O Master fala 8 idiomas — escolha o seu:

🇧🇷 Português · 🇺🇸 English · 🇪🇸 Español · 🇫🇷 Français · 🇩🇪 Deutsch · 🇸🇦 العربية · 🇳🇱 Nederlands · 🇯🇵 日本語

---

## Como Executar o Projeto

### Pré-requisitos
- Android Studio atualizado, compatível com `compileSdk 36`
- JDK 17
- Emulador ou dispositivo físico com Android 7.0 (API 24) ou superior

### Passo a passo

1. Clone o repositório:
   ```bash
   git clone https://github.com/Ronald-Jesus/App_Copa2026.git
   ```
2. Abra o projeto no Android Studio e aguarde a sincronização do Gradle.
3. Configure as chaves de API (veja a seção abaixo).
4. Rode o app em um emulador ou dispositivo físico (▶️ Run).

---

## Configuração de Chaves de API

O app utiliza duas integrações externas que dependem de chave de API:

- **Google Maps SDK** — usado na tela de estádios
- **API-Football (api-sports.io)** — usado nas informações de partidas

> ⚠️ **Boa prática recomendada:** essas chaves não devem ficar hardcoded diretamente no código-fonte de um repositório público. O recomendado é movê-las para o `local.properties` (arquivo já ignorado pelo Git) e acessá-las via `BuildConfig` ou `manifestPlaceholders` no `build.gradle.kts`, gerando novas chaves para substituir quaisquer valores já expostos publicamente.

Exemplo de configuração em `local.properties`:
```properties
MAPS_API_KEY=sua_chave_aqui
API_FOOTBALL_KEY=sua_chave_aqui
```

---

## Roadmap

O Master ainda tem muita bagagem pra desfazer antes da próxima Copa. Estas são as funcionalidades planejadas para as próximas versões:

- [ ] 📔 **Álbum de Figurinhas** — marque as figurinhas faltantes e favoritas do álbum oficial da Copa
- [ ] 🎭 **Sistema de Mascotes** — escolha entre os mascotes históricos da Copa e troque a aparência do Master pela do favorito
- [ ] 🖼️ **Figurinha Personalizada** — crie sua própria figurinha (não oficial) com foto tirada na hora ou da galeria
- [ ] 📰 **Notícias Diárias** — lesões, torcidas, feitos de jogadores e tudo que interessa ao torcedor
- [ ] 🧠 **Quiz Diário** — teste seus conhecimentos sobre Copa do Mundo e compare pontuações com os amigos
- [ ] 🌗 **Modo Claro / Escuro** — mais opções de personalização visual
- [ ] 📊 **Tela de Estatísticas** — estatísticas de times e jogadores
- [ ] 📡 **Placar ao Vivo e Escalações** — acompanhamento em tempo real (já em desenvolvimento)

---

## Equipe

Desenvolvido com 💙 por:

- **Ronald dos Santos de Jesus** — [@Ronald-Jesus](https://github.com/Ronald-Jesus)
- **Rodrigo Maya Mesquita** - [@RodrigoMesquita-code](https://github.com/RodrigoMesquita-code)

---

## Contexto Acadêmico

Este projeto foi desenvolvido no contexto do curso de **Ciência da Computação (CiC)** do **UNICEUB**, na disciplina de **Programação para Dispositivos Móveis (PDM)**.

> *Nota: seção inferida a partir do pacote do projeto (`br.uniceub.cic.pdm`) — ajuste ou remova caso não reflita o contexto correto.*

---

## Licença

Projeto de caráter educacional. Ajuste esta seção com a licença de sua escolha (MIT, Apache 2.0, etc.) ou substitua por "todos os direitos reservados", caso ainda não tenha decidido.

---

<div align="center">
<sub>⚽ Feito para quem não perde nem um minuto de Copa do Mundo.</sub>
</div>
