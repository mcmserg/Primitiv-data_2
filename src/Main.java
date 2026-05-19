public class Main {

    public static void main(String[] args) {

        int bl = 100;  //Баланс клиента
        int client = 1100; // Пополнение счета
        int x = client / 100; //Пополнение счета делим на 100
        int clt = bl + client + x; // Итоговоя сумма с бонусами
        int cl = client + bl; // Без бонусов

        if (client > 1000) {
            System.out.println("Баланс с бонусами " + clt);
        } else {
            System.out.println("Баланс без бонусов " + cl);

        }



    }


}