public class Lab17_4 {
    public static void main(String[] args) {
        Object[] objects = {new Tiger(), new Chicken(), new Apple()};
        for (int i = 0; i < objects.length; i++)
            showObject(objects[i]);
    }

    public static void showObject(Object object) {
        if (object instanceof Edible)
            System.out.println(((Edible)object).howToEat());
    }
}
