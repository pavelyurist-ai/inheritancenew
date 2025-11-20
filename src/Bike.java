public class Bike extends Transport implements Drive
{
    public Bike (String name)
    {
        super(name);
    }
    @Override
    public void move()
    {
        System.out.println(" Мотоцикл " + this.name + " в движении ");
    }

}