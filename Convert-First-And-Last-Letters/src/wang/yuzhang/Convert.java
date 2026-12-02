package wang.yuzhang;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;

/***********************************
 * @author: YuZhangWang
 * @date: 2021/9/29 22:44
 * @link: https://www.yuzhang.wang/
 ***********************************/
public class Convert
{
    public static void main(String[] args)
    {

        Test();
    }

    private static void Test()
    {
        /*
     提示用户输入一段英文(全部小写), 将英文单词的首尾字母转大写后逐行保存到 aa.txt 中
     例如:
         输入:
         this is a dog
         保存的内容:
         ThiS
         IS
         A
         DoG
      */
        String InputText;
        try (Scanner InputScanner = new Scanner(System.in))
        {
            System.out.println("请输入只包含字母和空白的字符串：");
            InputText = InputScanner.nextLine().trim();
        }

        if (InputText.isEmpty())
        {
            System.out.println("输入为空，未写入文件。");
            return;
        }

        String[] Words = InputText.split("\\s+");
        Path OutputPath = Paths.get("src", "aa.txt");
        try
        {
            Files.createDirectories(OutputPath.toAbsolutePath().getParent());
            try (BufferedWriter Writer = Files.newBufferedWriter(OutputPath, StandardCharsets.UTF_8,
                                                                 StandardOpenOption.CREATE, StandardOpenOption.APPEND))
            {
                for (String Word : Words)
                {
                    char[] Characters = Word.toCharArray();
                    Characters[0] = Character.toUpperCase(Characters[0]);
                    Characters[Characters.length - 1] = Character.toUpperCase(Characters[Characters.length - 1]);
                    Writer.write(Characters);
                    Writer.newLine();
                }
            }
        }
        catch (IOException ErrorObject)
        {
            System.out.println("写入文件失败：" + ErrorObject.getMessage());
        }
    }
}
