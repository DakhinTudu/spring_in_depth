package tudu.daxin;

public class Main {
    public static void main(String[] args) throws Exception {
        // Create mini container
        MiniContainer container = new MiniContainer();

        //register the classes into container
        container.register(
                UserService.class, OrderService.class
        );

        // get the instance from container
        UserService userService = container.getBean(UserService.class);
        userService.createUser();

        OrderService orderService = container.getBean(OrderService.class);
        orderService.createOrder();
    }
}

/**
 * This is a simplified demonstration of one of the ideas behind Spring's IoC container.
 *
 * Real Spring does significantly more:
 * - Component scanning across packages.
 * - Constructor and field dependency resolution.
 * - Bean lifecycle management.
 * - Scopes.
 * - Configuration processing.
 * - Post-processors.
 * - Proxy creation.
 * - Circular dependency handling.
 *
 *
 * But the fundamental idea should now be clearer.
 * Reflection allows a framework to discover classes and construct objects without hardcoding every class and object creation in advance.
 */
