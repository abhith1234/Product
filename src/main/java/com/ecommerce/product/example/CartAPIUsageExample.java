package com.ecommerce.product.example;

/**
 * Cart API Usage Examples
 * 
 * Demonstrates how to use the Cart Controller REST endpoints
 */
public class CartAPIUsageExample {

    /**
     * EXAMPLE 1: Get User's Cart
     * 
     * Endpoint: GET /cart/user/1
     * Response: 
     * {
     *   "id": 1,
     *   "userId": 1,
     *   "items": [
     *     {
     *       "id": 1,
     *       "product": { "id": 101, "title": "Laptop", "price": 999.99 },
     *       "quantity": 2
     *     }
     *   ]
     * }
     */
    public static void exampleGetCart() {
        // GET /cart/user/1
        // Creates cart if doesn't exist
    }

    /**
     * EXAMPLE 2: Add Item to Cart
     * 
     * Endpoint: POST /cart/user/1/add-item
     * Request Body:
     * {
     *   "productId": 101,
     *   "quantity": 2
     * }
     * Response: Updated cart with new item
     */
    public static void exampleAddItemToCart() {
        // POST /cart/user/1/add-item
        // Body: { "productId": 101, "quantity": 2 }
        // If item exists: increases quantity
        // If item doesn't exist: adds new item to cart
    }

    /**
     * EXAMPLE 3: Add Another Item
     * 
     * Endpoint: POST /cart/user/1/add-item
     * Request Body:
     * {
     *   "productId": 102,
     *   "quantity": 1
     * }
     * Response: Cart now has 2 different items
     */
    public static void exampleAddMultipleItems() {
        // POST /cart/user/1/add-item
        // Body: { "productId": 102, "quantity": 1 }
        // Cart will have items for product 101 and 102
    }

    /**
     * EXAMPLE 4: Update Item Quantity
     * 
     * Endpoint: PUT /cart/user/1/item
     * Request Body:
     * {
     *   "cartItemId": 1,
     *   "quantity": 5
     * }
     * Response: Cart item quantity updated to 5
     */
    public static void exampleUpdateItemQuantity() {
        // PUT /cart/user/1/item
        // Body: { "cartItemId": 1, "quantity": 5 }
        // Changes laptop quantity from 2 to 5
    }

    /**
     * EXAMPLE 5: Remove Item from Cart
     * 
     * Endpoint: DELETE /cart/user/1/item/1
     * Response: Cart without the removed item
     */
    public static void exampleRemoveItemFromCart() {
        // DELETE /cart/user/1/item/1
        // Removes cart item with ID 1
        // Cart now only has product 102
    }

    /**
     * EXAMPLE 6: Clear Cart
     * 
     * Endpoint: DELETE /cart/user/1/clear
     * Response: Empty cart
     */
    public static void exampleClearCart() {
        // DELETE /cart/user/1/clear
        // Removes all items from cart
        // Cart is now empty
    }

    /**
     * EXAMPLE 7: Delete Cart
     * 
     * Endpoint: DELETE /cart/1/user/1
     * Response: New empty cart (auto-created)
     */
    public static void exampleDeleteCart() {
        // DELETE /cart/1/user/1
        // Deletes cart with ID 1
        // System creates new empty cart for user 1
    }

    /**
     * COMPLETE FLOW: Shopping Cart Workflow
     */
    public static void completeShoppingWorkflow() {
        // 1. Get or create cart
        // GET /cart/user/1

        // 2. Add first item (Laptop)
        // POST /cart/user/1/add-item
        // { "productId": 101, "quantity": 1 }

        // 3. Add second item (Mouse)
        // POST /cart/user/1/add-item
        // { "productId": 102, "quantity": 2 }

        // 4. Add third item (Keyboard)
        // POST /cart/user/1/add-item
        // { "productId": 103, "quantity": 1 }

        // 5. User wants more mice
        // PUT /cart/user/1/item
        // { "cartItemId": 2, "quantity": 5 }

        // 6. User removes keyboard
        // DELETE /cart/user/1/item/3

        // 7. Checkout - use cart data for order
        // POST /orders/checkout?userId=1&address="123 Main St"

        // 8. Order created - cart is cleared after checkout
    }

    /**
     * ERROR SCENARIOS
     */
    public static class ErrorScenarios {
        
        /**
         * ERROR 1: Product Not Found
         * POST /cart/user/1/add-item
         * { "productId": 999, "quantity": 1 }
         * Response: 500 error
         * Message: "Product not found with id: 999"
         */
        public static void errorProductNotFound() {
            // Attempting to add non-existent product
        }

        /**
         * ERROR 2: Invalid Quantity
         * PUT /cart/user/1/item
         * { "cartItemId": 1, "quantity": 0 }
         * Response: 500 error
         * Message: "Quantity must be greater than 0"
         */
        public static void errorInvalidQuantity() {
            // Quantity must be > 0
        }

        /**
         * ERROR 3: Cart Item Not Found
         * PUT /cart/user/1/item
         * { "cartItemId": 999, "quantity": 2 }
         * Response: 500 error
         * Message: "Cart item not found with id: 999"
         */
        public static void errorCartItemNotFound() {
            // Attempting to update non-existent cart item
        }
    }

    /**
     * REQUEST/RESPONSE EXAMPLES
     */
    public static class RequestResponseExamples {
        
        public static String exampleAddToCartRequest() {
            return "{\n" +
                    "  \"productId\": 101,\n" +
                    "  \"quantity\": 2\n" +
                    "}";
        }

        public static String exampleUpdateCartItemRequest() {
            return "{\n" +
                    "  \"cartItemId\": 1,\n" +
                    "  \"quantity\": 5\n" +
                    "}";
        }

        public static String exampleCartResponse() {
            return "{\n" +
                    "  \"id\": 1,\n" +
                    "  \"userId\": 1,\n" +
                    "  \"items\": [\n" +
                    "    {\n" +
                    "      \"id\": 1,\n" +
                    "      \"cart\": { \"id\": 1 },\n" +
                    "      \"product\": {\n" +
                    "        \"id\": 101,\n" +
                    "        \"title\": \"Laptop\",\n" +
                    "        \"price\": 999.99,\n" +
                    "        \"quantity\": 10\n" +
                    "      },\n" +
                    "      \"quantity\": 2\n" +
                    "    },\n" +
                    "    {\n" +
                    "      \"id\": 2,\n" +
                    "      \"cart\": { \"id\": 1 },\n" +
                    "      \"product\": {\n" +
                    "        \"id\": 102,\n" +
                    "        \"title\": \"Mouse\",\n" +
                    "        \"price\": 29.99,\n" +
                    "        \"quantity\": 50\n" +
                    "      },\n" +
                    "      \"quantity\": 5\n" +
                    "    }\n" +
                    "  ]\n" +
                    "}";
        }
    }
}
