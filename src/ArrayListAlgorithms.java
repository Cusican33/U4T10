import java.util.ArrayList;

public class ArrayListAlgorithms
{
    public static void insertAfterI(ArrayList<String> stringList, String str)
    {
        for (int i = 0; i < stringList.size(); i++)
        {
            if (stringList.get(i).contains("i"))
            {
                stringList.add(i + 1,str);
                i++;
            }
        }
    }
}
