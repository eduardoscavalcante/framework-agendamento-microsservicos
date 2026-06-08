# 🗓️ Framework de Agendamento & Reserva de Serviços Baseado em Microsserviços

Este repositório contém o ecossistema completo de um **Framework de Agendamento e Reserva de Serviços**, projetado sob os pilares de **Reuso de Software**, **Orientação a Objetos Reutilizável** e **Arquitetura de Microsserviços Distribuídos**. O projeto foi integralmente gerenciado através da metodologia ágil **Scrum**.

O objetivo principal deste projeto é mitigar o acoplamento rígido em sistemas de agendamento, fornecendo um esqueleto algorítmico abstrato (*White-box*) integrado a componentes reutilizáveis de caixa-preta (*Black-box*), permitindo que novas aplicações de negócio estendam o núcleo em pouquíssimas linhas de código.

---

## 🛠️ Arquitetura do Sistema e Técnicas de Reuso

O projeto implementa quatro níveis estratégicos de reuso de software:

1. **Framework (Design Pattern Template Method):** A classe central `FrameworkAgendamentoWeb` dita o fluxo invariante do ciclo de vida de uma reserva, expondo ganchos (*Hotspots*) para customização do domínio.
2. **Componentes de Software (Caixa-Preta):** Interfaces rígidas de desacoplamento (`IValidadorHorario`, `INotificacao`, `IDisponibilidade`) que blindam o núcleo contra mudanças em componentes periféricos.
3. **Microsserviços:** Distribuição física da inteligência do sistema para garantir escalabilidade horizontal e isolamento de dados.
4. **API Gateway:** Ponto único de entrada rodando na porta `8080` que atua no roteamento dinâmico e segurança das requisições para os microsserviços.

### Mapeamento de Portas e Infraestrutura

| Serviço | Porta | Banco de Dados | Descrição / Responsabilidade |
| :--- | :---: | :---: | :--- |
| **API Gateway** | `8080` | *N/A* | Roteador central e interceptador de tráfego de rede. |
| **Usuario-Service** | `8081` | MongoDB (NoSQL) | Autenticação, perfis e validação cadastral de clientes. |
| **Reserva-Service** | `8082` | PostgreSQL (Relacional) | Processamento de regras de agendamento e transações físicas. |

---

## 🧬 Hotspots Utilizados (Inversão de Controle)

O esqueleto do algoritmo invoca dois pontos de adaptação cruciais que devem ser subscritos pelas aplicações concretas:
* **`verificarRestricoesCliente()` (Hotspot 1):** Injeta validações específicas de elegibilidade (ex: checagem de carência em planos de saúde ou histórico de inadimplência em hotéis).
* **`calcularValorReserva()` (Hotspot 2):** Define a política financeira de cálculo de preço (ex: coparticipação médica ou taxas flutuantes de ISS/Limpeza em hotelaria).

---

## 🖥️ Aplicações Construídas (Amostras de Reuso)

O ecossistema conta com duas aplicações de domínios completamente distintos rodando de forma transparente sobre o mesmo framework:

* **MedicalBooking (Clínica Médica):** Sistema focado em consultas. Implementa regras de convênio, validação de carências e lógica de coparticipação financeira.
* **HotelBooking (Hotelaria / Resort):** Sistema focado em hospedagem. Processa diárias flutuantes, acréscimos fiscais de ISS e taxas dinâmicas de higienização ou limpeza extra.

---

## 🚀 Como Executar o Projeto

### Pré-requisitos
* Java Development Kit (JDK) 17 ou superior instalado.
* Maven 3.8+ configurado.
* Instâncias locais (ou via Docker) do MongoDB e PostgreSQL ativos.

### 1. Inicializando a Infraestrutura de Microsserviços
Em terminais separados, navegue até a pasta de cada microsserviço e execute:

# Iniciar o API Gateway
cd api-gateway
mvn spring-boot:run

# Iniciar o Serviço de Usuários
cd usuario-service
mvn spring-boot:run

### 2. Executando a Interface Visual (Apresentação)
Para validar o comportamento do framework em tempo real e interagir com os testes dinâmicos de sucesso e bloqueio apresentados na banca acadêmica, execute a classe visual do projeto:

# Executar a aplicação Swing de demonstração
mvn exec:java -Dexec.mainClass="com.framework.main.MainVisual"

# Iniciar o Serviço de Reservas
cd reserva-service
mvn spring-boot:run
