# ☀ Solar: Calculadora de Energia Solar

Aplicação web em **Java + Spring Boot** para cadastrar clientes e simular sistemas de energia solar fotovoltaica.
Para cada cliente, o sistema calcula a quantidade de painéis, a potência instalada, a geração mensal, o custo estimado,
a economia na conta de luz e o tempo de retorno do investimento (payback).

Trabalho da disciplina de **Programação Orientada a Objetos**.

## Tecnologias

- Java 17
- Spring Boot (Spring Web, Spring Data JDBC)
- Thymeleaf (HTML, CSS e JavaScript no front-end)
- PostgreSQL (hospedado no Supabase)
- Maven
- Docker (deploy no Render)

## Funcionalidades

- **Clientes**: cadastrar, listar, ver detalhes, editar e excluir.
- **Simulações**: escolher o cliente, o tipo de sistema, o consumo (kWh), a tarifa, a irradiação e o painel; calcular; salvar o resultado e consultar o histórico.

## Conceitos de POO aplicados

| Conceito | Onde |
|---|---|
| **Encapsulamento** | `Cliente` e `Simulacao`: atributos privados com getters/setters. `setCpf` guarda só os dígitos do CPF. |
| **Abstração** | `SistemaSolar` é uma classe abstrata: define o que todo sistema tem (perdas, custo, economia) sem implementar. |
| **Herança** | `SistemaOnGrid` e `SistemaOffGrid` estendem `SistemaSolar`; `SistemaHibrido` estende `SistemaOnGrid`. |
| **Polimorfismo** | `CalculadoraSolar` chama `custoInstalacao()` e `economiaMensal()` sem saber a subclasse; cada tipo calcula do seu jeito. |
| **Sobrescrita** | `@Override` em `getPerdas()`, `custoAdicional()` e `economiaMensal()`. |
| **Enum como fábrica** | `TipoSistema` cria o objeto `SistemaSolar` correto a partir do valor salvo no banco. |
| **Camadas** | `model` (entidades), `repository` (acesso a dados), `service` (regra de negócio), `controller` (rotas). |

## Fórmulas da simulação

```
consumo diário        = consumo mensal / 30
potência necessária   = consumo diário / (irradiação × eficiência)
quantidade de painéis = arredonda para cima (potência × 1000 / W do painel)
geração mensal        = potência real × irradiação × 30 × eficiência
custo                 = potência × R$ 3.800/kWp + adicional do tipo (baterias)
economia mensal       = energia compensada × tarifa
payback (anos)        = custo / (economia mensal × 12)
```

| Tipo | Perdas | Custo adicional | Economia |
|---|---|---|---|
| On-grid | 20% | - | consumo − 50 kWh (taxa mínima) |
| Híbrido | 22% | R$ 15.000 (baterias) | consumo − 50 kWh (taxa mínima) |
| Off-grid | 30% | R$ 4.500 por kWp (baterias) | todo o consumo |

> Valores aproximados, para fins didáticos.

## Estrutura

```
src/main/java/com/trabalho/solar
├── SolarApplication.java
├── controller/   MenuController, ClienteController, SimulacaoController
├── model/        Cliente, Simulacao
│   └── sistema/  SistemaSolar (abstrata), SistemaOnGrid, SistemaHibrido, SistemaOffGrid, TipoSistema
├── repository/   ClienteRepository, SimulacaoRepository
└── service/      CalculadoraSolar
src/main/resources
├── application.yaml
├── schema.sql    (cria as tabelas automaticamente)
├── templates/    páginas Thymeleaf
└── static/       css/style.css, js/menu.js
```

## Como rodar localmente

1. Tenha o **JDK 17** instalado.
2. Copie `db.properties.example` para `db.properties` e preencha com os dados do seu PostgreSQL/Supabase.
3. Rode:
   ```bash
   ./mvnw spring-boot:run
   ```
   (ou abra `SolarApplication.java` no VS Code e clique em **Run**)
4. Acesse http://localhost:8080

As tabelas `cliente` e `simulacao` são criadas automaticamente pelo `schema.sql`.

## Testes

```bash
./mvnw test -Dtest=CalculadoraSolarTest
```

## Deploy no Render

1. Crie um **Web Service** no Render apontando para este repositório (Runtime: **Docker**).
2. Em **Environment**, adicione:
   - `DB_URL` = `jdbc:postgresql://HOST:6543/postgres?sslmode=require&prepareThreshold=0`
     (no Supabase, use o **Transaction pooler**, porta 6543; o `prepareThreshold=0` é obrigatório nesse modo)
   - `DB_USER` = usuário do banco
   - `DB_PASSWORD` = senha do banco
3. Faça o deploy. O Render define a variável `PORT` automaticamente.
