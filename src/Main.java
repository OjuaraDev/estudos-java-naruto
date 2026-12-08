public class Main {
    static void main() {

        String nome1 = "Naruto Uzumaki";
        int idade1 = 14;
        String missão1 = "Cuidar do Konehamaru";
        char nivelMissão1 = 'E';
        String statusMissão1 = "Não possue idade para essa missão";

        if (idade1 < 15){
            if (nivelMissão1 == 'E' || nivelMissão1 == 'D' || nivelMissão1== 'C'){
                statusMissão1 = "Missão Concluida";
            } else {
                statusMissão1 = "Não possue idade para essa missão";
            }
        } else if (idade1 >=15 && idade1 <18) {
            if (nivelMissão1 == 'E' || nivelMissão1 == 'D' || nivelMissão1 == 'C' || nivelMissão1 == 'B' || nivelMissão1 == 'A'){
                statusMissão1 = "Missão Concluida";
            }
        } else {
            statusMissão1 = "Missão Concluida";
        }

        System.out.println("""
                Nome do ninja: %s
                Idade do ninja: %d
                Missão: %s
                Nivel da Missão: %c
                Status: %s
                """.formatted(nome1,idade1,missão1,nivelMissão1,statusMissão1));

        String nome2 = "Sasuke Uchiha";
        int idade2 = 17;
        String missão2 = "Matar Itachi";
        char nivelMissão2 = 'S';
        String statusMissão2 = "Não possue idade para essa missão";

        if (idade2 < 15){
            if (nivelMissão2 == 'E' || nivelMissão2 == 'D' || nivelMissão2== 'C'){
                statusMissão2 = "Missão Concluida";
            } else {
                statusMissão2 = "Não possue idade para essa missão";
            }
        } else if (idade2 >=15 && idade2 <18) {
            if (nivelMissão2 == 'E' || nivelMissão2 == 'D' || nivelMissão2 == 'C' || nivelMissão2 == 'B' || nivelMissão2 == 'A'){
                statusMissão2 = "Missão Concluida";
            }
        } else {
            statusMissão2 = "Missão Concluida";
        }

        System.out.println("""
                Nome do ninja: %s
                Idade do ninja: %d
                Missão: %s
                Nivel da Missão: %c
                Status: %s
                """.formatted(nome2,idade2,missão2,nivelMissão2,statusMissão2));

        String nome3 = "Shino Aburame";
        int idade3 = 16;
        String missão3 = "Matar os insetos do corona virus";
        char nivelMissão3 = 'A';
        String statusMissão3 = "Não possue idade para essa missão";

        if (idade3 < 15){
            if (nivelMissão3 == 'E' || nivelMissão3 == 'D' || nivelMissão3== 'C'){
                statusMissão3 = "Missão Concluida";
            } else {
                statusMissão3 = "Não possue idade para essa missão";
            }
        } else if (idade3 >=15 && idade3 <18) {
            if (nivelMissão3 == 'E' || nivelMissão3 == 'D' || nivelMissão3 == 'C' || nivelMissão3 == 'B' || nivelMissão3 == 'A'){
                statusMissão3 = "Missão Concluida";
            }
        } else {
            statusMissão3 = "Missão Concluida";
        }

        System.out.println("""
                Nome do ninja: %s
                Idade do ninja: %d
                Missão: %s
                Nivel da Missão: %c
                Status: %s
                """.formatted(nome3,idade3,missão3,nivelMissão3,statusMissão3));
    }
}