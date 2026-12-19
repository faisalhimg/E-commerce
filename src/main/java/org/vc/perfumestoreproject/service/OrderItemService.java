//package org.vc.perfumestoreproject.service;
//
//import org.springframework.stereotype.Service;
//import org.vc.perfumestoreproject.entity.Order;
//import org.vc.perfumestoreproject.entity.OrderItem;
//import org.vc.perfumestoreproject.entity.Product;
//import org.vc.perfumestoreproject.repository.OrderItemRepository;
//
//import java.util.List;
//
//@Service
//public class OrderItemService {
//
//    private final OrderItemRepository orderItemRepository;
//    private final ProductService productService;
//    private final OrderService orderService;
//
//    public OrderItemService (OrderItemRepository orderItemRepository,
//                             ProductService productService,
//                             OrderService orderService){
//        this.orderItemRepository = orderItemRepository;
//        this.productService = productService;
//        this.orderService = orderService;
//    }
//
//    //Add Order Item
//    public OrderItem addOrderItem(Long prId, Long oId,OrderItem orderItem){
//        Order order = orderService.getOrder(oId);
//        Product product = productService.getProduct(prId);
//
//        orderItem.setOrder(order);
//        orderItem.setProduct(product);
//
//        return orderItemRepository.save(orderItem);
//    }
//
//    //Get All Order Items
//    public List<OrderItem> getAllItems(){
//        return orderItemRepository.findAll();
//    }
//
//}
