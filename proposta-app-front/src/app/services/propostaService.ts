import { Service, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { PropostaRequest, PropostaResponse } from '../models/proposta.model';
@Service()
export class PropostaService {

  private http = inject(HttpClient);
  private api = 'http://localhost:8080/proposta';

   listar(): Observable<PropostaResponse[]> {
     return this.http.get<PropostaResponse[]>(this.api);
   }
   criar(dados: PropostaRequest): Observable<PropostaResponse> {
     return this.http.post<PropostaResponse>(this.api, dados);
   }

}
