package com.ecommerce.product.example;

/**
 * Example Usage of State Design Pattern for Order Management
 * 
 * This demonstrates how to use the State Design Pattern APIs for handling order state transitions
 */
public class OrderStateUsageExample {

    /**
     * EXAMPLE 1: Complete Order Lifecycle - Success Path
     * 
     * 1. User adds items to cart and checkout
     * 2. Payment is processed
     * 3. Order is shipped
     * 4. Order is delivered
     */
    public void exampleCompleteOrderLifecycle() {
        // Step 1: Checkout - Creates order in PENDING state
        // POST /orders/checkout?userId=1&address="123 Main St, City, State 12345"
        // Response: Order { id: 1, status: PENDING, orderState: PendingState }
        
        // Step 2: Confirm Payment - Transitions PENDING → CONFIRMED
        // POST /orders/1/confirm-payment
        // Response: Order { id: 1, status: CONFIRMED, orderState: ConfirmedState }
        
        // Step 3: Ship Order - Transitions CONFIRMED → SHIPPED
        // POST /orders/1/ship
        // Response: Order { id: 1, status: SHIPPED, orderState: ShippedState }
        
        // Step 4: Deliver Order - Transitions SHIPPED → DELIVERED
        // POST /orders/1/deliver
        // Response: Order { id: 1, status: DELIVERED, orderState: DeliveredState }
    }

    /**
     * EXAMPLE 2: Payment Failure - Cancellation Path
     * 
     * 1. User adds items to cart and checkout
     * 2. Payment fails
     * 3. Order is cancelled
     */
    public void examplePaymentFailurePath() {
        // Step 1: Checkout - Creates order in PENDING state
        // POST /orders/checkout?userId=2&address="456 Oak Ave, City, State 67890"
        // Response: Order { id: 2, status: PENDING, orderState: PendingState }
        
        // Step 2: Cancel Payment - Transitions PENDING → CANCELLED
        // POST /orders/2/cancel-payment
        // Response: Order { id: 2, status: CANCELLED, orderState: CancelledState }
    }

    /**
     * EXAMPLE 3: Invalid State Transition - Error Handling
     * 
     * Attempting to ship an order before payment is confirmed will throw an exception
     */
    public void exampleInvalidTransition() {
        // Invalid: Trying to ship order without confirming payment
        // Checkout creates order: { id: 3, status: PENDING }
        
        // POST /orders/3/ship  (without confirming payment first)
        // Response: 
        // Status: 500 Internal Server Error
        // Error: IllegalStateException
        // Message: "Cannot ship order in PENDING state. Payment must be confirmed first."
    }

    /**
     * EXAMPLE 4: Retrieve Order Details
     * 
     * Get current order details with its state
     */
    public void exampleGetOrderDetails() {
        // GET /orders/1
        // Response: 
        // {
        //   "id": 1,
        //   "userId": 1,
        //   "status": "CONFIRMED",
        //   "shippingAddress": "123 Main St, City, State 12345",
        //   "totalAmount": 599.99,
        //   "items": [
        //     {
        //       "productId": 101,
        //       "productTitle": "Laptop",
        //       "quantity": 1,
        //       "priceAtPurchase": 599.99
        //     }
        //   ]
        // }
    }

    /**
     * EXAMPLE 5: Get User Orders with Pagination
     * 
     * Retrieve all orders for a specific user
     */
    public void exampleGetUserOrders() {
        // GET /orders/user/1?pageSize=10&pageNumber=0
        // Response: 
        // List of orders:
        // [
        //   { id: 1, status: DELIVERED, totalAmount: 599.99 },
        //   { id: 2, status: CANCELLED, totalAmount: 299.99 },
        //   { id: 3, status: SHIPPED, totalAmount: 149.99 }
        // ]
    }
}
