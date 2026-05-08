import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class nohmsmplcd
{
    public static void main(String[] args)
    {
        String fileName = "testtext.txt";
        String line;

        String[] prodname = new String[100];
        int[] qtyTotals = new int[100];
        int[] valueTotals = new int[100];
        int empCount = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(fileName)))
        {
            System.out.println("ItemCode\tProduct\tUnit Price\tQty\tDate\tRep ID");

            while ((line = br.readLine()) != null)
            {
                System.out.println(line);

                if (line.startsWith("ItemCode")) continue;

                String[] parts = line.split("\t");
                String itemCode = parts[0];
                int unitPrice = Integer.parseInt(parts[2]);
                int qty = Integer.parseInt(parts[3]);
                String repId = parts[1];

                {

                    boolean found = false;
                    for (int i = 0; i < empCount; i++)
                    {
                        if (prodname[i].equals(repId))
                        {
                            qtyTotals[i] += qty;
                            valueTotals[i] += qty * unitPrice;
                            found = true;
                            break;
                        }
                    }

                    if (!found)
                    {
                        prodname[empCount] = repId;
                        qtyTotals[empCount] = qty;
                        valueTotals[empCount] = qty * unitPrice;
                        empCount++;
                    }
                }
            }
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
        System.out.println("\nTotal Unit Price by Product:");
        for (int i = 0; i < empCount; i++)
        {
            System.out.println(prodname[i] + " -> Qty: " + qtyTotals[i] + ", Sales Value: " + valueTotals[i]);
        }
    }
}