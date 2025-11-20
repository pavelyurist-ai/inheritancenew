public class Train extends Transport implements Stand, Drive
    {
    public Train(String name)
    {
        super(name);
    }

    @Override
    public void stop ()
    {
        System.out.println(" Поезд " + this.name + " отправляется ");
    }

    @Override
    public void move()
    {
        System.out.println(" Поезд " + this.name + " прибывает ");
    }
}
