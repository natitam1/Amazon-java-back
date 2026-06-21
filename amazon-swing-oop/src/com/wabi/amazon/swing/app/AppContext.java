package com.wabi.amazon.swing.app;

import com.wabi.amazon.swing.auth.Jwt;
import com.wabi.amazon.swing.model.Role;
import com.wabi.amazon.swing.repository.OrderRepository;
import com.wabi.amazon.swing.repository.ProductRepository;
import com.wabi.amazon.swing.repository.UserRepository;
import com.wabi.amazon.swing.service.AuthException;
import com.wabi.amazon.swing.service.AuthService;
import com.wabi.amazon.swing.service.CartService;
import com.wabi.amazon.swing.service.OrderService;
import com.wabi.amazon.swing.service.ProductService;

public class AppContext {
    private final AuthService authService;
    private final ProductService productService;
    private final CartService cartService;
    private final OrderService orderService;

    public AppContext() {
        UserRepository userRepository = new UserRepository();
        ProductRepository productRepository = new ProductRepository();
        OrderRepository orderRepository = new OrderRepository();
        Jwt jwt = new Jwt("amazon-swing-oop-demo-secret-change-me");

        this.authService = new AuthService(userRepository, jwt);
        this.productService = new ProductService(productRepository);
        this.cartService = new CartService();
        this.orderService = new OrderService(orderRepository);

        seed();
    }

    public AuthService getAuthService() {
        return authService;
    }

    public ProductService getProductService() {
        return productService;
    }

    public CartService getCartService() {
        return cartService;
    }

    public OrderService getOrderService() {
        return orderService;
    }

    private void seed() {
        try {
            authService.register("admin@amazon.com", "Admin", "admin123", Role.ADMIN);
            authService.register("user@amazon.com", "Shopper", "user123", Role.USER);
        } catch (AuthException ignored) {
        }
        productService.create("Wireless Mouse", "Ergonomic 2.4GHz wireless mouse", 1999);
        productService.create("Mechanical Keyboard", "RGB backlit blue switches", 6499);
        productService.create("USB-C Hub", "7-in-1 aluminium adapter", 3499);
        productService.create("Noise Cancelling Headphones", "Over-ear bluetooth headphones", 12999);
        productService.create("27 inch Monitor", "4K UHD IPS display", 28999);
    }
}
