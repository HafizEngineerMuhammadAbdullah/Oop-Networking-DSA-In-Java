import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.*;
import java.time.Month;



public class ChallengeQuestion {
    public static void main(String[] args) {
        String fileName = "C:/Users/CC/Downloads/EVE01Sales.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            String headerLine = br.readLine(); 

            if (headerLine != null) {
                
                String[] headers = headerLine.split("\t");

                System.out.println("=== Auto-Generated Menu ===");
                for (int i = 0; i < headers.length - 2; i++) {
                    System.out.println((i + 1) + ". " + headers[i]);
                }

                Scanner sc = new Scanner(System.in);
                System.out.print("\nEnter your choice number to calculate sales by that category: ");
                int choice = sc.nextInt();

                if (choice < 1 || choice > headers.length - 2) {
                    System.out.println("Invalid choice!");
                    return;
                }

                String chosenColumn = headers[choice - 1];
                System.out.println("\nYou chose: " + chosenColumn);

                if (chosenColumn.equalsIgnoreCase("Date")) {
                    System.out.println("\nHow would you like to group by date?");
                    System.out.println("1. By Day");
                    System.out.println("2. By Month");
                    System.out.print("Enter choice: ");
                    int dateChoice = sc.nextInt();

                    if (dateChoice == 1) {
                        calculateSalesByDay(fileName);
                    } else if (dateChoice == 2) {
                        calculateSalesByMonth(fileName);
                    } else {
                        System.out.println("Invalid date grouping choice!");
                    }
                } else {
                    
                    calculateSalesByColumn(fileName, choice - 1);
                }

            } else {
                System.out.println("File is empty!");
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    
    public static void calculateSalesByColumn(String fileName, int columnIndex) {
        Map<String, Double> salesMap = new LinkedHashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line = br.readLine(); // Skip header

            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\t");
                if (parts.length < 6) continue;

                String key = parts[columnIndex];
                int qty = Integer.parseInt(parts[4]);
                double price = Double.parseDouble(parts[5]);
                double sale = qty * price;

                salesMap.put(key, salesMap.getOrDefault(key, 0.0) + sale);
            }

            System.out.println("\n=== Total Sales by Selected Category ===");
            for (Map.Entry<String, Double> entry : salesMap.entrySet()) {
                System.out.printf("%-15s : %.2f%n", entry.getKey(), entry.getValue());
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }


    public static void calculateSalesByDay(String fileName) {
        Map<String, Double> salesMap = new LinkedHashMap<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d-MMM-yyyy", Locale.ENGLISH);

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line = br.readLine(); // Skip header

            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\t");
                if (parts.length < 6) continue;

                try {
                    LocalDate date = LocalDate.parse(parts[0], formatter);
                    String day = date.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH);

                    int qty = Integer.parseInt(parts[4]);
                    double price = Double.parseDouble(parts[5]);
                    double sale = qty * price;

                    salesMap.put(day, salesMap.getOrDefault(day, 0.0) + sale);
                } catch (Exception e) {
                    
                }
            }

            System.out.println("\n=== Total Sales by Day of Week ===");
            for (DayOfWeek day : DayOfWeek.values()) {
                String name = day.getDisplayName(TextStyle.FULL, Locale.ENGLISH);
                if (salesMap.containsKey(name)) {
                    System.out.printf("%-10s : %.2f%n", name, salesMap.get(name));
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    
    public static void calculateSalesByMonth(String fileName) {
        Map<String, Double> salesMap = new LinkedHashMap<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d-MMM-yyyy", Locale.ENGLISH);

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line = br.readLine(); // Skip header

            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\t");
                if (parts.length < 6) continue;

                try {
                    LocalDate date = LocalDate.parse(parts[0], formatter);
                    String month = date.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);

                    int qty = Integer.parseInt(parts[4]);
                    double price = Double.parseDouble(parts[5]);
                    double sale = qty * price;

                    salesMap.put(month, salesMap.getOrDefault(month, 0.0) + sale);
                } catch (Exception e) {
                   
                }
            }

            System.out.println("\n=== Total Sales by Month ===");
            for (Month month : Month.values()) {
                String name = month.getDisplayName(TextStyle.FULL, Locale.ENGLISH);
                if (salesMap.containsKey(name)) {
                    System.out.printf("%-10s : %.2f%n", name, salesMap.get(name));
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
