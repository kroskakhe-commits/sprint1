import java.util.Scanner; // Импортируем Scanner для ввода данных от пользователя
public class SmallMonster extends Monster {
    private String image = "\uD83D\uDC2D";
    SmallMonster(int sizeBoard) {
        super(sizeBoard);  // вызываем конструктор родительского класса Monster
    }
    /**
     * Переопределяем геттер для получения изображения монстра
     * @return изображение маленького монстра
     */
    @Override
    public String getImage() {
        return image;
    }

    /**
     * Переопределяем сеттер для установки изображения
     */
    @Override
    public void setImage(String image) {
        this.image = image;
    }
    @Override
    public boolean taskMonster(int difficultGame) {
        System.out.println("🐭 Маленький монстр пищит: 'Отгадай мою загадку!' 🐭");
        if (difficultGame == 1) {
            return easyRiddle();  // легкий уровень - простая загадка
        } else if (difficultGame <= 3) {
            return logicRiddle();  // средний уровень - логическая загадка
        } else {
            return trickyQuestion();  // сложный уровень - вопрос с подвохом
        }
    }
    /**
     * Легкая загадка для 1 уровня сложности
     */
    private boolean easyRiddle() {
        System.out.println("Загадка: Висит груша, нельзя скушать. Что это?");
        System.out.println("Варианты: 1 - лампа, 2 - яблоко, 3 - груша");
        System.out.print("Введи номер ответа (1, 2 или 3): ");

        Scanner sc = new Scanner(System.in);
        int answer = sc.nextInt();

        if (answer == 1) {
            System.out.println("Верно! Это лампочка! Ты победил маленького монстра! 🎉");
            return true;
        }
        System.out.println("Неверно! Маленький монстр убежал! 😄");
        return false;
    }

    /**
     * Логическая загадка для среднего уровня
     */
    private boolean logicRiddle() {
        System.out.println("Загадка: Что становится больше, если его поставить вверх ногами?");
        System.out.println("Подсказка: это число...");
        System.out.print("Введи ответ (число): ");

        Scanner sc = new Scanner(System.in);
        int answer = sc.nextInt();

        if (answer == 6) {
            System.out.println("Верно! Цифра 6 переворачивается в 9 и становится больше! 🎉");
            return true;
        }
        System.out.println("Неверно! Маленький монстр смеется над тобой! 😜");
        return false;
    }

    /**
     * Хитрый вопрос для высокого уровня сложности (с математическим подвохом)
     */
    private boolean trickyQuestion() {
        // Генерируем числа для вопроса с подвохом
        int a = r.nextInt(15);
        int b = r.nextInt(10);

        System.out.println("Внимание! Вопрос с подвохом:");
        System.out.println("Сколько будет " + a + " + " + b + " - " + a + "?");
        System.out.print("Твой ответ: ");

        Scanner sc = new Scanner(System.in);
        int answer = sc.nextInt();

        int trueAnswer = b;

        if (answer == trueAnswer) {
            System.out.println("Ого! Ты заметил подвох! Маленький монстр удивлен и сдается! 🏆");
            return true;
        }
        System.out.println("Ха-ха! Ты попался!");
        System.out.println("Маленький монстр победил! 😈");
        return false;
    }

    /**
     * Упрощенная версия (для совместимости с родительским методом без параметров)
     */
    public boolean taskMonster() {
        return taskMonster(1);
    }
}
