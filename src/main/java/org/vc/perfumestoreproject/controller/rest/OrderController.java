package org.vc.perfumestoreproject.controller.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.vc.perfumestoreproject.dto.OrderBillDTO;
import org.vc.perfumestoreproject.dto.OrderSummaryDTO;
import org.vc.perfumestoreproject.entity.Order;
import org.vc.perfumestoreproject.repository.InvoiceRepository;
import org.vc.perfumestoreproject.service.InvoiceService;
import org.vc.perfumestoreproject.service.OrderService;

import java.util.List;



@RestController()
@RequestMapping("/api")
public class OrderController {

    private final OrderService orderService;
    private final InvoiceService invoiceService;

    public OrderController(OrderService orderService,
                           InvoiceService invoiceService
                           ){
        this.orderService = orderService;
        this.invoiceService = invoiceService;
    }

    @PostMapping("/orders/{userId}")
    public ResponseEntity<Order> addOrder(@PathVariable Long userId, @RequestBody Order order){
        Order created = orderService.addOrder(userId, order);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/orders")
    public List<OrderSummaryDTO> getAllOrders(){
        return orderService.getAllOrders();
    }

    @GetMapping("/orders/{id}")
    public Order getOrderWithProduct(@PathVariable Long id){
        return orderService.getOrderWithProduct(id);
    }



    @PutMapping("/orders/{orderId}")
    public ResponseEntity<Order> updateOrder(
            @PathVariable Long orderId,
            @RequestBody Order updatedOrder){

        Order order = orderService.updateOrderStatus(orderId, updatedOrder);
        return ResponseEntity.ok(order);
    }

    @DeleteMapping("/orders/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id){
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build(); //return http 204
    }

    @GetMapping("/orders/{orderId}/invoice")
    public ResponseEntity<OrderBillDTO> getOrderInvoice(@PathVariable Long orderId) {
        return ResponseEntity.ok(invoiceService.getOrderBill(orderId));
    }



}
