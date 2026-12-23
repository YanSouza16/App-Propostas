import {Component, inject, OnInit, signal} from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { PropostaService } from './services/propostaService';
import {PropostaResponse} from './models/proposta.model';
import {Observable} from 'rxjs';

@Component({
  imports: [RouterOutlet],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App implements OnInit{
  protected readonly title = signal('Minhas Propostas');
  private propostas = signal<PropostaResponse[]>([]);
  private service = inject(PropostaService);



  ngOnInit() {

    this.service.listar().subscribe({
      next: (dados) => this.propostas.set(dados),
      error: (err) => console.error('erro: ', err),
    });

  }
  proposta(): <PropostaResponse[]> {
  this.service.listar().subscribe({next: (dados) => this.propostas.set(dados) });
return dados;
}

}

