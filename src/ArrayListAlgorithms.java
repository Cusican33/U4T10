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

    public static void removeThree(ArrayList<String> stringList)
    {
        for (int i = 0; i < stringList.size(); i++)
        {
            if (stringList.get(i).length() == 3)
            {
                stringList.remove(i);
                i--;
            }
        }
    }

    public static ArrayList<Integer> reverseArray(int[] intList)
    {
        ArrayList<Integer> rev = new ArrayList<Integer>();
        for (int i = 0; i < intList.length; i++)
        {
            rev.add(0, intList[i]);
        }
        return rev;
    }

    public static void duplicateUpperEnd(ArrayList<String> wordList)
    {
        int originalSize = wordList.size();
        for (int i = 0; i < originalSize; i++)
        {
            wordList.add(wordList.get(i).toUpperCase());
        }
    }

    public static ArrayList<String> parseSentence(String sentence)
    {
        int[] wordIdx = new int[2];
        boolean newWord = true;
        ArrayList<String> parseSent = new ArrayList<String>();
        for (int i = 0; i < sentence.length(); i++)
        {
            if (Character.isLetter(sentence.charAt(i)))
            {
                if (newWord)
                {
                    wordIdx[0] = i;
                    newWord = false;
                }
            }
            else
            {
                wordIdx[1] = i;
                parseSent.add(sentence.substring(wordIdx[0], wordIdx[1]));
                newWord = true;
            }
        }
        return parseSent;
    }

    public static void moveBWords(ArrayList<String> wordList)
    {
        int idx = 0;
        for (int i = 0; i < wordList.size(); i++)
        {
            if (wordList.get(i).contains("b"))
            {
                String temp = wordList.get(i);
                wordList.remove(i);
                wordList.add(idx, temp);
            }
        }
    }

    public static void removeDuplicates(ArrayList<Integer> intList)
    {
        for (int i = 0; i < intList.size(); i++)
        {
            for (int j = i + 1; j < intList.size(); j++)
            {
                if (intList.get(i) == intList.get(j))
                {
                    intList.remove(j);
                    j--;
                }
            }
        }
    }
}
