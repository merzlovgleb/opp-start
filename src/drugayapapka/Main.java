package drugayapapka;

import papka.User;

public class Main {
    void sendMoney(int amount, User sender, User receiver) {
        if (sender.equals(receiver)) {
            System.out.println("Нельзя перевести деньги самому себе");
        }
    }

    public static void main(String[] args) {
//        throw new Exception("я выбросил исключение");
        User misha = new User("карие",
                "Миша",
                "Темный",
                180,
                82.0,
                21,
                false,
                99
        );
        User vanya = new User("голубые",
                "Ваня",
                "Темно-русый",
                180,
                75.0,
                20,
                true,
                99
        );
        User vanya2 = new User("голубые",
                "Ваня",
                "Темно-русый",
                180,
                75.0,
                20,
                true,
                100
        );
        System.out.println(vanya.equals(vanya2));

        System.out.println(misha.name);

        try {
            misha.pizditGeev();
        } catch (Exception exception) {
            System.out.println("ты че мужик, мы в америке, здесь не пиздят геев, а ебутся в жопу все подряд");
        }

        System.out.println(vanya.name);
        misha.sendMoney(50);
        misha.sendMoney(100);
//        vanya.pizditGeev();
    }
}

