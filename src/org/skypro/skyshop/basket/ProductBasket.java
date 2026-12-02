package org.skypro.skyshop.basket;

import org.skypro.skyshop.Exception.BasketEmpty;
import org.skypro.skyshop.Exception.NotRemove;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.SimpleProduct;

import java.util.*;

public class ProductBasket {

    //private List<Product> products = new LinkedList<>();
    private Map<String, List<Product>> products = new HashMap<>();

    public void addProduct(Product product) {
        products.computeIfAbsent(product.getName(), k -> new ArrayList<>()).add(product);
    }

    public int getTotalPriceBasket() {
        return products.values().stream()
                .filter(Objects::nonNull)
                .flatMap(List::stream)
                .filter(Objects::nonNull)
                .mapToInt(Product::getProductPrice)
                .sum();
    }

        public void printBasket () {
            products.values().stream()
                    .filter(Objects::nonNull)
                    .flatMap(List::stream)
                    .filter(Objects::nonNull)
                    .map(product -> {
                        if (product.getClass() == SimpleProduct.class) {
                            return "<" + product.getProductName() + ">: " + "<" + product.getProductPrice() + ">";
                        }
                        return product.toString();
                    })
                    .forEach(System.out::println);
        }

    /*
    public boolean searchProduct(String productName) {
        for (Product product : products) {
            if (product != null && productName.equals(product.getProductName())) {
                return true;
            }
        }
        return false;
    }
    */

    public void getQuantitySpecialProduct() {
        long count = products.values().stream()
                .filter(Objects::nonNull)
                .flatMap(List::stream)
                .filter(Objects::nonNull)
                .filter(Product::isSpecial)
                .count();
        System.out.println("Специальных товаров: " + count);
    }

    // Удаление продукта по имени из корзины //
    public List<Product> removeProductForList(String name) throws NotRemove, BasketEmpty {
        // Смысла дальше нет идти если имя пустое
        if (name == null) {
            throw new NotRemove("Имя продукто пустое, удаление невозможно");
        }
        List<Product> removedProducts = new LinkedList<>();
        if (products.containsKey(name)) {
            removedProducts.addAll(products.remove(name));
        } else {
            throw new BasketEmpty("Элемент который нужно удалить в списке нет");
        }
        return removedProducts;
    }
}
