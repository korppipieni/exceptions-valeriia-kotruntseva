import java.util.Random;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

void main() {

    //Задача 1
    System.out.println("Task 1");
    task1_NullPointer();

    //Задача 2
    System.out.println("Task 2");
    task2_ArrayIndex();

    //Задача 3
    System.out.println("Task 3");
    Thrower thrower = new Thrower();
    try {
        thrower.trhow();
    } catch (MyException e){
        System.out.println("Ошибка: ");
        e.printStackTrace();
    }

    //Задача 4
    System.out.println("Task 4");
    RunTimeThrower rnThrower = new RunTimeThrower();
    try {
        System.out.println("Вызываем метод. . . ");
        rnThrower.runTimeThrow();
    } catch (MyRuntimeException e){
        System.out.println("Тип исключения: " + e.getClass().getSimpleName());
        System.out.println("Сообщение: " + e.getMessage());
        e.printStackTrace();
    }

    //Задача 5
    System.out.println("Task 5");
    try{
        int number = Integer.parseInt("abc");
        System.out.println("Результат: " + number);
    } catch (NumberFormatException e){
        System.out.println("Перехватили стандартное исключение: " + e.getClass().getSimpleName());
        System.out.println("Сообщение: " + e.getMessage());
        try{
            System.out.println("Бросаем наше исключение с указанием причины");
            throw new MyCausedException("Ошибкаа при обработке аргумента", e);
        } catch (MyCausedException myCausedException){
            System.out.println("Перехвачено свое исключение, сообщение: " + myCausedException.getMessage());
            Throwable cause = myCausedException.getCause();

            System.out.println("Причина (cause): " + cause.getClass().getSimpleName());
            System.out.println("Сообщение причины: " + cause.getMessage());

            System.out.println("STACK TRACE (видна цепочка исключений):");
            myCausedException.printStackTrace();
        }
    }

    //Задача 6
    System.out.println("Task 6");
    try{
        randomThrower();
    } catch (FirstException | SecondException | ThirdException e){
        System.out.println("Отловили одно из 3 исключений: " + e.getMessage());
    }


}
//Задача 1
public static void task1_NullPointer(){
    String text1 = null;

    try{
        int length = text1.length();
        System.out.println("String length: " + length);
    } catch (NullPointerException e){
        System.out.println("Перехвачено: " + e.getMessage());
    }
}

//Задача 2
public static void task2_ArrayIndex(){
    int[] nums = {10, 20, 30, 40, 50};
    System.out.println("Массив длиной " + nums.length);

    try {
        System.out.println(nums[nums.length + 1]);
    } catch (ArrayIndexOutOfBoundsException e){
        System.out.println("Ошибка: " + e.getMessage());
    }
}

//Задача 6
public static void randomThrower() throws FirstException, SecondException, ThirdException{
    Random random = new Random();
    int randomNum = random.nextInt(3);
    System.out.print("Выпало число " + randomNum);
    switch (randomNum) {
        case 0:
            System.out.println(" бросаем FirstException");
            throw new FirstException("Первое исключение!");

        case 1:
            System.out.println(" бросаем SecondException");
            throw new SecondException("Второе исключение!");

        case 2:
            System.out.println(" бросаем ThirdException");
            throw new ThirdException("Третье исключение!");

        default:
            System.out.println("исключения нет");
    }
}

