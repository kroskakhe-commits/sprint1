import java.util.Random; // генерирует случайные числы
import java.util.Scanner; // импорт ввода данных с клавиатуры

public class Main {
    public static void main(String[] args) {
        String castle = "\uD83C\uDFF0";
        int sizeBoard = 5; // размер поля
        Person person = new Person(sizeBoard);// Создаем персонажа, передавая размер поля в конструктор
        int step = 0; // счетчик ходов
// создание игрового поля:
        String[][] board = new String[sizeBoard][sizeBoard]; // двумерный массив имя board 3 на 3
        for (int y = 0; y < sizeBoard; y++) {
            for (int x = 0; x < sizeBoard; x++) {
                board[y][x] = "  ";
            }
        }
        // РАЗМЕЩЕНИЕ МОНСТРОВ:
        // Формула: sizeBoard² - sizeBoard - 5
        int count_monster = sizeBoard * sizeBoard - sizeBoard - 5;
        Random r = new Random();
        // Создаем массив для хранения монстров (размер = количество монстров + 1)
        Monster[] arrMonster = new Monster[count_monster + 1];
        int count = 0; // Счетчик уже размещенных монстров
        Monster test; // Временная переменная для создания нового монстра
        // Цикл будет выполняться, пока не разместим нужное количество монстров
        // Пока не создали нужное количество монстров (count <= countMonster)
        while (count <= count_monster) {
            int monsterType = r.nextInt(3);
            if (monsterType == 0) {
                // Обычный монстр
                test = new Monster(sizeBoard);
            } else if (monsterType == 1) {
                // Большой монстр
                test = new BigMonster(sizeBoard);
            } else {
                // Маленький монстр
                test = new SmallMonster(sizeBoard);
            }
            if (board[test.getY()][test.getX()].equals("  ")) {

                // Если клетка свободна:
                // Ставим изображение монстра на игровое поле
                board[test.getY()][test.getX()] = test.getImage();

                // Сохраняем созданного монстра в массив arrMonster под индексом count
                arrMonster[count] = test;

                // Увеличиваем счетчик созданных монстров на 1
                // (переходим к созданию следующего монстра)
                count++;
            }
            // Если клетка занята - ничего не делаем, просто пробуем снова
            // (цикл продолжается, пока не создадим нужное количество монстров)
        }
// размещение замка
        int castleX = r.nextInt(sizeBoard); // колонка
        int castleY = 0; // 1 строка
        board[castleY][castleX] = castle; // помещаем на поле

//диалог
        System.out.println("Привет! Ты готов начать играть в игру? (Напиши: Да или Нет)");

        Scanner sc = new Scanner(System.in); // чтение ввода
        String answer = sc.nextLine(); // введённая строка сохраняется в переменную типа String с именем answer
        System.out.println("Ваш ответ:\t" + answer); // выводит

// обработка ответа
        switch (answer) {
            case "Да" -> {

                System.out.println("Выбери сложность игры(от 1 до 5):");
                int difficultGame = sc.nextInt();
                System.out.println("Выбранная сложность:\t" + difficultGame);

                int maxStep = 2;
// цикл с предусловием
                while (true) {
                    board[person.getY() - 1][person.getX() - 1] = person.getImage(); // размещаем персонажа
// отрисовка игрового поля:
                    outputBoard(board, person.getLive());

                    System.out.println("Введите куда будет ходить персонаж(ход возможен только по вертикали и горизонтали на одну клетку;" +
                            "\nКоординаты персонажа - (x: " + person.getX() + ", y: " + person.getY() + "))");
                    int x = sc.nextInt();
                    int y = sc.nextInt();
                   // System.out.println(x + ", " + y);

                    // проверка
                    if (person.MoveCorrect(x, y)) {
                        String next = board[y - 1][x - 1]; //Узнаем, что находится в клетке, куда хочет пойти игрок
                        if (next.equals("  ")) {
                            board[person.getY() - 1][person.getX() - 1] = "  "; // очищаем старую позицию
                            person.move(x, y); // перемещаем персонажа
                            step++; // увеличиваем счетчик ходов
                            System.out.println("Ход корректный; Новые координаты: " + person.getX() + ", " + person.getY() +
                                    "\nХод номер: " + step);
                        } else if (next.equals(castle)) {
                            System.out.println("Вы прошли игру!");
                            break;
                        } else {// Если в клетке МОНСТР (или что-то другое)
                            // Перебираем всех монстров в массиве
                            for (Monster monster : arrMonster) { // Проверяем, совпадает ли позиция монстра с целевой клеткой
                                if (monster.conflictPerson(x, y)) { // Если да - вызываем битву с монстром
                                    if (monster.taskMonster(difficultGame)) { // Игрок победил монстра
                                        board[person.getY() - 1][person.getX() - 1] = "  "; // Очищаем старую позицию
                                        person.move(x, y); // Перемещаем персонажа на клетку монстра
                    } else {
                                        // Игрок проиграл монстру
                                        person.downLive();  // Уменьшаем количество жизней
                                        if (person.getLive() <= 0) {
                                            System.out.println("💀 ИГРА ОКОНЧЕНА! У тебя закончились жизни! 💀");
                                            return;
                                        }
                                        System.out.println("❤️ Осталось жизней: " + person.getLive());
                                    }
                                    break;
                                }
                            }
                        }
                    } else {
                        System.out.println("Неккоректный ход");
                    }
                }
            }
            case "Нет" -> System.out.println("Жаль, приходи еще!");
            default -> System.out.println("Данные введены неккоректно");
        }
    }
    static void outputBoard(String[][] board, int live) {
        String leftBlock = "| "; // левая граница
        String rightBlock = "|"; // правая граница
        String wall = "+ —— + —— + —— + —— + —— +"; // горизонтальная граница

        for (String[] raw : board) {
            System.out.println(wall);
            for (String col : raw) {
                System.out.print(leftBlock + col + " ");
            }
            System.out.println(rightBlock);
        }
        System.out.println(wall);

        System.out.println("Live:\t" + live + "\n");
    }
}