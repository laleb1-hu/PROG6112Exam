public class PrintProduct {
    public void PrintReport(String[] productNames, int[][] sales, IProducts product) {
        System.out.println("PRODUCT SALES REPORT");
        System.out.println("---------------------------------");
        System.out.println("Product\t\tQ1\tQ2\tQ3\tQ4\tTotal");

        for (int i = 0; i < productNames.length; i++) {
            int total = 0;
            System.out.print(productNames[i] + "\t\t");
            for (int j = 0; j < sales[i].length; j++) {
                System.out.print(sales[i][j] + "\t");
                total += sales[i][j];
            }
            System.out.println(total);
        }

        System.out.println("---------------------------------");
        System.out.println("Total Products Sold: " + product.GetTotalProductSold());
        System.out.println("Average Products Sold: " + product.GetAverageProductSold());
        System.out.println("Most Popular Product: " + product.GetMostPopularProduct());
    }
}