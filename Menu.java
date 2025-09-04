class Drink {
    private String nome;
    private String descricao;

    public Drink(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }
}

public class Menu {
    public static void main(String[] args) {
        Drink[] drinks = {
                new Drink("GIN RED", "Gin, morango, tônica zero e espuma"),
                new Drink("GIN TÔNICA", "Gin, limão, tônica e especiarias"),
                new Drink("LONDON MULE", "Gin, limão, xarope de gengibre e espuma de gengibre"),
                new Drink("LAS VEGAS", "Gin, abacaxi, siciliano e hortelã"),
                new Drink("SUNRISE", "Gin, maracujá, hortelã e canela"),
                new Drink("CUCUMBER FIZZ", "Gin, lâminas de pepino, xarope de maçã verde e tônica"),
                new Drink("COCONUT BLUE", "Malibu, curaçau blue, leite de coco e suco de abacaxi")
        };

        System.out.println("=== MENU ANINHA25 ===");
        for (Drink d : drinks) {
            System.out.println(d.getNome() + " - " + d.getDescricao());
        }
    }
}
