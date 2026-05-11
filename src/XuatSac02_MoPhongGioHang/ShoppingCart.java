package XuatSac02_MoPhongGioHang;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ShoppingCart {
    private List<CartItem> cartItems;

    public ShoppingCart() {
        cartItems = new ArrayList<>();
    }

    public List<CartItem> getCartItems() {
        return cartItems;
    }

    public void setCartItems(List<CartItem> cartItems) {
        this.cartItems = cartItems;
    }

    public void addToCard(Product product, int quantity) throws InvalidQuantityException{
        if (quantity <= 0) {
            throw new InvalidQuantityException("So luong khong hop le!");
        }
        for (CartItem cartItem : cartItems) {
            if(cartItem.getProduct().getId().equals(product.getId())) {
                cartItem.setQuantity(cartItem.getQuantity() + quantity);
                return;
            }
        }
        cartItems.add(new CartItem(product, quantity));
    }

    public void removeFromCard(String id) throws ProductNotFoundException {
        Iterator<CartItem> iterator = cartItems.iterator();

        while (iterator.hasNext()) {

            CartItem cartItem = iterator.next();

            if (cartItem.getProduct().getId().equals(id)) {

                iterator.remove();
                return;
            }
        }

        throw new ProductNotFoundException(id);
    }

    public void displayCart() {
        for (CartItem cartItem : cartItems) {
            System.out.println(cartItem.toString());
        }
    }

    public void checkout()
    {
        double sum = 0;
        for (CartItem cartItem : cartItems) {
            sum += cartItem.subTotal();
        }
        System.out.println("Tong tien can thanh toan: " + sum);
    }
}
