import java.util.Random;
import java.util.Scanner;
public class Monster {
    private String image = "\uD83E\uDDDF\u200D";
    private final int x, y; // Координаты монстра (final - нельзя изменить после создания)
    Random r = new Random();
    // КОНСТРУКТОР - создает монстра со случайными координатами
    Monster(int sizeBoard){
        this.y = r.nextInt(sizeBoard - 1); // r.nextInt(2) генерирует числа: 0 или 1
        this.x = r.nextInt(sizeBoard);// r.nextInt(3) генерирует числа: 0, 1, 2
    }

    public String getImage() {
        return image;
    }

    public int getY() {
        return y;
    }

    public int getX() {
        return x;
    }
    // МЕТОД для проверки столкновения с персонажем
    // perX, perY - координаты, куда хочет пойти персонаж (в человеческой системе с 1)
    public boolean conflictPerson(int perX, int perY){
        return perY - 1 == this.y && perX - 1 == this.x;  // Сравниваем с координатами монстра (вычитаем 1, так как у монстра индексы с 0)
    }

    public void setImage(String image) {
        this.image = image;
    }

    public boolean taskMonster(int difficultGame){
        System.out.println("Решите задачу:");
        int x = r.nextInt(100);
        int y = r.nextInt(100);
        int trueAnswer = x + y;
        System.out.println("Реши пример: " + x + " + " + y + " = ?");
        Scanner sc = new Scanner(System.in);
        int ans = sc.nextInt();
        if (trueAnswer == ans) {
            System.out.println("Верно! Ты победил монстра");
            return true;
        }
        System.out.println("Ты проиграл эту битву!");
        return false;
    }
}
