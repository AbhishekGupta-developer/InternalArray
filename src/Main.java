import java.lang.reflect.Field;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws Exception {
        // First we need to pass this in VM options
        // --add-opens java.base/java.util=ALL-UNNAMED
        ArrayList<Integer> list = new ArrayList<>();

        Field elementDataField = ArrayList.class.getDeclaredField("elementData");
        elementDataField.setAccessible(true);


        Object[] elementData = (Object[]) elementDataField.get(list);
        System.out.println(elementData == null ? "No array yet" : elementData.length);

        list.add(1);

        elementData = (Object[]) elementDataField.get(list);
        System.out.println("Internal array size after adding 1 element: " + elementData.length);
    }
}
