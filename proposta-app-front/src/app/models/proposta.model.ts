export interface PropostaRequest{
  nome: string;
  sobrenome: string;
  telefone: string;
  cpf: string;
  renda: number
  valorSolicitado: number;
  prazoPagamento: number;
}

export interface PropostaResponse {
  id: number;
  sobrenome: string;
  telefone: string;
  cpf: string;
  renda: number;
  valorSolicitadoFmt: string;
  prazoPagamento: number;
  aprovada: boolean | null;
  observacao: string | null;

}
