import {Component, inject, OnInit, signal} from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { PropostaService } from './services/propostaService';

@Component({
  imports: [RouterOutlet],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App implements OnInit{
  protected readonly title = signal('Minhas Propostas');
  private service = inject(PropostaService);

  ngOnInit() {
    this.service.listar().subscribe({
      next: (dados) => console.log('Propostas: ', dados),
      error: (err) => console.error('erro: ', err),
    });
  }


}

