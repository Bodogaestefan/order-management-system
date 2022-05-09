package BusinessLogic;

import Model.Product;

public class StockValidator implements Validator<Product>{
    @Override
    public void validate(Product product) throws IllegalArgumentException {
        if (product.getStock() <= 0)
            throw new IllegalArgumentException("Invalid stock");
    }
}
