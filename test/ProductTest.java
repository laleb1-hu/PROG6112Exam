import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {

    @Test
    public void testGetTotalProductSold() {
        String[] names = {"Laptop", "Phone"};
        int[][] sales = {{10, 20}, {30, 40}};
        Product p = new Product(names, sales);
        assertEquals(100, p.GetTotalProductSold());
    }

    @Test
    public void testGetAverageProductSold() {
        String[] names = {"Laptop", "Phone"};
        int[][] sales = {{10, 20}, {30, 40}};
        Product p = new Product(names, sales);
        assertEquals(25.0, p.GetAverageProductSold(), 0.01);
    }

    @Test
    public void testGetMostPopularProduct() {
        String[] names = {"Laptop", "Phone"};
        int[][] sales = {{10, 20}, {30, 40}};
        Product p = new Product(names, sales);
        assertEquals("Phone (70)", p.GetMostPopularProduct());
    }
}