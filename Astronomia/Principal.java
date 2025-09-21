public class Principal {
    public static void main(String[] args) {
        // Criando objetos com dados reais
        Planeta urano = new Planeta(
                "Urano",
                "Sistema Solar",
                8.681E25f,
                50724f,
                new String[]{"Gelo", "Hidrogênio", "Hélio", "Metano"},
                "Órbita do Sol",
                24,
                true,
                false,
                "Sistema Solar"
        );

        // Planeta Júpiter 
        Planeta jupiter = new Planeta(
                "Júpiter",
                "Sistema Solar",
                1.898E27f,   // massa em kg
                139820f,     // diâmetro em km
                new String[]{"Hidrogênio", "Hélio"},
                "Órbita do Sol",
                95,          // luas conhecidas
                true,        // tem anéis
                false,       // não tem vida
                "Sistema Solar"
        );

        // Estrela Sirius A
        Estrela siriusA = new Estrela(
                "Sirius A",
                "Constelação do Cão Maior",
                3.978E30f,
                2400000f,
                new String[]{"Hidrogênio", "Hélio"},
                "Órbita com Sirius B",
                "A1V",
                24.4f,
                "Sequência Principal",
                "Anã Branca-Azulada",
                9940f
        );

        // Estrela Alpha Centauri A (fora do Sistema Solar)
        Estrela alphaCentauriA = new Estrela(
                "Alpha Centauri A",
                "Constelação do Centaurus",
                2.188E30f,       // massa em kg
                1702200f,        // diâmetro em km
                new String[]{"Hidrogênio", "Hélio"},
                "Órbita com Alpha Centauri B",
                "G2V",           // tipo espectral
                1.519f,          // luminosidade em relação ao Sol (usei ponto decimal)
                "Sequência Principal G",
                "Estrela Amarelada",
                5800f            // temperatura em Kelvin (usei 5800f)
        );

        // Asteroide Apophis
        Asteroide apophis = new Asteroide(
                "Apophis",
                "Órbita próxima à Terra",
                2.699E10f,
                370f,
                new String[]{"Rocha", "Níquel", "Ferro"},
                "Órbita Solar",
                "Aten",
                "NEO",
                true
        );

        // Asteroide Electra
        Asteroide electra = new Asteroide(
                "130 Electra",
                "Órbita próxima ao Sol",
                6.606E18f,
                3.3325E4f,
                new String[]{"Água", "Níquel", "Ferro"},
                "Órbita Solar",
                "Espectral G",
                "Não tem",
                false
        );

        // Imprimindo os dados (corrigi nomes/maiúsculas e adicionei ; faltantes)
        urano.imprimirDados();
        jupiter.imprimirDados();
        siriusA.imprimirDados();
        alphaCentauriA.imprimirDados();
        apophis.imprimirDados();
        electra.imprimirDados();
    }
}
