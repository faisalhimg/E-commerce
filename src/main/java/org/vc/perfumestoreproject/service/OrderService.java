package org.vc.perfumestoreproject.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.vc.perfumestoreproject.entity.*;
import org.vc.perfumestoreproject.repository.OrderRepository;

import java.math.BigDecimal;
import java.util.List;



@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserService userService;
    private final ProductService productService;

    public OrderService(
            OrderRepository orderRepository,
            UserService userService,
            ProductService productService){
        this.orderRepository = orderRepository;
        this.userService = userService;
        this.productService = productService;
    }

    //Create Order with OrderItems
    @Transactional
    public Order addOrder(Long userId, Order incomingOrder){

        //Fetch and attach the user
        User user = userService.getUserById(userId);
//        incomingOrder.setUser(user);

        //Create a new order
        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.CREATED);

        //Order status will be handled by database
        BigDecimal totalAmount = BigDecimal.ZERO;

        //Loop all incoming items
        for (OrderItem incomingItem : incomingOrder.getItems()){
            //check if orderItem list is not empty
            if(incomingItem.getProduct() == null || incomingItem.getProduct().getId() == null){
                throw new RuntimeException("Product ID is required for each item.");
            }
            Long productId = incomingItem.getProduct().getId();
            Product product = productService.getProduct(productId);

            int quantity = incomingItem.getQuantity();

            if(quantity <= 0){
                throw new RuntimeException("Quantity must be greater than 0");
            }
            //Check product stock
            if(product.getStockQuantity() < quantity){
                throw new RuntimeException("Insufficient stock for product: " + product.getName());
            }

            //Reduce stock
            product.setStockQuantity(product.getStockQuantity() - quantity);

            //instantiate OrderItem
            BigDecimal unitPrice = product.getPrice();
            BigDecimal lineTotal = unitPrice.multiply(BigDecimal.valueOf(quantity));

            OrderItem item = new OrderItem(quantity,unitPrice,order,product,lineTotal);

            order.getItems().add(item);
//            totalAmount = item.getLineTotal();
            totalAmount = totalAmount.add(lineTotal);
        }
        //Last order variable
        order.setTotalAmount(totalAmount);

        return orderRepository.save(order);
    }

    //Get All Orders
    public List<Order> getAllOrders(){
        return orderRepository.findAll();
    }

    //Gte one order
    public Order getOrder(Long id){
        return orderRepository.findById(id).orElseThrow(()-> new RuntimeException("No Order Found"));
    }

    //Update Order
    public Order updateOrder(Long id, Order updatedOrder){
        Order order = getOrder(id);

        if(updatedOrder.getStatus() != null) {
            order.setStatus(updatedOrder.getStatus());
            order.setUpdate(updatedOrder.getUpdate());
        }
        if(updatedOrder.getTotalAmount() != null) {
            order.setTotalAmount(updatedOrder.getTotalAmount());
            order.setUpdate(updatedOrder.getUpdate());

        }
        return orderRepository.save(order);
    }

    //Delete order
    public void deleteOrder(Long id){
        Order order = getOrder(id);

        orderRepository.delete(order);
    }
}
