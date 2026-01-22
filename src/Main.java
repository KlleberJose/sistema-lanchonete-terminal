public class Main {
    public static void main(String[] args) {
        Carrinho c = new Carrinho();

        Item i1 = new Item(1, "Picanha Bovina", 46.89);
        Item i2 = new Item(2, "Picanha Suina", 23.75);
        Item i3 = new Item(3, "Peito de Frango", 21.40);
        Item i4 = new Item(4, "Doce de leite 400ml", 15.89);

        c.adicionarItem(i1);
        c.adicionarItem(i3);
        c.adicionarItem(i2);
        c.adicionarItem(i2);

        c.removerItem(2);

        c.adicionarItem(i4);

        c.calculaPreco();
    }
}
