package cyclechronicles;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

class ShopAcceptTest {

  @Test
  void givenRaceBikeAndEmptyQueue_whenAccept_thenReturnsTrue() {
    Shop shop = new Shop();
    Order order = order(Type.RACE, "Alice");

    boolean accepted = shop.accept(order);

    assertTrue(accepted);
  }

  @Test
  void givenSingleSpeedBikeAndEmptyQueue_whenAccept_thenReturnsTrue() {
    Shop shop = new Shop();
    Order order = order(Type.SINGLE_SPEED, "Bob");

    boolean accepted = shop.accept(order);

    assertTrue(accepted);
  }

  @Test
  void givenFixieBikeAndEmptyQueue_whenAccept_thenReturnsTrue() {
    Shop shop = new Shop();
    Order order = order(Type.FIXIE, "Carla");

    boolean accepted = shop.accept(order);

    assertTrue(accepted);
  }

  @Test
  void givenGravelBike_whenAccept_thenReturnsFalse() {
    Shop shop = new Shop();
    Order order = order(Type.GRAVEL, "David");

    boolean accepted = shop.accept(order);

    assertFalse(accepted);
  }

  @Test
  void givenEbike_whenAccept_thenReturnsFalse() {
    Shop shop = new Shop();
    Order order = order(Type.EBIKE, "Eva");

    boolean accepted = shop.accept(order);

    assertFalse(accepted);
  }

  @Test
  void givenCustomerAlreadyHasPendingOrder_whenAccept_thenReturnsFalse() {
    Shop shop = new Shop();

    Order firstOrder = order(Type.RACE, "Alice");
    Order secondOrder = order(Type.FIXIE, "Alice");

    assertTrue(shop.accept(firstOrder));

    boolean accepted = shop.accept(secondOrder);

    assertFalse(accepted);
  }

  @Test
  void givenFourPendingOrders_whenAcceptFifthOrder_thenReturnsTrue() {
    Shop shop = new Shop();

    assertTrue(shop.accept(order(Type.RACE, "Customer 1")));
    assertTrue(shop.accept(order(Type.RACE, "Customer 2")));
    assertTrue(shop.accept(order(Type.RACE, "Customer 3")));
    assertTrue(shop.accept(order(Type.RACE, "Customer 4")));

    boolean accepted = shop.accept(order(Type.RACE, "Customer 5"));

    assertTrue(accepted);
  }

  @Test
  void givenFivePendingOrders_whenAcceptSixthOrder_thenReturnsFalse() {
    Shop shop = new Shop();

    assertTrue(shop.accept(order(Type.RACE, "Customer 1")));
    assertTrue(shop.accept(order(Type.RACE, "Customer 2")));
    assertTrue(shop.accept(order(Type.RACE, "Customer 3")));
    assertTrue(shop.accept(order(Type.RACE, "Customer 4")));
    assertTrue(shop.accept(order(Type.RACE, "Customer 5")));

    boolean accepted = shop.accept(order(Type.RACE, "Customer 6"));

    assertFalse(accepted);
  }

  private static Order order(Type type, String customer) {
    Order order = mock(Order.class);
    when(order.getBicycleType()).thenReturn(type);
    when(order.getCustomer()).thenReturn(customer);
    return order;
  }
}
