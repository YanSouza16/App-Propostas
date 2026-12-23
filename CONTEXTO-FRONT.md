# Contexto: front Angular do App-Propostas

Documento de handoff para outro agente/sessão continuar o trabalho.

## Objetivo
O usuário (Yan) quer **aprender** a implementar o front em Angular para o backend `proposta-app-api`.
Modo combinado: **guiado, passo a passo**. O usuário escreve o código; o agente explica cada etapa,
dá desafios curtos e corrige erros. Não montar tudo sozinho. Responder em português.

## Backend (`proposta-app-api`, Spring Boot 4, Java 17, porta 8080)
- `POST /proposta` → body `PropostaRequest`, responde `201` com `PropostaResponse`.
- `GET /proposta` → lista de `PropostaResponse`.
- Request: `nome, sobrenome, telefone, cpf, renda, valorSolicitado, prazoPagamento`.
- Response: `id, nome, sobrenome, telefone, cpf, renda, valorSolicitadoFmt (string), prazoPagamento, aprovada (Boolean, null = pendente), observacao`.
- A aprovação é assíncrona via RabbitMQ (`aprovada` pode vir `null` logo após criar).
- Há `spring-boot-starter-websocket` no pom (possível evolução: status em tempo real).
- Requer MySQL (`propostadb`) e RabbitMQ locais.

### Pendência conhecida no backend: CORS
`config/CorsConfiguration.java` usa `allowedOrigins("http://localhost/")`.
Dois problemas: barra final e falta da porta. Precisa ser `http://localhost:4200`.
O usuário combinou de descobrir/corrigir isso sozinho (é um desafio didático) — dar dica antes da resposta.

## Front (`proposta-app-front`, Angular recente, standalone, signals)
Criado com `ng new`, CSS, sem SSR. Rodar: `cd proposta-app-front && ng serve` → http://localhost:4200

Feito:
- Passo 1: projeto criado; `app.ts` com `title = signal('Minhas Propostas')`.
- Passo 2 (parcial):
  - `app.config.ts` com `provideHttpClient()` ✔
  - `models/proposta.model.ts` com `PropostaRequest` e `PropostaResponse` ✔
  - `services/propostaService.ts` — classe `PropostaService` com `@Service()` (decorator gerado pelo CLI do usuário). **AINDA VAZIA.**
  - `app.ts` já injeta `PropostaService` e chama `listar().subscribe(...)` no `ngOnInit` (console.log).

**Próximo passo imediato:** o usuário precisa preencher `propostaService.ts`:
```ts
import { Service, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { PropostaRequest, PropostaResponse } from '../models/proposta.model';

@Service()
export class PropostaService {
  private http = inject(HttpClient);
  private api = 'http://localhost:8080/proposta';

  listar(): Observable<PropostaResponse[]> { return this.http.get<PropostaResponse[]>(this.api); }
  criar(p: PropostaRequest): Observable<PropostaResponse> { return this.http.post<PropostaResponse>(this.api, p); }
}
```
(Se `@Service` der erro de compilação, trocar por `@Injectable({ providedIn: 'root' })`.)
Depois: subir backend, abrir console (F12), esperar erro de CORS → corrigir CORS → ver `Propostas: []`.

Nota: o CLI do usuário gerou nomes sem sufixo; ele renomeou arquivos para `propostaService.ts` / `.spec.ts`.

## Atualização (fim da sessão de 2026-12-22)
- `propostaService.ts` **está completo e correto**: `listar()` (GET, `Observable<PropostaResponse[]>`) e
  `criar(dados: PropostaRequest)` (POST, `Observable<PropostaResponse>`). O usuário escreveu o `criar()` sozinho
  após dicas (erros corrigidos: faltava o 2º argumento do post; tipo de retorno era `PropostaRequest[]`).
- `app.ts` já chama `listar().subscribe(...)` no `ngOnInit` e loga no console.
- Backend confirmado no ar: `GET localhost:8080/proposta` no navegador retorna `[]`.
- Usuário se confunde com explicações longas — manter curto e mostrar "o que você tem hoje" vs "o que falta".
  Ele prefere que o agente **aponte os erros** e deixe ele corrigir.

## Atualização (2026-12-23) — CORS resolvido, passo 3 em andamento
- **CORS resolvido.** `CorsConfiguration.java` agora tem
  `.allowedOrigins("http://localhost/", "http://localhost:4200/")` e o front recebe `Propostas: Array(0)` no console.
  (O agente havia afirmado que a barra final quebrava; está errado: o Spring remove a barra final. O que quebrava
  era `localhost/4200/`.) Erro `ERR_CONNECTION_REFUSED`/status 0 = backend desligado, não CORS.
- Passos 1 e 2 **concluídos**: front chama `GET /proposta` com sucesso.
- **Passo 3 (WIP): mostrar propostas na tela.** Desafio dado ao usuário:
  a) em `app.ts`, signal `propostas = signal<PropostaResponse[]>([])` e `next: (dados) => this.propostas.set(dados)`;
  b) em `app.html`, apagar o conteúdo padrão, mostrar título e "Nenhuma proposta" via `@if (propostas().length === 0)`.
- **Estado do `app.ts` no último commit NÃO COMPILA.** Problemas a apontar ao usuário (sem entregar pronto):
  1. Método `proposta(): <PropostaResponse[]> {...}` tem sintaxe inválida (`<...>` sem `Observable`/tipo) e
     `return dados;` usa uma variável fora de escopo. Esse método é desnecessário: o `ngOnInit` já preenche o signal.
  2. `propostas` está `private`; o template (`app.html`) só enxerga membros `protected`/`public`
     (como o `title`, que é `protected readonly`). Trocar para `protected`.
  3. Import `Observable` não usado em `app.ts`.
- `app.html` ainda é o padrão do Angular (não foi alterado).
- Próximo após o passo 3: formulário (passo 4).

## Roadmap restante
3. Componente de listagem (`@for`, `@if`, async/signals) mostrando as propostas e status (pendente/aprovada/negada).
4. Formulário com Reactive Forms (`FormBuilder`, `Validators`, validação de CPF) → `criar()`.
5. Rotas (`app.routes.ts`), navegar do formulário para a lista após o `201`.
6. Atualização do status: botão recarregar/polling, depois WebSocket.
7. Tratamento de erros e estados de loading.

## Estado do git
Branch `feature-angular-front`. Push inicialmente negado (403): o Git local está logado como `YanNacef`
e o repo é de `YanSouza16`. Se o push ainda não foi feito, resolver credenciais/colaborador antes.
Alterações em `.idea/` e no backend (`pom.xml`, `PropostaAppApiApplication.java`) não fazem parte deste trabalho.
