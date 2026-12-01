import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        ArrayList<String> list = new ArrayList<>();

        boolean needsToBeSaved = false;
        String currentFileName = "";

        String choice;

        do
        {
            System.out.println("\n===== FILE LIST MAKER =====");
            System.out.println("A - Add Item");
            System.out.println("D - Delete Item");
            System.out.println("I - Insert Item");
            System.out.println("M - Move Item");
            System.out.println("V - View List");
            System.out.println("O - Open File");
            System.out.println("S - Save File");
            System.out.println("C - Clear List");
            System.out.println("Q - Quit");

            System.out.print("\nEnter choice: ");
            choice = in.nextLine().toUpperCase();

            try
            {
                switch(choice)
                {
                    case "A":
                        System.out.print("Enter item to add: ");
                        list.add(in.nextLine());
                        needsToBeSaved = true;
                        break;

                    case "D":

                        if(list.isEmpty())
                        {
                            System.out.println("List is empty.");
                            break;
                        }

                        viewList(list);

                        System.out.print("Enter index to delete: ");
                        int deleteIndex =
                                Integer.parseInt(in.nextLine());

                        if(deleteIndex >= 0 &&
                                deleteIndex < list.size())
                        {
                            list.remove(deleteIndex);
                            needsToBeSaved = true;
                        }
                        else
                        {
                            System.out.println("Invalid index.");
                        }

                        break;

                    case "I":

                        viewList(list);

                        System.out.print("Enter index to insert at: ");
                        int insertIndex =
                                Integer.parseInt(in.nextLine());

                        System.out.print("Enter item: ");
                        String item = in.nextLine();

                        if(insertIndex >= 0 &&
                                insertIndex <= list.size())
                        {
                            list.add(insertIndex, item);
                            needsToBeSaved = true;
                        }
                        else
                        {
                            System.out.println("Invalid index.");
                        }

                        break;

                    case "M":

                        if(list.isEmpty())
                        {
                            System.out.println("List is empty.");
                            break;
                        }

                        viewList(list);

                        System.out.print("Move from index: ");
                        int from =
                                Integer.parseInt(in.nextLine());

                        System.out.print("Move to index: ");
                        int to =
                                Integer.parseInt(in.nextLine());

                        if(from >= 0 &&
                                from < list.size() &&
                                to >= 0 &&
                                to <= list.size())
                        {
                            String movedItem =
                                    list.remove(from);

                            list.add(to, movedItem);

                            needsToBeSaved = true;
                        }
                        else
                        {
                            System.out.println("Invalid index.");
                        }

                        break;

                    case "V":
                        viewList(list);
                        break;

                    case "O":

                        if(needsToBeSaved)
                        {
                            System.out.print(
                                    "Unsaved changes exist. Save first? (Y/N): ");

                            String response =
                                    in.nextLine().toUpperCase();

                            if(response.equals("Y"))
                            {
                                if(currentFileName.isEmpty())
                                {
                                    System.out.print(
                                            "Enter filename: ");

                                    currentFileName =
                                            in.nextLine() + ".txt";
                                }

                                saveFile(list, currentFileName);
                                needsToBeSaved = false;
                            }
                        }

                        System.out.print(
                                "Enter filename to open (without .txt): ");

                        currentFileName =
                                in.nextLine() + ".txt";

                        list = openFile(currentFileName);

                        needsToBeSaved = false;

                        System.out.println(
                                "File loaded successfully.");

                        break;

                    case "S":

                        if(currentFileName.isEmpty())
                        {
                            System.out.print(
                                    "Enter filename (without .txt): ");

                            currentFileName =
                                    in.nextLine() + ".txt";
                        }

                        saveFile(list, currentFileName);

                        needsToBeSaved = false;

                        System.out.println(
                                "File saved successfully.");

                        break;

                    case "C":

                        list.clear();
                        needsToBeSaved = true;

                        System.out.println("List cleared.");

                        break;

                    case "Q":

                        if(needsToBeSaved)
                        {
                            System.out.print(
                                    "Unsaved changes exist. Save before quitting? (Y/N): ");

                            String response =
                                    in.nextLine().toUpperCase();

                            if(response.equals("Y"))
                            {
                                if(currentFileName.isEmpty())
                                {
                                    System.out.print(
                                            "Enter filename: ");

                                    currentFileName =
                                            in.nextLine() + ".txt";
                                }

                                saveFile(list, currentFileName);
                            }
                        }

                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            }
            catch(IOException e)
            {
                System.out.println(
                        "File Error: " + e.getMessage());
            }
            catch(NumberFormatException e)
            {
                System.out.println(
                        "Please enter a valid number.");
            }
        }
        while(!choice.equals("Q"));

        in.close();
    }

    public static void viewList(ArrayList<String> list)
    {
        System.out.println("\nCurrent List:");

        if(list.isEmpty())
        {
            System.out.println("[Empty]");
            return;
        }

        for(int i = 0; i < list.size(); i++)
        {
            System.out.println(i + ": " + list.get(i));
        }
    }

    public static void saveFile(
            ArrayList<String> list,
            String fileName)
            throws IOException
    {
        Path path = Paths.get(fileName);

        Files.write(path, list);
    }

    public static ArrayList<String> openFile(
            String fileName)
            throws IOException
    {
        Path path = Paths.get(fileName);

        return new ArrayList<>(
                Files.readAllLines(path));
    }
}