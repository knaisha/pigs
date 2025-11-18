//A few assumptions.......

//Words will be separated by spaces. 
//There can be punctuation in a word, we will only add/keep punctuation at the end of a string if it is at the end of a string.
//    for examples: Hello.==> Ellohay.    Good-bye! ==> Ood-byegay!    so... ==> osay...


import java.util.Scanner;
import java.io.IOException;
import java.net.URL;
import java.io.PrintWriter;

public class Book 
{
  private String book;
  int wordCount = 0;

  public Book(String url)
  {
    readBook(url);
  }

  private void readBook (String link)
  {
    try 
    {
      URL url = new URL(link);
      Scanner s = new Scanner (url.openStream());
      boolean start = false;
      PrintWriter writer = new PrintWriter("MDtl.txt", "UTF-8");
      while(s.hasNextLine())
      {
        String text = s.nextLine();
        if (!start)
        {
          if (text.contains("***"))
          {
            start = true;
          }
          continue;
        }
        if (text.contains("***"))
        {
          break;
        }
        String translated = translateSentence(text);
        System.out.println(translated);
        writer.println(translated);
        book += text + " ";
      }
      s.close();
      writer.close();
      System.out.println("The total word count is: " + wordCount);
    }
    catch(IOException ex) 
    {
      ex.printStackTrace();
    }
  }

  public String pigLatin(String word) 
  {
    if (word.length() == 0)
    {
      return word;
    }
      boolean firstUpper = Character.isUpperCase(word.charAt(0));
      boolean lastUpper = Character.isUpperCase(word.charAt(word.length()-1));
      String lower = word.toLowerCase();
      String result = "";
      if (lower.startsWith("a") || lower.startsWith("e") || lower.startsWith("i") || lower.startsWith("o") || lower.startsWith("u") || lower.startsWith("y"))
      {
        return word+"yay";  
      }
      else if (lower.length() == 1)
      {
        return word+"ay";
      }
      else if (lower.contains("a") || lower.contains("e") || lower.contains("i") || lower.contains("o") || lower.contains("u") || lower.contains("y"))
      {
        char vowel[] = {'a', 'e', 'i', 'o', 'u', 'y'};
        int vowelIndex = 0;
        int smallest=100;
        for (int i=0; i<vowel.length; i++)
        {
          vowelIndex = lower.indexOf(vowel[i]);
          if (vowelIndex != -1 && smallest > vowelIndex)
          {
            smallest = vowelIndex;
          }
        }
        result = lower.substring(smallest) + lower.substring(0, smallest) + "ay";
        if (firstUpper) //Restores capitalization of first word (Only needed for the first vowel case.)
        {
          result = Character.toUpperCase(result.charAt(0)) + result.substring(1);
        }
        if ((firstUpper==true && lastUpper==true)) // If the first and last character of the word is capitalized, assume all caps and proceed. 
        {
          result = (word.substring(smallest)).toUpperCase() + (word.substring(0, smallest)).toUpperCase() + "ay";
        }
      }
      else //Number case
      {
        return word;
      }
      return result; 
  }
  
  public int endPunctuation(String word)  //return the index of where the punctuation is at the end of a String. If it is all punctuation return 0, if there is no punctuation return -1
  {
    if (word == null || word.isEmpty())
    {
      return -1;
    }
    String punct = ".?!;:,";
    int i = word.length()-1;
    while (i>=0 && punct.indexOf(word.charAt(i)) != -1)
    {
      i--;
    }
    if (i < word.length()-1)
    {
      return i+1;
    }
    return -1;
  }

  public String translateWord(String word)    
  {
    if (word.length() == 0)
    {
      return word;
    }
    String leadingQuote = "";
    String endingQuote = "";
    while (word.length() != 0 && !Character.isLetterOrDigit(word.charAt(0))) //Leading quotes
    {
      leadingQuote += word.charAt(0);
      word = word.substring(1);
    }
    while (word.length() != 0 && !Character.isLetterOrDigit(word.charAt(word.length()-1))) //Ending quotes
    {
      endingQuote = word.charAt(word.length()-1) + endingQuote;
      word = word.substring(0, word.length()-1);
    }
    if (word.length() == 0)
    {
      return leadingQuote + endingQuote;
    }
    boolean firstUpper = Character.isUpperCase(word.charAt(0));
    String result = pigLatin(word.toLowerCase());
    if (firstUpper)
    {
      result = Character.toUpperCase(result.charAt(0)) + result.substring(1);
    }
      wordCount++;
      return leadingQuote + result + endingQuote;
  }

    public String translateSentence(String sentence)
    {
      String finalSentence = ""; 
      String oneWord; 
      int space;
      while (sentence.length() > 0)
      {
        space = sentence.indexOf(" ");
        if (space != -1)
        {
          oneWord = sentence.substring (0, space);
          sentence = sentence.substring(space+1);
        }
        else 
        {
          oneWord = sentence;
          sentence = "";
        }
        finalSentence += translateWord(oneWord);
        if (!sentence.isEmpty())
        {
          finalSentence += " ";
        }
      }
      return finalSentence;
    }
  }




