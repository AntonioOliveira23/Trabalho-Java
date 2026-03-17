import java.util.ArrayList;
import java.util.Locale;

public class QuizJava {
    static void main(String[] args) {
        Cabecalho c = new Cabecalho();
        c.mostrarCabecalho();

        double contador = 0;
        double porcentagemDeAcerto;
        String resposta;
        Boolean respostacerta;

        Questao pergunta1 = new Questao();
        pergunta1.pergunta = "1 - Em qual país foi gravada grande parte da triologia de filmes 'O Senhor doa Anéis'?";
        pergunta1.opcaoA = "A: Espanha";
        pergunta1.opcaoB = "B: Noruega";
        pergunta1.opcaoC = "C: Nova Zelândia";
        pergunta1.opcaoD = "D: Islândia";
        pergunta1.opcaoE = "E: Holanda";
        pergunta1.correta = "C";
        pergunta1.escrevaQuestao();
        resposta = pergunta1.leiaResposta();
        respostacerta = pergunta1.isCorreta(resposta);
        if(respostacerta){
            contador += 1;
        }

        Questao pergunta2 = new Questao();
        pergunta2.pergunta = "2 - Qual país foi responsável por levar o primeiro ser humano à lua em 1969?";
        pergunta2.opcaoA = "A: Rússia";
        pergunta2.opcaoB = "B: Canadá";
        pergunta2.opcaoC = "C: Japão";
        pergunta2.opcaoD = "D: China";
        pergunta2.opcaoE = "E: Estados Unidos";
        pergunta2.correta = "E";
        pergunta2.escrevaQuestao();
        resposta = pergunta2.leiaResposta();
        respostacerta = pergunta2.isCorreta(resposta);
        if(respostacerta){
            contador += 1;
        }

        Questao pergunta3 = new Questao();
        pergunta3.pergunta = "3 - Qual país é conhecido pela produção de chocolate de alta qualidade?";
        pergunta3.opcaoA = "A: Suiça";
        pergunta3.opcaoB = "B: Brasil";
        pergunta3.opcaoC = "C: Alemanha";
        pergunta3.opcaoD = "D: Finlândia";
        pergunta3.opcaoE = "E: África do Sul";
        pergunta3.correta = "A";
        pergunta3.escrevaQuestao();
        resposta = pergunta3.leiaResposta();
        respostacerta = pergunta3.isCorreta(resposta);
        if(respostacerta){
            contador += 1;
        }

        Questao pergunta4 = new Questao();
        pergunta4.pergunta = "4 - Qual desses países sediou a copa do mundo de 1982?";
        pergunta4.opcaoA = "A: Espanha";
        pergunta4.opcaoB = "B: Itália";
        pergunta4.opcaoC = "C: México";
        pergunta4.opcaoD = "D: Venezuela";
        pergunta4.opcaoE = "E: Chile";
        pergunta4.correta = "A";
        pergunta4.escrevaQuestao();
        resposta = pergunta4.leiaResposta();
        respostacerta = pergunta4.isCorreta(resposta);
        if(respostacerta) {
            contador += 1;
        }

        Questao pergunta5 = new Questao();
        pergunta5.pergunta = "5 - Onde está localizado o Monte Everest?";
        pergunta5.opcaoA = "A: Japão";
        pergunta5.opcaoB = "B: Chile";
        pergunta5.opcaoC = "C: Portugal";
        pergunta5.opcaoD = "D: Nepal";
        pergunta5.opcaoE = "E: Vietnã";
        pergunta5.correta = "D";
        pergunta5.escrevaQuestao();
        resposta = pergunta5.leiaResposta();
        respostacerta = pergunta5.isCorreta(resposta);
        if(respostacerta) {
            contador += 1;
        }

        Questao pergunta6 = new Questao();
        pergunta6.pergunta = "6 - Em questão de território, qual o maior país do mundo?";
        pergunta6.opcaoA = "A: Estados Unidos";
        pergunta6.opcaoB = "B: China";
        pergunta6.opcaoC = "C: Rússia";
        pergunta6.opcaoD = "D: Índia";
        pergunta6.opcaoE = "E: Brasil";
        pergunta6.correta = "C";
        pergunta6.escrevaQuestao();
        resposta = pergunta6.leiaResposta();
        respostacerta = pergunta6.isCorreta(resposta);
        if(respostacerta) {
            contador += 1;
        }

        Questao pergunta7 = new Questao();
        pergunta7.pergunta = "7 - Em qual país nasceu o Taekwondo?";
        pergunta7.opcaoA = "A: Tailândia";
        pergunta7.opcaoB = "B: Coreia do Sul";
        pergunta7.opcaoC = "C: Japão";
        pergunta7.opcaoD = "D: Vietnã";
        pergunta7.opcaoE = "E: China";
        pergunta7.correta = "B";
        pergunta7.escrevaQuestao();
        resposta = pergunta7.leiaResposta();
        respostacerta = pergunta7.isCorreta(resposta);
        if(respostacerta) {
            contador += 1;
        }

        Questao pergunta8 = new Questao();
        pergunta8.pergunta = "8 - Em qual país está localizado o Salar de Uyuni, o maior deserto de sal do mundo?";
        pergunta8.opcaoA = "A: Angola";
        pergunta8.opcaoB = "B: Egito";
        pergunta8.opcaoC = "C: Chile";
        pergunta8.opcaoD = "D: Bolívia";
        pergunta8.opcaoE = "E: Paraguai";
        pergunta8.correta = "D";
        pergunta8.escrevaQuestao();
        resposta = pergunta8.leiaResposta();
        respostacerta = pergunta8.isCorreta(resposta);
        if(respostacerta) {
            contador += 1;
        }

        Questao pergunta9 = new Questao();
        pergunta9.pergunta = "9 - O filme de animação 'Viva - A vida é uma festa', é inspirada na cultura de qual país?";
        pergunta9.opcaoA = "A: Moçambique";
        pergunta9.opcaoB = "B: França";
        pergunta9.opcaoC = "C: Chile";
        pergunta9.opcaoD = "D: Nigéria";
        pergunta9.opcaoE = "E: México";
        pergunta9.correta = "E";
        pergunta9.escrevaQuestao();
        resposta = pergunta9.leiaResposta();
        respostacerta = pergunta9.isCorreta(resposta);
        if(respostacerta) {
            contador += 1;
        }

        Questao pergunta10 = new Questao();
        pergunta10.pergunta = "10 - Onde nasceu Freddie Mercury?";
        pergunta10.opcaoA = "A: Peru";
        pergunta10.opcaoB = "B: Reino Unido";
        pergunta10.opcaoC = "C: Paquistão";
        pergunta10.opcaoD = "D: Sudão";
        pergunta10.opcaoE = "E: Tanzânia";
        pergunta10.correta = "E";
        pergunta10.escrevaQuestao();
        resposta = pergunta10.leiaResposta();
        respostacerta = pergunta10.isCorreta(resposta);
        if(respostacerta) {
            contador += 1;
        }

        Questao pergunta11 = new Questao();
        pergunta11.pergunta = "11 - De qual país é a equipe Sauber(Fórmula 1)?";
        pergunta11.opcaoA = "A: Suiça";
        pergunta11.opcaoB = "B: Turquia";
        pergunta11.opcaoC = "C: Ítalia";
        pergunta11.opcaoD = "D: Áustria";
        pergunta11.opcaoE = "E: Alemanha";
        pergunta11.correta = "A";
        pergunta11.escrevaQuestao();
        resposta = pergunta11.leiaResposta();
        respostacerta = pergunta11.isCorreta(resposta);
        if(respostacerta) {
            contador += 1;
        }

        Questao pergunta12 = new Questao();
        pergunta12.pergunta = "12 - Em qual país ocorreu o dia D durante a Segunda Guerra Mundial?";
        pergunta12.opcaoA = "A: Inglaterra";
        pergunta12.opcaoB = "B: França";
        pergunta12.opcaoC = "C: Ítalia";
        pergunta12.opcaoD = "D: Polônia";
        pergunta12.opcaoE = "E: Alemanha";
        pergunta12.correta = "B";
        pergunta12.escrevaQuestao();
        resposta = pergunta12.leiaResposta();
        respostacerta = pergunta12.isCorreta(resposta);
        if(respostacerta) {
            contador += 1;
        }

        Questao pergunta13 = new Questao();
        pergunta13.pergunta = "13 - Qual o país considerado mais quente do mundo?";
        pergunta13.opcaoA = "A: Catar";
        pergunta13.opcaoB = "B: Arábia Saudita";
        pergunta13.opcaoC = "C: Líbia";
        pergunta13.opcaoD = "D: Burkina Faso";
        pergunta13.opcaoE = "E: Somália";
        pergunta13.correta = "D";
        pergunta13.escrevaQuestao();
        resposta = pergunta13.leiaResposta();
        respostacerta = pergunta13.isCorreta(resposta);
        if(respostacerta) {
            contador += 1;
        }

        Questao pergunta14 = new Questao();
        pergunta14.pergunta = "14 - Em qual país acontece o festival conhecido como Carnaval?";
        pergunta14.opcaoA = "A: Brasil";
        pergunta14.opcaoB = "B: Irã";
        pergunta14.opcaoC = "C: Equador";
        pergunta14.opcaoD = "D: Ucrânia";
        pergunta14.opcaoE = "E: Groenlândia";
        pergunta14.correta = "A";
        pergunta14.escrevaQuestao();
        resposta = pergunta14.leiaResposta();
        respostacerta = pergunta14.isCorreta(resposta);
        if(respostacerta) {
            contador += 1;
        }

        Questao pergunta15 = new Questao();
        pergunta15.pergunta = "15 - Onde nasceu o jogador de futebol Lionel Messi?";
        pergunta15.opcaoA = "A: Portugal";
        pergunta15.opcaoB = "B: Estados Unidos";
        pergunta15.opcaoC = "C: Argentina";
        pergunta15.opcaoD = "D: Espanha";
        pergunta15.opcaoE = "E: Sérvia";
        pergunta15.correta = "C";
        pergunta15.escrevaQuestao();
        resposta = pergunta15.leiaResposta();
        respostacerta = pergunta15.isCorreta(resposta);
        if(respostacerta) {
            contador += 1;
        }

        porcentagemDeAcerto = (contador / 15);
        System.out.println("Número de acertos: " + contador);
        System.out.println("Porcentagem de acerto: " + String.format("%.2f%%", porcentagemDeAcerto * 100));
        System.out.println("Fim do programa! Obrigado por responder!");






    }
}
