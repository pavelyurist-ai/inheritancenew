public class Car extends Transport implements Stand
{
            public Car (String name)
        {
            super(name);
        }
        @Override
            public void stop()
        {
            System.out.println(" Автомобиль " + this.name + " стоит ");
        }

}
