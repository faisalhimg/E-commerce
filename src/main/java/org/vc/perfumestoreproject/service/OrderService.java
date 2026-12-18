package org.vc.perfumestoreproject.service;

import org.springframework.stereotype.Service;
import org.vc.perfumestoreproject.entity.Order;
import org.vc.perfumestoreproject.entity.User;
import org.vc.perfumestoreproject.repository.OrderRepository;

import java.util.List;



@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserService userService;

    public OrderService(
            OrderRepository orderRepository,
            UserService userService){
        this.orderRepository = orderRepository;
        this.userService = userService;
    }

    //Add Order
    public Order addOrder(Long id, Order order){
        User user = userService.getUserById(id);
        order.setUser(user);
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
