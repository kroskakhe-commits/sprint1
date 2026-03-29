import java.util.Scanner; // Импортируем Scanner для ввода данных от пользователя

/**
 Класс BigMonster наследуется от класса Monster
 Представляет собой "большого монстра"
 */
public class BigMonster extends Monster {
    private String image = "\uD83D\uDC79";
    BigMonster(int sizeBoard) {
        super(sizeBoard);
    }
    public String getImage() {
        return image;
    }
    // переопредилим метод:
    /**
     * Переопределенный метод битвы с монстром из родительского класса Monster
     * В зависимости от сложности игры генерирует математическую задачу
     *
     * @param difficultGame - уровень сложности игры (1 - легкий, 2 - средний, 3 - сложный и т.д.)
     * @return true - если игрок правильно решил задачу и победил монстра, false - если ошибся и проиграл
     */
    @Override
    public boolean taskMonster(int difficultGame) {
        // Сообщаем игроку, что нужно решить задачу
        System.out.println("Решите задачу:");

        // Проверяем уровень сложности
        if (difficultGame == 1) {
            // Если сложность = 1 (легкий уровень), вызываем упрощенную версию задачи
            // Используем метод taskMonster() без параметров
            return taskMonster();
        } else {
            // Для сложности 2 и выше генерируем более сложный математический пример

            // Генерируем первое число x в диапазоне, который зависит от сложности
            // Например: difficultGame=2 → от 10 до 20; difficultGame=3 → от 20 до 30
            int x = r.nextInt(10 * (difficultGame - 1), 10 * difficultGame);

            // Генерируем второе число y (аналогично x)
            int y = r.nextInt(10 * (difficultGame - 1), 10 * difficultGame);

            // Генерируем третье число z в более широком диапазоне
            // Например: difficultGame=2 → от 100 до 200; difficultGame=3 → от 200 до 300
            int z = r.nextInt(100 * (difficultGame - 1), 100 * difficultGame);

            // Вычисляем правильный ответ: сначала умножаем x на y, потом вычитаем z
            int trueAnswer = x * y - z;

            // Выводим пример на экран для игрока
            System.out.println("Реши пример: " + x + " * " + y + " - " + z + " = ?");

            // Создаем сканер для чтения ввода с клавиатуры
            Scanner sc = new Scanner(System.in);

            // Считываем ответ, который ввел игрок
            int ans = sc.nextInt();

            // Проверяем, совпадает ли ответ игрока с правильным ответом
            if (trueAnswer == ans) {
                // Если ответ верный - игрок победил монстра
                System.out.println("Верно! Ты победил монстра");
                return true;  // Возвращаем true (победа)
            }

            // Если ответ неверный - игрок проиграл битву
            System.out.println("Ты проиграл эту битву!");
            return false;  // Возвращаем false (поражение)
        }
    }

    /**
     * Упрощенная версия битвы с монстром (без параметров)
     * Используется для легкого уровня сложности (difficultGame = 1)
     *
     * @return результат битвы (true - победа, false - поражение)
     */
    public boolean taskMonster() {
        // Вызываем метод родительского класса Monster с параметром 0
        // super - обращение к родительскому классу
        // taskMonster(0) - метод из Monster, который, вероятно, генерирует простую задачу
        // Передаем 0, что означает базовый (самый простой) уровень сложности
        return super.taskMonster(1);
    }
}