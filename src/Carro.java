public class Carro {
    private boolean ligado;
    private double velocidade;
    private int marcha;

    public Carro() {
        this.ligado = false;
        this.marcha = 0;
        this.velocidade = 0.00;
    }

    public void ligarCarro(){
        if(!this.ligado) {
            this.ligado = true;
            System.out.println("Carro Ligado");
        } else {
            this.ligado = false;
            this.velocidade = 0.00;
            System.out.println("Carro Desligado e velocidade zerada.");
        }
    }

    public void acelerar() {
        if (!this.ligado) {
            System.out.println("Seu veículo precisa estar ligado.");
            return;
        }

        if (marcha == 0) {
            System.out.println("Você está no neutro, suba uma marcha para começar a acelerar.");
            return;
        }

        int[] limitesPorMarcha = {0, 20, 40, 60, 80, 100, 120};


        int limiteAtual = limitesPorMarcha[marcha];

        if (this.velocidade < limiteAtual) {
            this.velocidade++;
            System.out.println("Velocidade aumentada para: " + this.velocidade + " km/h");
        } else {
            System.out.println("Marcha insuficiente (limite da " + marcha + "ª marcha atingido). Suba a marcha!");
        }

    }

    public void desacelerar(){
        if (!this.ligado) {
            System.out.println("Seu veículo precisa estar ligado.");
            return;
        }

        int[] limitesPorMarcha = {0, 0, 20, 40, 60, 80, 100};


        int limiteAtual = limitesPorMarcha[this.marcha];

        if (this.velocidade > limiteAtual) {
            this.velocidade--;
            System.out.println("Velocidade diminuída para: " + this.velocidade + " km/h");
        } else {
            System.out.println("Marcha insuficiente (limite da " + this.marcha + "ª marcha atingido). desça a marcha!");
        }
    }

    public void getVelocidade(){
        System.out.println("Velocidade atual: " + this.velocidade + " km/h");
    }

    public void trocarMarcha(int marcha) {
        if (!this.ligado) {
            System.out.println("Seu veículo precisa estar ligado.");
            return;
        }

        if(marcha < 0 || marcha > 6){
            System.out.println("Identificado de marcha invalido.");
            return;
        }

        int[] velocidadeNecessaria = {0, 0, 20, 40, 60, 80, 100};

        if(this.velocidade == velocidadeNecessaria[marcha]){
            this.marcha = marcha;
            System.out.println("Troca de marcha realizada com sucesso!");
        } else {
            if(this.velocidade > velocidadeNecessaria[marcha]){
                System.out.println("Velocidade insuficiente para troca de marcha, desacelere");
            } else {
                System.out.println("Velocidade insuficiente para troca de marcha, acelere mais ");
            }
        }

    }

    public void virar(int direcao){
        if(!this.ligado){
            System.out.println("Seu veiculo está desligado.");
            return;
        }
        if(direcao < 1 || direcao > 2){
            System.out.println("Valor inválido");
            return;
        }

        String d = direcao == 1 ? "esquerda" : "direita";

        if(this.velocidade < 40.0){
            System.out.println("Você está virando a " + d);
        }
    }

}
