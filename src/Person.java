import java.util.Random;
public class Person {
   private int x, y; // координаты персонажа
    private String image = "\uD83E\uDDD9\u200D"; // вид персонажа на поле
   private int live = 3; // количество жизней
     Random r = new Random();
    Person(int sizeBoard) {  // КОНСТРУКТОР с параметром sizeBoard - используется для случайного размещения персонажа
        y = sizeBoard;       // устанавливаем y равным размеру поля
        int n = r.nextInt(sizeBoard);  // генерируем случайное число от 0 до size-1
        x = n == 0 ? 1 : n;       // Это сокращенная запись if-else. Чтобы избежать нулевой координаты (у нас индексация с 1)
    }
    // когда мы хотим самостоятельно поставить персонажа в нужную нам клетку.
    //  получаем параметры координат потом присваиваем полям класса полученные значения:
    Person(int x, int y) {
        this.x = x;
        this.y = y;
    }
    //конструктор без параметров,
    // т.е. нам необходимо определить координаты вручную:
    Person(){
        this(1, 1);
    }
    public int getX(){

        return x;
    }

    public int getY() {

        return y;
    }

    public int getLive() {

        return live;
    }

    public String getImage(){
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
    // новые координаты персонажа
    void move(int x, int y){
        this.x = x;
        this.y = y;
    }
    // МЕТОД для проверки корректности хода
    // Возвращает true, если ход возможен (только на 1 клетку по вертикали ИЛИ горизонтали)
    public boolean MoveCorrect(int x, int y) {
        return this.x == x && Math.abs(this.y - y) == 1 || this.y == y && Math.abs(this.x - x) == 1;
    }
    public void downLive() {
        if (live > 0) {
            live--;
        }
    }
}
