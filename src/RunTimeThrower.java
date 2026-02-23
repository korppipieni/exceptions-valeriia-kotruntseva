public class RunTimeThrower {
    public void runTimeThrow(){
        System.out.println("Выбрасывает RunTimeException");
        throw new MyRuntimeException("Моё RuntimeException сработало!");
    }
}
