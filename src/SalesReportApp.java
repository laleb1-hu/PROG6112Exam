public class SalesReportApp {
    public static void main(String[] args) {
        String[] productNames = {"Laptop", "Phone", "Tablet", "Headphones"};

        int[][] sales = {
            {120, 150, 130, 170},
            {200, 220, 190, 210},
            {80, 90, 70, 100},
            {60, 75, 65, 80}
        };

        Product product = new Product(productNames, sales);
        PrintProduct printer = new PrintProduct();
        printer.PrintReport(productNames, sales, product);
    }
}